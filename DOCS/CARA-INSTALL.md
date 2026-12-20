# Cara install & catatan rilis — KaliNative v0.1.0 (fase 1)

## Yang ini apa?

APK "KaliNative" — terminal-shell **Kali Linux ARM64 native** di Android **tanpa root**.
CPU-nya jalan asli (arm64 = sama dengan CPU tablet), tanpa emulasi.
File rootfs (~126MB) di-download on-device saat run pertama.

## Install di Redmi Pad 2

1. Salin `kali.apk` (di folder Download) ke tablet (kalau tidak di tablet langsung).
2. Buka MT Manager -> suka/Install kali.apk.
   (vei: izinkan "Install dari sumber tidak dikenal" bila tertanya.)
3. Buka app **KaliNative**.
4. Klik **"Install Kali rootfs (~126 MB)"** — tunggu download + extract,
   lalu otomatis menuju shell.
5. Terminal Kali arm64 jalan (bash login di Kali). Selamat.

## Yang bisa / belum bisa

- Cara kerja: proot (Termux) + rootfs Kali arm64 (NetHunter minimal) + terminal emulator Termux.
- CPU: native penuh (arm64). Jaringan: ya (HTTP, apt? langsung bisa test).
- GPU/desktop GUI: belum (fase 2-3).
- nmap raw sockets, wifi injection, dsb: butuh root (fase lanjutan).

## Path penting di dalam app

- rootfs: `/data/data/id.kalinative.app/files/kali/rootfs`
- cache tar: `/data/data/id.kalinative.app/cache/rootfs-arm64.tar.xz`

## Build dari source

Di Kali (host arm64):

```
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-arm64
~/kalinative-tools/gradle-8.7/bin/gradle assembleDebug
# hasil: app/build/outputs/apk/debug/app-debug.apk
```
