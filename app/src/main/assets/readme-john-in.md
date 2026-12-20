[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

Ini adalah versi "jumbo" John the Ripper yang ditingkatkan oleh komunitas.
Versi ini memuat banyak kode, dokumentasi, dan data yang dikontribusikan
oleh para pengembang jumbo serta komunitas pengguna. Menambahkan kode baru
ke jumbo itu mudah dan persyaratan kualitasnya rendah, meskipun belakangan
kami mulai menyaring semua kontribusi dengan pengujian otomatis yang cukup
ketat. Ini berarti Anda mendapatkan banyak fungsionalitas yang belum tentu
"matang", yang pada gilirannya berarti bug pada kode tersebut dapat diharapkan.

Halaman utama John the Ripper adalah:

https://www.openwall.com/john/

Jika Anda memiliki komentar tentang rilis ini atau tentang JtR secara umum,
silakan bergabung dengan milis john-users dan kirimkan tulisan Anda di sana:

https://www.openwall.com/lists/john-users/

Untuk kontribusi pada John the Ripper jumbo, silakan gunakan pull request di
GitHub:

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

Dokumentasi dasar inti John the Ripper disertakan di bawah ini.

---

##	John the Ripper, pemecah kata sandi.

John the Ripper adalah pemecah kata sandi yang cepat, saat ini tersedia untuk
banyak varian Unix, macOS, Windows, DOS, BeOS, dan OpenVMS (varian terakhir
memerlukan patch kontribusi). Tujuan utamanya adalah mendeteksi kata sandi
Unix yang lemah. Selain beberapa tipe hash kata sandi crypt(3) yang paling umum
ditemukan pada berbagai varian Unix, yang didukung langsung tanpa pengaturan
tambahan adalah hash Kerberos/AFS dan Windows LM, serta tripcodes berbasis DES,
ditambah ratusan hash dan cipher tambahan pada versi "-jumbo".


##	Cara menginstal.

Lihat [INSTALL](doc/INSTALL) untuk informasi tentang cara menginstal John di
sistem Anda.


##	Cara menggunakan.

Untuk menjalankan John, Anda perlu memberinya beberapa berkas kata sandi dan
secara opsional menentukan mode cracking, seperti ini, dengan menggunakan urutan
mode bawaan dan dengan asumsi bahwa "passwd" adalah salinan berkas kata sandi Anda:

	john passwd

atau, untuk membatasinya hanya pada mode wordlist, tetapi mengizinkan
penggunaan aturan word mangling:

	john --wordlist=password.lst --rules passwd

Kata sandi yang berhasil dipecahkan akan dicetak ke terminal dan disimpan
dalam berkas bernama $JOHN/john.pot (dalam dokumentasi dan dalam berkas
konfigurasi John, "$JOHN" merujuk pada "direktori home" John; berkas
direktori mana yang sebenarnya dimaksud tergantung pada cara Anda menginstal
John). Berkas $JOHN/john.pot juga digunakan untuk tidak memuat hash kata
sandi yang sudah Anda pecahkan saat Anda menjalankan John berikutnya.

Untuk mengambil kata sandi yang telah dipecahkan, jalankan:

	john --show passwd

Saat melakukan cracking, Anda dapat menekan sembarang tombol untuk melihat
status, atau 'q' atau Ctrl-C untuk membatalkan sesi sambil menyimpan
keadaannya ke sebuah berkas ($JOHN/john.rec secara bawaan). Jika Anda
menekan Ctrl-C untuk kedua kalinya sebelum John sempat menyelesaikan
penanganan Ctrl-C pertama Anda, John akan langsung berhenti tanpa menyimpan.
Secara bawaan, keadaan juga disimpan setiap 10 menit untuk memungkinkan
pemulihan jika terjadi crash.

Untuk melanjutkan sesi yang terputus, jalankan:

	john --restore

Ini hanyalah hal-hal paling penting yang dapat Anda lakukan dengan John.
Untuk daftar lengkap opsi baris perintah dan untuk contoh penggunaan yang
lebih rumit, Anda dapat merujuk ke OPTIONS dan EXAMPLES masing-masing.

Harap perhatikan bahwa distribusi "binary" (pra-kompilasi) John mungkin
menyertakan executable alternatif, bukan hanya "john". Anda mungkin perlu
memilih executable yang paling sesuai dengan sistem Anda, misalnya "john-omp"
untuk memanfaatkan beberapa CPU dan/atau inti CPU.


##	Fitur.

John the Ripper dirancang agar kaya fitur sekaligus cepat. Program ini
menggabungkan beberapa mode cracking dalam satu program dan sepenuhnya dapat
dikonfigurasi sesuai kebutuhan khusus Anda (Anda bahkan dapat mendefinisikan
mode cracking kustom menggunakan compiler bawaan yang mendukung subset dari C).
Selain itu, John tersedia untuk beberapa platform berbeda, yang memungkinkan
Anda menggunakan cracker yang sama di mana saja (Anda bahkan dapat melanjutkan
sesi cracking yang Anda mulai di platform lain).

Secara bawaan, John mendukung (dan mendeteksi secara otomatis) tipe hash Unix
crypt(3) berikut: DES tradisional, "bigcrypt", DES diperluas BSDI,
FreeBSD berbasis MD5 (juga digunakan pada Linux dan di Cisco IOS),
dan OpenBSD berbasis Blowfish (kini juga digunakan pada beberapa distribusi
Linux dan didukung oleh versi Solaris terbaru). Juga didukung secara bawaan
adalah hash Kerberos/AFS dan Windows LM (berbasis DES), serta tripcodes
berbasis DES.

Saat berjalan pada distribusi Linux dengan glibc 2.7+, John 1.7.6+ secara
tambahan mendukung (dan mendeteksi secara otomatis) hash SHA-crypt (yang
sebenarnya digunakan oleh versi terbaru Fedora dan Ubuntu), dengan
paralelisasi OpenMP opsional (memerlukan GCC 4.2+, perlu diaktifkan secara
eksplisit saat kompilasi dengan menghapus tanda komentar pada baris OMPFLAGS
yang sesuai di dekat awal Makefile).

Demikian pula, saat berjalan pada versi terbaru Solaris, John 1.7.6+
mendukung dan mendeteksi secara otomatis hash SHA-crypt dan SunMD5, juga
dengan paralelisasi OpenMP opsional (memerlukan GCC 4.2+ atau Sun Studio
terbaru, perlu diaktifkan secara eksplisit saat kompilasi dengan menghapus
tanda komentar pada baris OMPFLAGS yang sesuai di dekat awal Makefile, dan
saat runtime dengan mengatur variabel lingkungan OMP_NUM_THREADS ke jumlah
thread yang diinginkan).

Versi "-jumbo" menambahkan dukungan untuk ratusan tipe hash dan cipher
tambahan, termasuk implementasi bawaan yang cepat untuk SHA-crypt dan SunMD5,
hash kata sandi Windows NTLM (berbasis MD4), berbagai hash kata sandi
pengguna macOS dan Mac OS X, hash cepat seperti raw MD5, SHA-1, SHA-256, dan
SHA-512 (yang secara historis banyak "disalahgunakan" oleh "aplikasi web"
untuk kata sandi), berbagai hash kata sandi "aplikasi web" lainnya, berbagai
hash kata sandi server SQL dan LDAP, serta banyak tipe hash lainnya, ditambah
banyak non-hash seperti kunci privat SSH, berkas skeykeys S/Key,
Kerberos TGT, sistem berkas terenkripsi seperti berkas .dmg macOS dan
"sparse bundles", arsip terenkripsi seperti ZIP (PKZIP klasik dan
WinZip/AES), RAR, dan 7z, berkas dokumen terenkripsi seperti PDF dan
Microsoft Office - dan itu hanyalah beberapa contoh. Untuk memuat beberapa
berkas besar ini untuk dipecahkan, program *2john yang disertakan yang
sesuai harus digunakan terlebih dahulu, lalu keluarannya diberikan ke
JtR -jumbo.


##	Antarmuka Pengguna Grafis (GUI).

Tersedia GUI resmi untuk John the Ripper: Johnny.

Meskipun Johnny diorientasikan pada JtR core, semua fungsionalitas dasar
diasumsikan berfungsi pada semua versi, termasuk jumbo.

Johnny adalah program terpisah, oleh karena itu Anda perlu menginstal
John the Ripper untuk dapat menggunakannya.

Informasi lebih lanjut tentang Johnny dan rilisnya ada di wiki:

https://openwall.info/wiki/john/johnny


##	Dokumentasi.

Sisa dokumentasi berada dalam berkas-berkas terpisah, yang tercantum di sini
dalam urutan baca yang disarankan:

* [INSTALL](doc/INSTALL) - instruksi instalasi
* [OPTIONS](doc/OPTIONS) - opsi baris perintah dan utilitas tambahan
* [MODES](doc/MODES) - mode cracking: apa itu
* [CONFIG](doc/CONFIG) (*) - cara mengustomisasi
* [RULES](doc/RULES) (*) - sintaks aturan wordlist
* [EXTERNAL](doc/EXTERNAL) (*) - mendefinisikan mode eksternal
* [EXAMPLES](doc/EXAMPLES) - contoh penggunaan - sangat disarankan
* [FAQ](doc/FAQ) - coba tebak
* [CHANGES](doc/CHANGES) (*) - riwayat perubahan
* [CONTACT](doc/CONTACT) (*) - cara menghubungi penulis atau memperoleh dukungan
* [CREDITS](doc/CREDITS) (*) - kredit
* [LICENSE](doc/LICENSE) - hak cipta dan ketentuan lisensi
* [COPYING](doc/COPYING) - GNU GPL versi 2, seperti yang dirujuk oleh LICENSE di atas

(*) sebagian besar pengguna dapat melewati ini dengan aman.

Ada banyak berkas dokumentasi tambahan di direktori "doc" milik jumbo,
yang juga akan ingin Anda jelajahi.

Selamat membaca!
