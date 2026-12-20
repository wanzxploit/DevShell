# Catatan build pada host Kali ARM64

## Masalah: AAPT2 x86_64

Google hanya merilis `aapt2` untuk linux-x86_64. Host kita ARM64 → daemon
AAPT2 gagal start (`AAPT2 aapt2-8.5.2-...linux Daemon #0: Daemon startup failed`).

## Solusi yang dipakai

Paket Debian `aapt` (arm64, glibc) + dependensinya, di-extract tanpa root:

```
cd ~/aaptdeb
apt-get download aapt android-libaapt android-libandroidfw android-libbase \
                 android-liblog android-libutils android-libziparchive android-libcutils \
                 android-libbacktrace 7zip
# extract semua ke ./x
dpkg-deb -x *.deb x
mkdir libs && cp x/usr/lib/aarch64-linux-gnu/android/lib*.so* libs/
cp x/usr/lib/7zip/7z.so libs/
LD_LIBRARY_PATH=$PWD/libs ./x/usr/bin/aapt2 version   # -> 2.19-debian
```

Lalu di `~/kalinative/gradle.properties`:

```
android.aapt2FromMavenOverride=/home/kali/aaptdeb/x/usr/bin/aapt2
```

dan saat menjalankan gradle:

```
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-arm64
export LD_LIBRARY_PATH=/home/kali/aaptdeb/libs
~/kalinative-tools/gradle-8.7/bin/gradle assembleDebug
```

## Komponen binary yang dibundel di APK

| Komponen | Sumber | Peran |
|---|---|---|
| libproot.so | Termux proot 5.1.107 (arm64, bionic) | launch rootfs |
| libproot_loader.so | idem | helper proot |
| libtermux.so | APK Termux v0.118.3 (F-Droid) | JNI pty terminal |
| libtalloc.so.2 / libandroid-shmem.so | paket Termux | deps proot (LD_LIBRARY_PATH) |

## Vendor source

- terminal-emulator & terminal-view: tag v0.118.3 termux-app (Apache-2.0)
- apt-get download .deb tanpa root itu legal & otentik (repo official)
