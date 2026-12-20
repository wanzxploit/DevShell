<p align="center">
  <img src="docs/images/logo.png" width="170" alt="DevShell logo" />
</p>

<h1 align="center">DevShell</h1>

<p align="center">
  <strong>Native Kali Linux terminal for Android. Experimental, advanced, lightweight, powerful.</strong>
</p>

<p align="center">
  <a href="https://github.com/wanzxploit/DevShell/releases/latest"><img src="https://img.shields.io/github/v/release/wanzxploit/DevShell?color=5C5CFF" alt="Latest release" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL%203.0-blue.svg" alt="License: GPL-3.0" /></a>
  <a href="https://developer.android.com"><img src="https://img.shields.io/badge/platform-Android%20arm64-green" alt="Platform: Android arm64" /></a>
  <img src="https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&amp;logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Rust-core%20JNI-DEA584?logo=rust&amp;logoColor=white" alt="Rust core" />
  <a href="https://github.com/wanzxploit/DevShell/releases"><img src="https://img.shields.io/github/downloads/wanzxploit/DevShell/total?color=brightgreen" alt="Downloads" /></a>
</p>

DevShell is a standalone native Android application written in Kotlin,
with a Rust native core for heavy work (rootfs extraction and hashing).
It ships its own Kali Linux filesystem (arm64) and runs it with proot,
with no root required. It is **not a fork of Termux**: the terminal
emulator and view libraries are reused under the Apache-2.0 license
(see Credits), while session management, the plugin store, the Shizuku
bridge, the Android API bridge, backup/restore, and the updater are
DevShell's own code.

## Preview

<p align="center">
  <img src="docs/images/preview-1.jpg" width="100%" alt="Terminal, plugin store, and Settings with performance modes and Shizuku" />
</p>

*Terminal, plugin store with live search, and Settings: performance modes and the Shizuku bridge.*

<p align="center">
  <img src="docs/images/preview-2.jpg" width="100%" alt="Terminal color themes, font picker, and system info tools" />
</p>

*Terminal color themes, font picker, and system-info fetch tools.*

## Features

- **Full Kali Linux, offline.** The arm64 Kali rootfs is bundled into the
  APK (stored with Git LFS in this repo), so the first run needs no
  distro download.
- **97 plugins** in the drawer PLUGIN tab: 7 AI agents (opencode,
  claude-code, codex, gemini-cli, qwen-code, crush, aider), DevShell
  Essentials (18 daily CLI packages, auto-installed on the first
  session), 46+ Kali and GitHub tools, 13 tools by Wanz Xploit, and
  picks from the `kali-linux` GitHub topic. Live search filters by
  name, id, and description. Every plugin links to its official project.
- **Shizuku bridge** (optional, on by default): an ADB-level shell
  (uid 2000) through `devshell-shizuku`, access to
  `/sdcard/Android/data` through `devshell-data`, and one-tap runtime
  permission grants. Without Shizuku the app keeps working normally.
- **`devshell-api`**: Android APIs from the terminal: clipboard,
  notifications, toasts, battery status, vibration, share, open URL,
  and Wi-Fi info.
- **Backup and Restore from Settings**: archive the whole rootfs (every
  installed plugin included) to internal storage, microSD, or a custom
  folder via SAF, then restore it on another device. Progress is shown
  as a real percentage.
- **Hybrid Kotlin + Rust**: Kotlin handles UI and orchestration; a
  native Rust core (JNI) does the heavy work (rootfs extraction and
  SHA-256) with an automatic Java fallback.
- **Honest diagnostics**: `devshell-doctor`, per-file
  `devshell-shizuku diagnose`, labelled `TERBUKA(probe)` port output,
  and shims that refuse impossible operations with a correct exit code
  instead of faking success.
- **In-app updater and changelog**: check GitHub Releases from Settings
  (or automatically once a day), download and install in place; release
  notes appear in-app once per version.
- **10 UI languages**, selectable terminal themes and fonts.

## How it compares

| | DevShell | Termux | UserLAnd |
|---|---|---|---|
| Runtime | proot, glibc Kali Linux (arm64) | Native bionic runtime, no proot | proot, several distros |
| Linux userland | Kali Linux only | Termux packages | Ubuntu, Debian, Kali, Arch, Alpine, Fedora |
| Package management | apt (Kali repositories) | pkg/apt (Termux repositories) | apt inside each distro |
| Root required | No | No | No |
| First run | Rootfs bundled in the APK (offline) | Bootstrap downloaded on first run | Distro downloaded in the app |
| Plugin catalog | 97 built-in plugins, incl. 7 AI agents | Separate add-on apps (API, X11, widgets) | No plugin catalog |
| Android integration | Built in: Shizuku bridge + devshell-api | Termux:API add-on app | Limited |
| GUI apps | CLI-focused terminal | Termux:X11 add-on | VNC / XSDL sessions |
| Backup / migration | Built-in backup and restore (Settings UI) | termux-backup add-on | In-app distro management |
| Exec performance | proot overhead (about 18 ms per exec in our tests) | Native (fastest of the three) | proot overhead |
| UI languages | 10 built-in | Community translations | English |

In short: Termux is the fastest native runtime with the largest package
ecosystem. UserLAnd is the multi-distro option. DevShell focuses on a
ready-to-use Kali system with security tools, AI agents, Android
bridges, and migration built in.

## Installation (users)

1. Download the latest APK from [**Releases**](https://github.com/wanzxploit/DevShell/releases).
2. Allow installs from unknown sources for your browser or file manager, then install the APK (Android 8.0 or newer, arm64).
3. Open DevShell and grant storage permission when asked. The first session installs DevShell Essentials once (internet needed); later sessions start instantly.
4. Optional: for `devshell-shizuku` and `devshell-data`, install **Shizuku**, start its server (wireless debugging), and allow DevShell when prompted.

## Usage

- **Drawer, SESSI tab:** your terminal sessions. Swipe from the left
  edge to open it; long-press a session to rename it.
- **Drawer, PLUGIN tab:** the plugin store. Type in the search bar to
  filter live, tap a card for details, install, update, or uninstall.
- **Drawer, gear icon:** Settings (general, permissions, license, about).

Useful commands in the terminal:

```bash
devshell-doctor                       # session health at a glance
devshell-essentials                   # (re)install the 18 daily packages
devshell-shizuku id                   # uid=2000(shell) when Shizuku is up
devshell-data ls /sdcard/Android/data # other apps' data (via Shizuku)
devshell-api battery-status           # Android API from the terminal
devshell-backup                       # archive the rootfs (same as Settings UI)
service ssh start                     # SSH on port 8022 (rootless-safe)
```

Practical notes:

- Work in `/root` or `~/storage` (real filesystem, exec allowed).
  `/sdcard` is FUSE: no exec, no symlinks. Use `devshell-storage sync
  push` to copy results back to Download.
- Shizuku features need the Shizuku app installed **and running**
  (one-time setup, see below). `devshell-shizuku diagnose` tells you
  exactly which piece is missing.
- After an app update, start a **new session**: shims, binds, and
  session payloads only apply to new sessions.

## Shizuku (optional)

DevShell is tested with **Shizuku v13.6.0** (API library 13.1.5 inside;
the bundled `rish` comes from the Shizuku v13.6.0 APK) and needs the
Shizuku manager app at **API v23 or newer** currently running:

- Download: <https://github.com/RikkaApps/Shizuku/releases> (pick **v13.6.0 or newer**)
- Start the Shizuku server (wireless debugging, ADB, or root), then allow DevShell when prompted.
- With Shizuku up: `devshell-shizuku id` returns `uid=2000(shell)`, and `devshell-data ls /sdcard/Android/data` can read other apps' data.
- Without Shizuku, every other feature keeps working normally.

## What works / What does not

**Works:** the full Kali shell (real apt/dpkg), 97 plugins, SSH on port
8022, tmux/screen, `~/storage` with sync, `devshell-api`, backup and
restore, and, when Shizuku is running, the uid-2000 shell and
`Android/data` access.

**2 doctor warnings that are by design (not bugs):**

1. `/proc/net` plus netlink sockets are blocked by the Android kernel,
   so `ss` and `netstat` cannot inventory sockets. `devshell-ports`
   falls back to a connect probe of common ports, honestly labelled
   `TERBUKA(probe)` (not a complete LISTEN inventory).
2. The kernel hostname is read-only `localhost` under proot.
   `/etc/hostname` stays `kali`, and the prompt never fakes a hostname.

**Impossible without root (the same for every rootless terminal):**
raw sockets and raw scans, binding ports below 1024, real `mount`,
`mknod`, `chroot`, and `unshare` (our shims refuse them honestly),
executing from `/sdcard` (FUSE noexec), and reading other apps'
`Android/data` without the Shizuku uid-2000 bridge.

## Build from source

Prerequisites: JDK 21, Android SDK platform 34 with build-tools, Git LFS.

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
  under `app/src/main/jniLibs/`. Rebuild it with
  `rust/build-android.sh` (needs rustup with the
  `aarch64-linux-android` target and an Android NDK; pure Rust, no C
  toolchain required).
- `targetSdk 28` is deliberate: above API 29, SELinux W^X blocks exec
  from app data (the rootfs). Termux and UserLAnd use the same strategy.
- Android 8.0+ (API 26), arm64-v8a only.

## Troubleshooting

- `devshell-doctor`: session health summary (version, shims, binds,
  Shizuku binder, essentials, venv, disk space).
- `devshell-shizuku diagnose` / `devshell-api diagnose`: per-file and
  per-bind checklist for anything Shizuku related.
- Logs: `Download/DevShell-install.log` and
  `Download/DevShell-terminal.log`.
- Found a bug? Use **Report a Bug** in Settings: it emails
  [wanzxploit@gmail.com](mailto:wanzxploit@gmail.com) with version,
  device info, and log tails attached automatically.

## Thanks

DevShell stands on the work of these projects and people. Thank you:

- **Termux** (terminal-emulator and terminal-view libraries, Apache-2.0)
  and the Termux community for the terminal stack this app builds on.
- **PRoot ME** for proot (GPL-3.0), the engine that makes rootless
  Linux possible here.
- **RikkaApps** for Shizuku and its API (Apache-2.0), which powers the
  uid-2000 bridge.
- **Kali Linux / NetHunter** for the rootfs base image and the tools
  packaged in the distribution.
- The **Rust core crates**: `jni`, `tar`, `lzma-rs`, `os_pipe`, and
  `sha2` (MIT / Apache-2.0).
- **Apache Commons Compress** and **XZ for Java** (Apache-2.0 / LGPL-2.1)
  for the Java extraction fallback.
- Tool authors whose official install methods the plugin store follows,
  including the AI agents (Anomaly for opencode, Anthropic, OpenAI,
  Google, Alibaba Qwen, Charm, Aider) and every upstream CLI tool
  catalogued in the plugin store, from Nmap and Metasploit to the
  community tools in the `kali-linux` topic. Each plugin card links to
  its official project.
- UI and terminal cosmetics: **Gogh** color schemes (MIT), **oh-my-zsh**
  prompt (MIT), **Nerd Fonts**, JetBrains Mono, Fira Code, Hack,
  Roboto Mono, and MesloLGS NF (OFL 1.1), **Font Awesome** icons
  (CC BY 4.0), and the Bootstrap Icons (MIT) verified badge.
- System fetch tools: **neofetch**, **fastfetch**, **HyFetch**,
  **screenFetch**, **macchina**, and **pfetch**.
- **marked.js** (MIT) for rendering plugin READMEs in-app.

## License

DevShell's own code is licensed under **GPL-3.0** (see [LICENSE](LICENSE)).
Bundled third-party components keep their original licenses, as listed
above and in the in-app License tab. Tools installed at runtime from the
plugin store are third-party software under their own licenses.

Offensive tools in the plugin catalog are for **systems you own or are
authorized in writing to test** — only.

Built by **Wanz Xploit**.
