<p align="center">
  <img src="docs/images/logo.png" width="170" alt="DevShell logo" />
</p>

<h1 align="center">DevShell</h1>

<p align="center">
  <strong>Native Kali Linux Terminal. Experimental · Advanced · Lightweight · Powerful.</strong>
</p>

<p align="center">
  <a href="https://github.com/wanzxploit/DevShell/releases/latest"><img src="https://img.shields.io/github/v/release/wanzxploit/DevShell?color=5C5CFF" alt="Latest release" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL%203.0-blue.svg" alt="License: GPL-3.0" /></a>
  <a href="https://developer.android.com"><img src="https://img.shields.io/badge/platform-Android%20arm64-green" alt="Platform: Android arm64" /></a>
  <img src="https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Rust-core%20JNI-DEA584?logo=rust&logoColor=white" alt="Rust core" />
  <a href="https://github.com/wanzxploit/DevShell/releases"><img src="https://img.shields.io/github/downloads/wanzxploit/DevShell/total?color=brightgreen" alt="Downloads" /></a>
</p>

A **rootless Kali Linux terminal for Android (arm64, no root required)** —
the third king beside Termux and UserLAnd, with a DNA of its own that
neither of them has: Kali-first with **97 plugins**, AI coding agents as
first-class citizens, an optional **Shizuku bridge** (ADB-level shell,
uid 2000), honest diagnostics (`devshell-doctor`), and a UI in 10 languages.

## Preview

<p align="center">
  <img src="docs/images/preview-1.jpg" width="100%" alt="Terminal, plugin store, and Settings with performance modes and Shizuku" />
</p>

*Terminal · plugin store with live search · Settings — performance modes and the Shizuku bridge*

<p align="center">
  <img src="docs/images/preview-2.jpg" width="100%" alt="Terminal color themes, font picker, and system info tools" />
</p>

*Terminal color themes · font picker · system-info fetch tools*

## Highlights

- **Full Kali Linux, offline** — an arm64 Kali rootfs (NetHunter minimal)
  is bundled in the APK (via Git LFS here); no distro download on first run.
- **97 plugins** in the drawer PLUGIN tab: 7 AI agents (opencode,
  claude-code, codex, gemini-cli, qwen-code, crush, aider), DevShell
  Essentials (18 daily CLI packages, auto-installed on first session),
  46+ Kali/GitHub tools, 13 tools by Wanz Xploit, and picks from the
  `kali-linux` GitHub topic — with live search by name/id/description.
- **Shizuku bridge** (optional, on by default) — ADB-level shell
  (uid 2000) via `devshell-shizuku`, access to `/sdcard/Android/data`
  via `devshell-data`, and one-tap runtime permission grants. Without
  Shizuku the app keeps working 100%.
- **`devshell-api`** — Android APIs from the terminal: clipboard,
  notifications, toasts, battery status, vibration, share, open URL,
  Wi-Fi info.
- **Backup & Restore from Settings** — archive the whole rootfs (every
  installed plugin included) to internal storage, microSD, or a custom
  folder (SAF), then restore it on another device with no reinstalls.
- **Hybrid Kotlin + Rust** — Kotlin orchestrates UI and sessions; the
  heavy lifting (rootfs tar.xz extraction, SHA-256) runs in a native
  Rust core (`libdevshellcore.so`, JNI) with automatic Java fallback.
- **Honest shims** — operations that are impossible rootless (`mount`,
  `mknod`, raw sockets, binding ports <1024) are refused with a clear
  message and a correct exit code, never a fake success.
- **In-app updater & changelog** — check GitHub Releases from Settings
  (or automatically once a day), download and install in place; release
  notes appear in-app on every new version.
- **10 UI languages**, themeable terminal, and a donation QRIS in About.

## Installation

1. Download the latest APK from [**Releases**](https://github.com/wanzxploit/DevShell/releases).
2. Allow installs from unknown sources for your browser/file manager, then install the APK (Android 8.0+, arm64).
3. Open DevShell and grant storage permission when asked. The first session installs DevShell Essentials once (internet needed); later sessions start instantly.
4. *(Optional)* For `devshell-shizuku` / `devshell-data`: install **Shizuku**, start its server (wireless debugging), and allow DevShell when prompted.

Quick tour:

```bash
devshell-doctor                       # session health at a glance
devshell-api battery-status           # Android API from the terminal
devshell-shizuku id                   # uid=2000(shell) when Shizuku is up
devshell-data ls /sdcard/Android/data # other apps' data (via Shizuku)
```

## Shizuku (optional)

DevShell is tested with **Shizuku v13.6.0** (API library 13.1.5 inside;
the bundled `rish` comes from the Shizuku v13.6.0 APK) and needs the
Shizuku manager app at **API v23 or newer**, currently running:

- Download: <https://github.com/RikkaApps/Shizuku/releases> — pick **v13.6.0 or newer**
- Start the Shizuku server (wireless debugging / ADB / root), then allow DevShell when asked.
- With Shizuku up: `devshell-shizuku id` → `uid=2000(shell)`, and `devshell-data ls /sdcard/Android/data` can read other apps' data.
- Without Shizuku, every other feature keeps working normally.

## What works / What doesn't

**Works:** full Kali shell (real apt/dpkg), 97 plugins, SSH on port 8022,
tmux/screen, `~/storage` + sync, `devshell-api`, backup/restore, and —
when Shizuku is running — the uid-2000 shell and `Android/data` access.

**2 doctor WARNs that are by design (not bugs):**

1. `/proc/net` + netlink sockets are blocked by the Android kernel —
   `ss`/`netstat` cannot inventory sockets; `devshell-ports` falls back
   to a connect probe of common ports, honestly labelled
   `TERBUKA(probe)` (not a complete LISTEN inventory).
2. The kernel hostname is read-only `localhost` under proot —
   `/etc/hostname` stays `kali`, and the prompt never fakes a kernel hostname.

**Impossible without root (same for every rootless terminal):** raw
sockets and raw scans, binding ports <1024, real `mount`/`mknod`/
`chroot`/`unshare` (our shims refuse them honestly), executing from
`/sdcard` (FUSE noexec), and reading other apps' `Android/data`
without the Shizuku uid-2000 bridge.

## Build from source

Prerequisites: JDK 21, Android SDK platform 34 + build-tools, Git LFS.

```bash
git clone https://github.com/wanzxploit/DevShell.git
cd DevShell
git lfs pull            # rootfs-mini.tar.xz (140 MB) lives in Git LFS

./gradlew assembleRelease
# APK: app/build/outputs/apk/release/app-release.apk
```

- **Signing:** if `~/.android/debug.keystore` exists, the APK is signed
  with it (default password `android`), so updates install over previous
  builds. For your own keystore:
  `DEVSHELL_KEYSTORE=/path/to/keystore.jks DEVSHELL_STORE_PASSWORD=... DEVSHELL_KEY_ALIAS=... DEVSHELL_KEY_PASSWORD=... ./gradlew assembleRelease`
  Without a keystore you get an unsigned APK.
- **Rust core (optional):** a prebuilt `libdevshellcore.so` is committed
  under `app/src/main/jniLibs/`; rebuild it with `rust/build-android.sh`
  (needs rustup + `aarch64-linux-android` target + an Android NDK;
  pure Rust — no C toolchain required).
- `targetSdk 28` is deliberate: above API 29, SELinux W^X blocks exec
  from app data (the rootfs) — the same strategy Termux and UserLAnd use.
- Android 8.0+ (API 26), arm64-v8a only.

## Troubleshooting

- `devshell-doctor` — session health summary (version, shims, binds,
  Shizuku binder, essentials, venv, disk).
- `devshell-shizuku diagnose` / `devshell-api diagnose` — per-file and
  per-bind checklist for the Shizuku path.
- Logs: `Download/DevShell-install.log`, `Download/DevShell-terminal.log`.
- Stale-looking panes after an update? Start a **new session** — shims,
  binds, and session payloads only apply to new sessions.
- Found a bug? Use **Report a Bug** in Settings — it emails
  [wanzxploit@gmail.com](mailto:wanzxploit@gmail.com) with diagnostics
  and log tails attached automatically.

## License & credits

DevShell's own code is licensed under **GPL-3.0** (see [LICENSE](LICENSE)).
Third-party components keep their original licenses:

- Termux `terminal-emulator` & `terminal-view` — Apache-2.0
- proot — GPL-3.0 · Shizuku API/Provider — Apache-2.0
- Rust core crates (`jni`, `tar`, `lzma-rs`, `os_pipe`, `sha2`) — MIT/Apache-2.0
- Apache Commons Compress & XZ for Java — Apache-2.0 / LGPL-2.1
- Kali Linux rootfs (NetHunter minimal) and every tool installed from
  the plugin store — each upstream's own license

Offensive tools in the plugin catalog are for **systems you own or are
authorized in writing to test** only.

Built by **Wanz Xploit**.
