#!/bin/sh
# Build libdevshellcore.so (arm64) untuk DevShell — hybrid Kotlin + Rust.
# Murni Rust: tidak butuh clang/CC sama sekali. Linker memakai rust-lld
# bawaan rustc; sysroot diambil dari NDK terpasang (data saja, jalan di
# host arm64 maupun x86_64).
# Prasyarat: rustup (target aarch64-linux-android) + NDK terpasang.
# Hasil: app/src/main/jniLibs/arm64-v8a/libdevshellcore.so
set -eu
cd "$(dirname "$0")/devshell-core"
export PATH="$HOME/.cargo/bin:$PATH"
NDK="${ANDROID_NDK_HOME:-$(ls -d "$HOME"/Android/Sdk/ndk/* | sort -V | tail -1)}"
PREBUILT="$(ls -d "$NDK"/toolchains/llvm/prebuilt/* | head -1)"
SYSROOT="$PREBUILT/sysroot"
LLD="$(find "$HOME"/.rustup/toolchains -name 'rust-lld' -type f | head -1)"
# NDK30 tidak menyediakan stub libunwind.so (runtime device yang punya) —
# linker butuh file-nya ada: buat stub kosong dari crtbegin_so.o.
mkdir -p .cargo/stubs
ln -sf "$LLD" .cargo/stubs/ld.lld
./.cargo/stubs/ld.lld -shared --soname=libunwind.so \
  "$SYSROOT/usr/lib/aarch64-linux-android/26/crtbegin_so.o" \
  -o .cargo/stubs/libunwind.so
echo "NDK=$NDK SYSROOT=$SYSROOT LLD=$LLD"
mkdir -p .cargo
cat > .cargo/config.toml <<EOF
[target.aarch64-linux-android]
linker = "$LLD"
rustflags = [
  "-L", "native=$PWD/.cargo/stubs",
  "-C", "link-arg=--sysroot=$SYSROOT",
  "-L", "native=$SYSROOT/usr/lib/aarch64-linux-android/26",
  "-L", "native=$SYSROOT/usr/lib/aarch64-linux-android",
]
EOF
cargo build --release --target aarch64-linux-android
mkdir -p ../../app/src/main/jniLibs/arm64-v8a
cp target/aarch64-linux-android/release/libdevshellcore.so \
   ../../app/src/main/jniLibs/arm64-v8a/libdevshellcore.so
echo "OK -> app/src/main/jniLibs/arm64-v8a/libdevshellcore.so"
