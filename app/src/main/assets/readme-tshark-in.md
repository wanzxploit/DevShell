Informasi Umum
-------------------

Wireshark adalah penganalisis lalu lintas jaringan, atau "sniffer", untuk Linux, macOS,
\*BSD dan sistem operasi Unix lainnya serta sistem mirip Unix, dan untuk Windows.
Wireshark menggunakan Qt, sebuah library antarmuka pengguna grafis, serta libpcap dan npcap sebagai
library untuk menangkap dan menyaring paket.

Distribusi Wireshark juga dilengkapi dengan TShark, yaitu
sniffer berorientasi baris (mirip dengan snoop milik Sun atau tcpdump) yang menggunakan
kode dissect, pembacaan/penulisan file capture, dan penyaringan paket
yang sama dengan Wireshark, serta editcap, yaitu program untuk membaca file
capture dan menulis paket-paket dari file capture tersebut, kemungkinan dalam
format file capture yang berbeda, dengan beberapa paket yang mungkin dihapus
dari capture.

Rumah resmi Wireshark adalah https://www.wireshark.org.

Distribusi terbaru dapat ditemukan di subdirektori https://www.wireshark.org/download


Instalasi
------------

Proyek Wireshark rutin dibangun dan diuji pada platform-platform berikut:

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Paket instalasi resmi tersedia untuk Microsoft Windows dan
macOS.

Wireshark tersedia sebagai paket standar maupun paket tambahan untuk banyak
sistem operasi populer dan distribusi Linux termasuk Debian, Ubuntu, Fedora,
CentOS, RHEL, Arch, Gentoo, openSUSE, FreeBSD, DragonFly BSD, NetBSD, dan
OpenBSD.

Selain itu, Wireshark juga tersedia melalui banyak sistem pengemasan pihak ketiga
seperti pkgsrc, OpenCSW, Homebrew, dan MacPorts.

Wireshark seharusnya dapat berjalan di sistem-sistem mirip Unix lainnya tanpa terlalu banyak
masalah.

Dalam beberapa kasus, versi terbaru Wireshark mungkin tidak mendukung
sistem operasi Anda. Hal ini berlaku untuk Windows XP, yang didukung oleh
Wireshark 1.10 dan versi sebelumnya. Dalam kasus lain, paket standar
Wireshark mungkin saja sudah usang. Hal ini berlaku untuk Solaris dan HP-UX.

Python 3 diperlukan untuk membangun Wireshark. AsciiDoctor diperlukan untuk membangun
dokumentasi, termasuk halaman man. Perl dan flex diperlukan
untuk menghasilkan sebagian kode sumber.

Oleh karena itu, Anda harus menginstal Python 3, AsciiDoctor, dan GNU "flex" ("lex"
vanilla tidak akan berfungsi) pada sistem yang tidak memilikinya. Anda mungkin juga perlu
menginstal Perl.

Instruksi instalasi lengkap dapat ditemukan di file INSTALL dan di
Developer's Guide di https://www.wireshark.org/docs/wsdg_html_chunked/

Lihat juga file README._OS_ yang sesuai untuk instruksi instalasi
yang spesifik per OS.

Penggunaan
-----

Untuk dapat menangkap paket dari jaringan, Anda perlu menjadikan program
dumpcap set-UID ke root atau Anda perlu memiliki akses ke entri yang sesuai
di bawah `/dev` jika sistem Anda mengarah ke sana (sistem turunan BSD,
dan sistem seperti Solaris serta HP-UX yang mendukung DLPI,
umumnya termasuk dalam kategori ini). Meskipun mungkin menggoda untuk
menjadikan executable Wireshark dan TShark setuid root, atau menjalankannya sebagai
root, mohon jangan lakukan itu. Proses capture telah diisolasi di dumpcap;
program sederhana ini lebih kecil kemungkinannya mengandung celah keamanan dan dengan demikian
lebih aman untuk dijalankan sebagai root.

Silakan lihat halaman man untuk penjelasan setiap opsi baris perintah
dan fitur antarmuka.


Jenis File Ganda
-------------------

Wireshark dapat membaca paket dari sejumlah jenis file yang berbeda. Lihat
halaman man Wireshark atau Panduan Pengguna Wireshark untuk daftar
format file yang didukung.

Wireshark dapat membaca versi terkompresi dari file-file tersebut secara transparan jika
library kompresi yang diperlukan tersedia saat Wireshark dikompilasi.
Format kompresi yang didukung saat ini adalah:

- GZIP
- LZ4
- ZSTD

GZIP dan LZ4 (saat menggunakan blok independen, yang merupakan default) mendukung
fast random seeking, yang memberikan kinerja GUI jauh lebih baik pada file berukuran besar.
Salah satu format kompresi ini dapat dinonaktifkan saat waktu kompilasi dengan memberikan
opsi yang sesuai ke cmake, yaitu `cmake -DENABLE_ZLIB=OFF`,
`cmake -DENABLE_LZ4=OFF`, atau `cmake -DENABLE_ZSTD=OFF`.

Meskipun Wireshark dapat membaca file iptrace AIX, dokumentasi tentang
perintah packet-trace iptrace AIX sangat terbatas. Perintah `iptrace`
menjalankan sebuah daemon yang harus Anda matikan untuk menghentikan trace. Melalui
eksperimen, tampaknya mengirim sinyal HUP ke daemon iptrace tersebut
menyebabkan shutdown yang rapi dan paket yang lengkap ditulis
ke file trace. Jika sebagian paket tersimpan di bagian akhir, Wireshark
akan mengeluh saat membaca file tersebut, tetapi Anda tetap dapat membaca semua
paket lainnya. Jika hal ini terjadi, mohon beri tahu pengembang Wireshark
di wireshark-dev@wireshark.org; jangan lupa mengirimkan kami salinan file trace
tersebut jika ukurannya kecil dan tidak berisi data sensitif.

Dukungan untuk produk Lucent/Ascend terbatas pada output debug trace
yang dihasilkan oleh seri produk MAX dan Pipeline. Wireshark dapat membaca
output dari perintah `wandsession`, `wandisplay`, `wannext`, dan `wdd`.

Wireshark juga dapat membaca output dump trace dari rangkaian router ISDN Toshiba
"Compact Router" (TR-600 dan TR-650). Anda dapat melakukan telnet ke router
dan memulai sesi dump dengan `snoop dump`.

Output debug L2 CoSine juga dapat dibaca oleh Wireshark. Untuk mendapatkan output
debug L2, pertama-tama masuk ke mode diags lalu gunakan perintah
`create-pkt-log-profile` dan `apply-pkt-lozg-profile` di bawah kategori
layer-2. Untuk detail lebih lanjut tentang cara menggunakan perintah-perintah ini, Anda
sebaiknya memeriksa perintah help dengan `layer-2 create ?` atau `layer-2 apply ?`.

Untuk menggunakan trace Lucent/Ascend, Toshiba, dan CoSine dengan Wireshark, Anda harus
menangkap output trace ke sebuah file di disk. Trace terjadi di dalam
router dan router tidak memiliki cara untuk menyimpan trace ke file untuk Anda.
Cara mudah untuk melakukannya di Unix adalah menjalankan `telnet <ascend> | tee <outfile>`.
Atau, jika sistem Anda memiliki perintah "script" terinstal, Anda dapat menyimpan
sesi shell, termasuk telnet, ke sebuah file. Sebagai contoh, untuk mencatat ke file
bernama tracefile.out:

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~


Resolusi Nama
---------------

Wireshark akan mencoba menggunakan kemampuan resolusi nama terbalik
saat mendekode paket IPv4 dan IPv6.

Jika Anda ingin mematikan resolusi nama saat menggunakan Wireshark, jalankan
Wireshark dengan opsi `-n` untuk mematikan semua resolusi nama (termasuk
resolusi alamat MAC dan nomor port TCP/UDP/SMTP menjadi nama) atau
dengan opsi `-N mt` untuk mematikan resolusi nama untuk semua
alamat lapisan jaringan (IPv4, IPv6, IPX).

Anda dapat menjadikannya sebagai pengaturan bawaan dengan membuka dialog Preferences
melalui item Preferences di menu Edit, memilih "Name resolution",
mematikan opsi resolusi nama yang sesuai, lalu mengklik "OK".


SNMP
----

Wireshark dapat melakukan dekoding dasar untuk paket SNMP; Wireshark juga dapat menggunakan
library libsmi untuk dekoding yang lebih canggih dengan membaca file MIB
dan menggunakan informasi dalam file tersebut untuk menampilkan OID dan
nilai variable binding dengan cara yang lebih ramah. CMake akan otomatis
menentukan apakah Anda memiliki library libsmi di sistem Anda. Jika Anda
memiliki library libsmi tetapi _tidak_ ingin Wireshark menggunakannya, Anda dapat menjalankan
cmake dengan opsi `-DENABLE_SMI=OFF`.

Cara Melaporkan Bug
-------------------

Wireshark terus dikembangkan, sehingga ada kemungkinan Anda
menemukan bug saat menggunakannya. Silakan laporkan bug di https://gitlab.com/wireshark/wireshark/-/issues.
Pastikan Anda memasukkan ke dalam laporan bug:

1. Informasi build lengkap dari item "About Wireshark"
   di menu Help atau output dari `wireshark -v` untuk
   bug Wireshark dan output dari `tshark -v` untuk bug TShark;

2. Jika bug terjadi di Linux, distribusi Linux yang
   Anda gunakan, dan versi distribusi tersebut;

3. Perintah yang Anda gunakan untuk memanggil Wireshark, jika Anda menjalankan
   Wireshark dari baris perintah, atau TShark, jika Anda menjalankan
   TShark, dan urutan operasi yang Anda lakukan yang
   menyebabkan bug muncul.

Jika bug dipicu oleh file trace tertentu, mohon pastikan untuk
melampirkan ke laporan bug sebuah file trace beserta deskripsi bug Anda. Jika
file trace berisi informasi sensitif (misalnya, kata sandi), maka mohon
jangan mengirimkannya.

Jika Wireshark mati dengan error 'segmentation violation', 'bus error',
'abort', atau error lain yang menghasilkan file core dump UNIX, Anda dapat
sangat membantu para pengembang jika Anda memiliki debugger terinstal. Stack
trace dapat diperoleh dengan menggunakan debugger Anda ('gdb' dalam contoh ini),
binary wireshark, dan file core yang dihasilkan. Berikut contoh
cara menggunakan perintah 'backtrace' dari gdb untuk melakukannya.

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

File core dump mungkin bernama "wireshark.core" alih-alih "core" di
beberapa platform (misalnya, sistem BSD). Jika Anda mendapatkan core dump
dari TShark alih-alih Wireshark, gunakan "tshark" sebagai argumen pertama
debugger; core dump mungkin bernama "tshark.core".

Lisensi
-------

Wireshark didistribusikan di bawah GNU GPLv2. Lihat file COPYING untuk
teks lengkap lisensinya. Bila ragu, teks lengkapnya adalah bagian yang
mengikat secara hukum. Catatan-catatan ini hanya untuk memudahkan orang yang tidak
terbiasa dengan GPLv2.

Tidak ada batasan pada penggunaannya. Ada batasan pada distribusinya
dalam bentuk sumber maupun biner.

Sebagian besar bagian Wireshark dilindungi oleh lisensi "GPL versi 2 atau lebih baru".
Beberapa file dilindungi oleh lisensi berbeda yang kompatibel dengan
GPLv2.

Sebagai pengecualian yang menonjol, beberapa utilitas yang didistribusikan bersama kode sumber Wireshark
dilindungi oleh lisensi lain yang tidak langsung kompatibel dengan
GPLv2. Ini tidak masalah, karena hanya tools-nya sendiri yang dilisensikan dengan cara ini,
output dari tools tersebut tidak dianggap sebagai karya turunan, sehingga dapat dengan aman
dilisensikan untuk penggunaan Wireshark. Sebagian kecil dari tools-tools ini antara lain:
 - utilitas pidl (tools/pidl) dilisensikan di bawah GPLv3+.

Sebagian bagian Wireshark dapat dibangun dan didistribusikan sebagai library. Bagian-bagian
ini tetap dilindungi oleh GPL, dan TIDAK oleh Lesser General Public
License atau lisensi lain apa pun.

Jika Anda mengintegrasikan seluruh atau sebagian Wireshark ke dalam aplikasi Anda sendiri dan Anda
memilih untuk mempublikasikan atau merilisnya, maka karya gabungan tersebut harus dirilis di bawah
ketentuan GPLv2.


Penafian
----------

Tidak ada jaminan, tersurat maupun tersirat, yang terkait dengan produk ini.
Gunakan dengan risiko Anda sendiri.


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>
