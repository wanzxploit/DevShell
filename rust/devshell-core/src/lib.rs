//! DevShell native core (hybrid Kotlin + Rust) — murni Rust, tanpa C.
//!
//! Kotlin tetap orkestrator (UI, lifecycle, staging-swap, verifikasi);
//! Rust mengambil kerja berat murni:
//!   * ekstraksi tar.xz rootfs (decoder XZ/LZMA2 murni Rust — jauh lebih
//!     cepat dari XZ for Java) — HARUS ekuivalen perilaku dengan ekstraktor
//!     Java: strip prefix folder pertama, hardlink (dengan strip prefix
//!     juga), symlink apa adanya, mode dipertahankan, device/fifo dilewati.
//!   * SHA-256 streaming untuk verifikasi integritas.
//!
//! Semua kegagalan dilaporkan sebagai -1/null; pemanggil Kotlin selalu
//! punya jalur fallback Java, jadi kegagalan library ini tidak pernah
//! merusak instalasi.

use std::fs::File;
use std::io::{BufReader, Read};
use std::os::unix::fs::{symlink, PermissionsExt};
use std::path::{Component, Path, PathBuf};

use jni::objects::{JClass, JString};
use jni::sys::{jboolean, jlong, jstring, JNI_TRUE};
use jni::JNIEnv;
use sha2::{Digest, Sha256};

/// Normalisasi path tar: buang komponen `.`/`/` di depan, tolak `..`.
fn normalize(raw: &Path) -> Option<PathBuf> {
    let mut out = PathBuf::new();
    for c in raw.components() {
        match c {
            Component::Normal(s) => out.push(s),
            Component::CurDir => {}
            Component::ParentDir | Component::RootDir | Component::Prefix(_) => return None,
        }
    }
    if out.as_os_str().is_empty() {
        None
    } else {
        Some(out)
    }
}

fn strip_prefix_str(p: &str, prefix: &str) -> Option<String> {
    if prefix.is_empty() {
        return Some(p.to_string());
    }
    let pre = format!("{}/", prefix);
    p.strip_prefix(&pre).map(|s| s.to_string())
}

fn extract_impl(archive: &str, dest: &str, prefix: &str) -> Result<i64, String> {
    let file = File::open(archive).map_err(|e| format!("open: {e}"))?;
    let (pipe_r, mut pipe_w) = os_pipe::pipe().map_err(|e| format!("pipe: {e}"))?;
    // Decoder XZ berjalan di thread sendiri, mengalirkan tar ke pembaca
    // (streaming — tidak ada file tar raksasa di disk).
    let xz_thread = std::thread::spawn(move || -> Result<(), String> {
        let mut br = BufReader::with_capacity(256 * 1024, file);
        lzma_rs::xz_decompress(&mut br, &mut pipe_w).map_err(|e| format!("xz: {e:?}"))
    });

    let destp = Path::new(dest);
    let mut ar = tar::Archive::new(pipe_r);
    let mut count: i64 = 0;
    let mut iter_err: Option<String> = None;

    match ar.entries() {
        Ok(entries) => {
            'outer: for entry in entries {
        let mut entry = match entry {
            Ok(e) => e,
            Err(e) => {
                iter_err = Some(format!("tar: {e}"));
                break;
            }
        };
        let run = (|| -> Result<(), String> {
            let raw = entry.path().map_err(|e| format!("path: {e}"))?.to_path_buf();
            let raw_str = raw.to_string_lossy().replace('\\', "/");
            let trimmed = raw_str.trim_start_matches("./").trim_start_matches('/');
            let Some(stripped) = strip_prefix_str(trimmed, prefix) else {
                return Ok(());
            };
            if stripped.is_empty() {
                return Ok(());
            }
            let Some(rel) = normalize(Path::new(&stripped)) else {
                return Ok(());
            };
            let target = destp.join(&rel);
            let et = entry.header().entry_type();

            if et.is_dir() {
                std::fs::create_dir_all(&target).map_err(|e| format!("mkdir: {e}"))?;
                return Ok(());
            }
            if let Some(parent) = target.parent() {
                std::fs::create_dir_all(parent).map_err(|e| format!("mkdirp: {e}"))?;
            }
            if et.is_file() {
                if target.exists() || target.is_symlink() {
                    let _ = std::fs::remove_file(&target);
                }
                entry.unpack(&target).map_err(|e| format!("unpack: {e}"))?;
                if let Ok(mode) = entry.header().mode() {
                    let _ = std::fs::set_permissions(
                        &target,
                        std::fs::Permissions::from_mode(mode),
                    );
                }
                count += 1;
            } else if et.is_symlink() {
                let link = entry
                    .header()
                    .link_name()
                    .ok().flatten()
                    .map(|s| s.to_string_lossy().into_owned())
                    .unwrap_or_default();
                if target.exists() || target.is_symlink() {
                    let _ = std::fs::remove_file(&target);
                }
                symlink(&link, &target).map_err(|e| format!("symlink: {e}"))?;
            } else if et.is_hard_link() {
                // linkName ikut membawa prefix tar — strip seperti Kotlin.
                let link_raw = entry
                    .header()
                    .link_name()
                    .ok().flatten()
                    .map(|s| s.to_string_lossy().replace('\\', "/"))
                    .unwrap_or_default();
                let link_trim = link_raw.trim_start_matches("./").trim_start_matches('/');
                let link_stripped =
                    strip_prefix_str(link_trim, prefix).unwrap_or_else(|| link_trim.to_string());
                let Some(link_rel) = normalize(Path::new(&link_stripped)) else {
                    return Ok(());
                };
                let src = destp.join(&link_rel);
                if target.exists() || target.is_symlink() {
                    let _ = std::fs::remove_file(&target);
                }
                if std::fs::hard_link(&src, &target).is_err() && src.is_file() {
                    std::fs::copy(&src, &target)
                        .map_err(|e| format!("hardlink-copy: {e}"))?;
                }
            }
            Ok(())
        })();
        if let Err(e) = run {
            iter_err = Some(e);
            break 'outer;
            }
        }
        }
        Err(e) => iter_err = Some(format!("tar: {e}")),
    }

    drop(ar); // tutup ujung baca: thread XZ berhenti bila kita berhenti
    let xz_err = match xz_thread.join() {
        Ok(Ok(())) => None,
        Ok(Err(e)) => Some(e),
        Err(_) => Some("xz thread panic".to_string()),
    };
    if let Some(e) = iter_err {
        return Err(e);
    }
    if let Some(e) = xz_err {
        return Err(e);
    }
    Ok(count)
}

fn sha256_impl(path: &str) -> Result<String, String> {
    let mut f = File::open(path).map_err(|e| format!("open: {e}"))?;
    let mut h = Sha256::new();
    let mut buf = [0u8; 64 * 1024];
    loop {
        let n = f.read(&mut buf).map_err(|e| format!("read: {e}"))?;
        if n == 0 {
            break;
        }
        h.update(&buf[..n]);
    }
    Ok(h.finalize().iter().map(|b| format!("{b:02x}")).collect())
}

#[no_mangle]
pub extern "system" fn Java_id_kalinative_app_DevShellNative_nativeAvailable(
    _env: JNIEnv,
    _class: JClass,
) -> jboolean {
    JNI_TRUE
}

#[no_mangle]
pub extern "system" fn Java_id_kalinative_app_DevShellNative_nativeExtractTarXz(
    mut env: JNIEnv,
    _class: JClass,
    archive: JString,
    dest: JString,
    prefix: JString,
) -> jlong {
    let mut get = |s: &JString| -> String {
        match env.get_string(s) {
            Ok(v) => v.to_string_lossy().into_owned(),
            Err(_) => String::new(),
        }
    };
    match extract_impl(&get(&archive), &get(&dest), &get(&prefix)) {
        Ok(n) => n as jlong,
        Err(_) => -1,
    }
}

#[no_mangle]
pub extern "system" fn Java_id_kalinative_app_DevShellNative_nativeSha256(
    mut env: JNIEnv,
    _class: JClass,
    path: JString,
) -> jstring {
    let p = match env.get_string(&path) {
        Ok(v) => v.to_string_lossy().into_owned(),
        Err(_) => return std::ptr::null_mut(),
    };
    match sha256_impl(&p) {
        Ok(hex) => match env.new_string(&hex) {
            Ok(s) => s.into_raw(),
            Err(_) => std::ptr::null_mut(),
        },
        Err(_) => std::ptr::null_mut(),
    }
}
