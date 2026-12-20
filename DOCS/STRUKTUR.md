# KaliNative proyek skeleton — struktur

kalinative/
├── README.md                  <- roadmap & prinsip
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── DOCS/STRUKTUR.md           <- file ini
└── app/
    ├── build.gradle.kts       <- abiFilter arm64-v8a, minSdk 26, targetSdk 34
    └── src/main/
        ├── AndroidManifest.xml
        └── java/id/kalinative/app/
            ├── BootstrapActivity.kt   <- entry: unpack rootfs & siapkan proot
            └── TerminalActivity.kt    <- placeholder, diganti terminal-view dari Termux

## Rencana file berikutnya (fase 1)

- app/terminal-emulator/  (vendor module Termux, Apache-2.0)
- app/terminal-view/      (vendor module Termux, Apache-2.0)
- app/src/main/jniLibs/arm64-v8a/libproot.so   (proot statis dari paket Termux)
- app/src/main/assets/scripts/kali-launch.sh   (env + loader invocation)
- DownloadHelper (on-device rootfs fetch & unpack: XZ streaming).

## Konvensi

- package: id.kalinative.app
- rootfs  : filesDir/kali/rootfs
- tar     : filesDir/kali/rootfs.tar.xz
- proot   : dieksekusi dari nativeLibraryDir (PackageManager melepas .so libs
            dengan exec perm — motif & hindari W^X issue).
