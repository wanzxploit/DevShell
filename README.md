# DevShell

**DevShell — Terminal Kali Linux Native. Eksperimental · Canggih · Ringan · Powerful.**

[![Version](https://img.shields.io/badge/version-1.0.0-5C5CFF)](https://github.com/wanzxploit/DevShell/releases)
[![License: GPL-3.0](https://img.shields.io/badge/license-GPL--3.0-blue.svg)](LICENSE)
[![Platform](https://img.shields.io/badge/platform-Android%20arm64-green)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Rust core](https://img.shields.io/badge/Rust-core%20JNI-DEA584?logo=rust&logoColor=white)](rust/)

Terminal **Kali Linux rootless** untuk Android (arm64, tanpa root) — raja
ketiga di samping Termux & UserLAnd, dengan DNA sendiri yang tidak
dimiliki keduanya: Kali-first dengan 97 plugin, agen AI sebagai warga
pertama, jembatan Shizuku (shell uid 2000), diagnosa jujur
(`devshell-doctor`), dan antarmuka 10 bahasa.

## Fitur utama

- **Kali Linux penuh, offline** — rootfs Kali arm64 dibundel di APK
  (via Git LFS di repo); tidak perlu unduh distro saat pertama jalan.
- **97 plugin** di tab PLUGIN (drawer): 7 agen AI (opencode, claude-code,
  codex, gemini-cli, qwen-code, crush, aider), DevShell Essentials
  (18 paket harian, terpasang otomatis di sesi pertama), 46+ tool
  Kali/GitHub, 13 tool milik Wanz Xploit, dan pilihan dari topic
  `kali-linux` GitHub. Lengkap dengan **pencarian live** (nama/id/fungsi).
- **Shizuku bridge** (opsional, default ON) — shell level ADB (uid 2000)
  lewat `devshell-shizuku`, akses `/sdcard/Android/data` setara file
  manager lewat `devshell-data`, dan auto-grant izin runtime sekali
  ketuk. Tanpa Shizuku, app tetap berfungsi 100%.
- **`devshell-api`** — Android API dari terminal: clipboard,
  notifikasi, toast, status baterai, vibrate, share, open-url, wifi-info.
- **Backup & Restore dari UI** — arsipkan seluruh rootfs (semua plugin
  terpasang ikut) ke penyimpanan internal, microSD, atau folder khusus
  (SAF), lalu pulihkan di perangkat lain tanpa install ulang apa pun.
- **Hybrid Kotlin + Rust** — UI & orkestrasi Kotlin; ekstraksi rootfs
  dan SHA-256 oleh inti Rust natif (`libdevshellcore.so`, JNI) dengan
  fallback otomatis ke jalur Java.
- **Updater GitHub** — menu Periksa Pembaruan + cek otomatis harian; changelog in-app tiap versi baru.
- **Shim jujur** — operasi yang mustahil di rootless (`mount`, `mknod`,
  raw socket, bind port <1024) ditolak dengan pesan jelas dan exit code
  benar, bukan sukses palsu.
- **10 bahasa antarmuka** dan tema terminal yang bisa dipilih.

## Instalasi (pengguna)

1. Unduh APK terbaru dari [**Releases**](https://github.com/wanzxploit/DevShell/releases).
2. Izinkan instalasi dari sumber tak dikenal untuk browser/file manager-mu, lalu pasang APK-nya (butuh Android 8.0+, arm64).
3. Buka DevShell, berikan izin penyimpanan saat diminta. Sesi pertama memasang DevShell Essentials sekali (butuh internet); sesi berikutnya langsung siap.
4. (Opsional) Untuk `devshell-shizuku`/`devshell-data`: pasang app **Shizuku**, jalankan server-nya (wireless debugging), dan izinkan DevShell.

## Shizuku (opsional)

DevShell teruji dengan **Shizuku v13.6.0** (library API 13.1.5 di
dalamnya; `rish` yang dibundel diambil dari APK Shizuku v13.6.0) dan
membutuhkan aplikasi Shizuku **API v23 atau lebih baru** yang sedang
berjalan:

- Unduh: <https://github.com/RikkaApps/Shizuku/releases> (pilih rilis **v13.6.0 atau lebih baru**)
- Jalankan server Shizuku (wireless debugging / ADB / root), lalu izinkan DevShell saat diminta.
- Dengan Shizuku hidup: `devshell-shizuku id` \rightarrow  `uid=2000(shell)`, dan `devshell-data ls /sdcard/Android/data` bisa membaca data aplikasi lain.
- Tanpa Shizuku, semua fitur lain tetap berjalan normal.

Di dalam aplikasi: **Pengaturan \rightarrow  Periksa Pembaruan** mengecek
versi terbaru dari GitHub Releases (pembaruan otomatis harian bisa
dimatikan di sana juga), dan **Changelog** menampilkan catatan rilis
in-app untuk tiap versi.

## Build dari source

Prasyarat: JDK 21, Android SDK (platform 34 + build-tools), Git LFS.

```bash
git clone https://github.com/wanzxploit/DevShell.git
cd DevShell
git lfs pull            # rootfs-mini.tar.xz (126 MB) ada di Git LFS

./gradlew assembleRelease
# APK: app/build/outputs/apk/release/app-release.apk
```

- **Signing:** bila `~/.android/debug.keystore` ada, APK ditandatangani
  dengannya (password default `android`). Untuk keystore sendiri:
  `DEVSHELL_KEYSTORE=/path/keystore.jks DEVSHELL_STORE_PASSWORD=... DEVSHELL_KEY_ALIAS=... DEVSHELL_KEY_PASSWORD=... ./gradlew assembleRelease`
  Tanpa keystore, hasil build berupa unsigned APK.
- **Rust core (opsional):** `libdevshellcore.so` yang sudah jadi dibundel
  di `app/src/main/jniLibs/`; build ulang dengan `rust/build-android.sh`
  (butuh rustup + target `aarch64-linux-android` + NDK; murni Rust,
  tanpa toolchain C).
- `targetSdk 28` disengaja: di atas API 29, SELinux W^X memblokir exec
  dari app-data (rootfs) — strategi yang sama dipakai Termux & UserLAnd.

## What works / What doesn't

**Berjalan:** shell Kali penuh (apt/dpkg asli), 97 plugin, SSH port 8022,
tmux/screen, storage `~/storage` + sync, `devshell-api`, backup/restore,
dan — bila Shizuku hidup — shell uid 2000 & akses `Android/data`.

**2 WARN doctor yang by-design (bukan bug):**

1. `/proc/net` + netlink socket diblok kernel Android — `ss`/`netstat`
   tidak bisa inventaris socket; `devshell-ports` memakai probe connect
   port umum **berlabel `TERBUKA(probe)`** (bukan daftar LISTEN lengkap).
2. Hostname kernel `localhost` read-only di proot — `/etc/hostname` tetap
   `kali`, prompt tidak memalsukan hostname kernel.

**Tidak bisa tanpa root (sama di semua terminal rootless):** raw socket &
scan mentah, bind port <1024, mount/mknod/chroot/unshare nyata (shim
menolaknya secara jujur), exec dari `/sdcard` (FUSE noexec), dan membaca
`Android/data` aplikasi lain tanpa Shizuku uid 2000.

## Troubleshooting

- `devshell-doctor` — ringkasan kesehatan sesi (versi, shim, bind,
  binder Shizuku, essentials, venv, disk).
- `devshell-shizuku diagnose` / `devshell-api diagnose` — cek per-file
  dan per-bind untuk jalur Shizuku.
- Log instalasi & terminal: `Download/DevShell-install.log`,
  `Download/DevShell-terminal.log`.
- App terasa basi setelah upgrade? Mulai **sesi baru** — shim, bind, dan
  payload sesi hanya diterapkan pada sesi baru.

## Lisensi & kredit

Kode DevShell sendiri berlisensi **GPL-3.0** (lihat [LICENSE](LICENSE)).
Komponen pihak ketiga tetap memakai lisensi aslinya masing-masing:

- Termux `terminal-emulator` & `terminal-view` — Apache-2.0
- proot — GPL-3.0 · Shizuku API/Provider — Apache-2.0
- Inti Rust (`jni`, `tar`, `lzma-rs`, `os_pipe`, `sha2`) — MIT/Apache-2.0
- Apache Commons Compress & XZ for Java — Apache-2.0 / LGPL-2.1
- Rootfs Kali Linux (NetHunter minimal) & tool yang terpasang dari
  plugin — lisensi masing-masing upstream-nya
- Tools ofensif di katalog plugin hanya untuk **sistem sendiri / yang
  kamu miliki izin tertulis untuk mengujinya**.

Dibuat oleh **Wanz Xploit**.
