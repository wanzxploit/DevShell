# Binwalk v3

Ini adalah versi terbaru dari alat analisis firmware Binwalk, ditulis ulang dalam Rust demi kecepatan dan akurasi.

![binwalk v3](images/binwalk_animated.svg)

## Apa fungsinya?

Binwalk dapat mengidentifikasi, dan secara opsional mengekstrak, berkas dan data yang telah disematkan di dalam berkas lain.

Meskipun fokus utamanya adalah analisis firmware, alat ini mendukung beragam [jenis berkas dan data](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures).

Melalui [analisis entropi](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs), alat ini bahkan dapat membantu mengidentifikasi kompresi atau enkripsi yang tidak diketahui!

Binwalk dapat disesuaikan dan [diintegrasikan](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) ke dalam proyek Rust Anda sendiri.

## Bagaimana cara mendapatkannya?

Cara termudah untuk menginstal Binwalk beserta semua dependensinya adalah dengan [membangun image Docker](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image).

Binwalk juga dapat [diinstal](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) melalui pengelola paket Rust.

Atau, Anda bisa [mengompilasi dari kode sumber](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)!

## Bagaimana cara menggunakannya?

Penggunaannya _**sederhana**_, analisisnya _**cepat**_, dan hasilnya _**terperinci**_:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

Gunakan `--help`, atau lihat [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) untuk opsi-opsi yang lebih lanjut!
