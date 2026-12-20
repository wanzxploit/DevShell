Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap dirilis di bawah lisensi khusus, yang didasarkan pada (tetapi tidak
kompatibel dengan) GPLv2. Lisensi Nmap mengizinkan penggunaan gratis oleh
pengguna akhir, dan kami juga menawarkan lisensi komersial bagi perusahaan
yang ingin mendistribusikan ulang teknologi Nmap bersama produk mereka.
Lihat [Nmap Copyright and Licensing](https://nmap.org/book/man-legal.html)
untuk detail selengkapnya.

Versi terbaru dari perangkat lunak ini beserta penginstal biner untuk Windows,
macOS, dan Linux (RPM) tersedia di
[Nmap.org](https://nmap.org/download.html)

Dokumentasi lengkap juga tersedia
[di situs web Nmap.org](https://nmap.org/docs.html).

Pertanyaan dan saran dapat dikirimkan ke
[milis Nmap-dev](https://nmap.org/mailman/listinfo/dev).

Menginstal
----------
Idealnya, Anda cukup mengetikkan:

    ./configure
    make
    make install

Untuk catatan yang jauh lebih mendalam tentang kompilasi, instalasi, dan
penghapusan, baca [Nmap Install Guide](https://nmap.org/book/install.html)
di Nmap.org.

Menggunakan Nmap
----------
Nmap memiliki banyak fitur, tetapi memulainya semudah menjalankan `nmap
scanme.nmap.org`. Menjalankan `nmap` tanpa parameter apa pun akan memberikan
daftar yang bermanfaat tentang opsi-opsi yang paling umum, yang dibahas
secara mendalam di [halaman man](https://nmap.org/book/man.html). Pengguna
yang lebih menyukai antarmuka grafis dapat menggunakan
[Zenmap front-end](https://nmap.org/zenmap/) yang disertakan.

Berkontribusi
------------
Informasi tentang cara melaporkan bug dan berkontribusi pada proyek Nmap
dapat ditemukan di berkas [HACKING](HACKING) dan
[CONTRIBUTING.md](CONTRIBUTING.md).
