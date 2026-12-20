
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       Many modules were written by David (dot) Maciejak @ gmail (dot) com
                 BFG code by Jan Dlabal <dlabaljan@gmail.com>

  		    Licensed under AGPLv3 (see LICENSE file)

           Mohon jangan digunakan di organisasi militer atau dinas rahasia,
                          atau untuk tujuan ilegal.
      (Ini adalah keinginan penulis dan tidak mengikat. Banyak orang yang
       bekerja di organisasi-organisasi tersebut memang tidak peduli pada
        hukum dan etika. Anda bukan salah satu dari "orang baik" jika
                          Anda mengabaikan hal ini.)

           CATATAN: Tidak, ini memang bukan dokumen markdown! old school!


Hydra dalam kondisi GitHub terbarunya dapat diunduh langsung melalui Docker:
```
docker pull vanhauser/hydra
```


PENDAHULULAN
------------
Nomor satu dari celah keamanan terbesar adalah kata sandi, sebagaimana
ditunjukkan oleh setiap studi keamanan kata sandi.
Alat ini adalah kode proof-of-concept untuk memberi para peneliti dan
konsultan keamanan kemungkinan untuk menunjukkan betapa mudahnya memperoleh
akses tidak sah dari jarak jauh ke sebuah sistem.

ALAT INI HANYA UNTUK TUJUAN LEGAL!

Sudah ada beberapa alat peretas login yang tersedia; namun, tidak satu pun
dari mereka mendukung lebih dari satu protokol untuk menyerang atau
mendukung koneksi yang diparalelkan.

Alat ini telah diuji untuk dikompilasi dengan bersih pada Linux,
Windows/Cygwin, Solaris, FreeBSD/OpenBSD, QNX (Blackberry 10), dan MacOS.

Saat ini, alat ini mendukung protokol berikut:
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 and v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC and XMPP.

Namun, mesin modul untuk layanan baru sangatlah mudah, jadi tidak akan
butuh waktu lama sampai lebih banyak layanan lagi didukung.
Bantuan Anda dalam menulis, menyempurnakan, atau memperbaiki modul sangat
dihargai!! :-)



DI MANA MENDAPATKAN
-------------------
Anda selalu dapat menemukan versi rilis/produksi terbaru Hydra di halaman
proyeknya di https://github.com/vanhauser-thc/thc-hydra/releases
Jika Anda tertarik dengan kondisi pengembangan saat ini, repositori
pengembangan publik ada di GitHub:
  svn co https://github.com/vanhauser-thc/thc-hydra
 atau
  git clone https://github.com/vanhauser-thc/thc-hydra
Gunakan versi pengembangan dengan risiko Anda sendiri. Versi ini berisi
fitur-fitur baru dan bug-bug baru. Segala sesuatunya mungkin tidak berfungsi!

Sebagai alternatif (dan lebih mudah), Anda dapat menariknya sebagai
kontainer Docker:
```
docker pull vanhauser/hydra
```


CARA KOMPILASI
--------------
Untuk mengonfigurasi, mengompilasi, dan menginstal Hydra, cukup ketik:

```
./configure
make
make install
```

Jika Anda menginginkan modul SSH, Anda harus menyiapkan libssh (bukan
libssh2!) pada sistem Anda, dapatkan dari https://www.libssh.org; untuk
dukungan ssh v1 Anda juga perlu menambahkan opsi "-DWITH_SSH1=On" pada
baris perintah cmake.
PENTING: Jika Anda mengompilasi di macOS, Anda harus melakukan ini - jangan
instal libssh melalui Homebrew.

Jika Anda menggunakan Ubuntu/Debian, ini akan menginstal pustaka
tambahan yang dibutuhkan untuk beberapa modul opsional (perhatikan bahwa
beberapa mungkin tidak tersedia di distribusi Anda):

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

Ini mengaktifkan semua modul dan fitur opsional kecuali untuk Oracle,
SAP R/3, NCP, dan protokol filing Apple - yang perlu Anda unduh dan
instal dari situs web vendor-nya.

Untuk semua turunan Linux lainnya dan sistem berbasis BSD, gunakan
penginstal perangkat lunak sistem dan cari pustaka dengan nama serupa,
seperti pada perintah di atas. Dalam semua kasus lain, Anda harus
mengunduh semua pustaka sumber dan mengompilasinya secara manual.



PLATFORM YANG DIDUKUNG
----------------------
- Semua platform UNIX (Linux, *BSD, Solaris, dll.)
- MacOS (pada dasarnya klon BSD)
- Windows dengan Cygwin (baik IPv4 maupun IPv6)
- Sistem seluler berbasis Linux, MacOS, atau QNX (misalnya Android, iPhone, Blackberry 10, Zaurus, iPaq)



CARA MENGGUNAKAN
----------------
Jika Anda hanya memasukkan `hydra`, Anda akan melihat ringkasan singkat
dari opsi-opsi penting yang tersedia.
Ketik `./hydra -h` untuk melihat semua opsi baris perintah yang tersedia.

Perhatikan bahwa TIDAK ada file login/password yang disertakan. Buatlah
sendiri. Namun, sebuah daftar kata sandi bawaan tersedia; gunakan
"dpl4hydra.sh" untuk membuat daftar.

Untuk pengguna Linux, sebuah GTK GUI tersedia; coba `./xhydra`

Untuk penggunaan baris perintah, sintaksnya adalah sebagai berikut:
 Untuk menyerang satu target atau sebuah jaringan, Anda dapat menggunakan
 gaya baru "://":
  hydra [some command line options] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 Mode lama juga dapat digunakan untuk hal ini, dan selain itu, jika Anda
 ingin menentukan target Anda dari sebuah file teks; Anda *harus*
 menggunakan yang ini:

```
hydra [some command line options] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

Melalui opsi baris perintah, Anda menentukan login mana yang akan dicoba,
password mana, apakah SSL harus digunakan, berapa banyak tugas paralel
yang digunakan untuk penyerangan, dll.

PROTOCOL adalah protokol yang ingin Anda gunakan untuk menyerang, misalnya
ftp, SMTP, http-get atau banyak lainnya yang tersedia
TARGET adalah target yang ingin Anda serang
MODULE-OPTIONS adalah nilai-nilai opsional yang spesifik per modul PROTOCOL

PERTAMA - pilih target Anda
 Anda memiliki tiga opsi tentang cara menentukan target yang ingin Anda
 serang:
  1. Satu target pada baris perintah: cukup masukkan alamat IP atau DNS
  2. Rentang jaringan pada baris perintah: spesifikasi CIDR seperti
     "192.168.0.0/24"
  3. Daftar host dalam sebuah file teks: satu baris per entri (lihat di bawah)

KEDUA - pilih protokol Anda
 Cobalah untuk menghindari telnet, karena tidak andal untuk mendeteksi
 percobaan login yang benar atau salah.
 Gunakan port scanner untuk melihat protokol mana yang aktif pada target.

KETIGA - periksa apakah modul memiliki parameter opsional
 hydra -U PROTOCOL
 mis. hydra -U smtp

KEEMPAT - port tujuan
 Ini opsional; jika tidak ada port yang diberikan, port bawaan umum untuk
 PROTOCOL digunakan.
 Jika Anda menentukan untuk menggunakan SSL (opsi "-S"), port umum SSL
 digunakan secara bawaan.


Jika Anda menggunakan notasi "://", Anda harus menggunakan tanda kurung
"[" "]" jika Anda ingin memberikan alamat IPv6 atau notasi CIDR
("192.168.0.0/24") untuk diserang:
  hydra [some command line options] ftp://[192.168.0.0/24]/
  hydra [some command line options] -6 smtps://[2001:db8::1]/NTLM

Perhatikan bahwa semua yang dilakukan Hydra hanya IPv4!
Jika Anda ingin menyerang alamat IPv6, Anda harus menambahkan opsi baris
perintah "-6".
Semua serangan kemudian hanya IPv6!

Jika Anda ingin memberikan target Anda melalui file teks, Anda tidak dapat
menggunakan notasi ://, tetapi gunakan gaya lama dan cukup berikan
protokolnya (dan opsi modul):
  hydra [some command line options] -M targets.txt ftp
Anda juga dapat memberikan port untuk setiap entri target dengan
menambahkan ":<port>" setelah entri target dalam file, mis.:

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

Perhatikan bahwa jika Anda ingin menyerang target IPv6, Anda harus
memberikan opsi -6 dan *harus* menaruh alamat IPv6 dalam tanda kurung
dalam file(!) seperti ini:

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

LOGIN DAN KATA SANDI
--------------------
Anda memiliki banyak opsi tentang cara menyerang dengan login dan kata sandi
Dengan -l untuk login dan -p untuk password, Anda memberi tahu Hydra bahwa
ini adalah satu-satunya login dan/atau password yang akan dicoba.
Dengan -L untuk logins dan -P untuk passwords, Anda memberikan file teks
berisi entri-entri. mis.:

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

Selain itu, Anda dapat mencoba password berdasarkan login melalui opsi
"-e". Opsi "-e" memiliki tiga parameter:

```
s - try the login as password
n - try an empty password
r - reverse the login and try it as a password
```

Jika Anda ingin, misalnya, mencoba "login sebagai password" dan "password
kosong", Anda menentukan "-e sn" pada baris perintah.

Tetapi ada dua mode lagi untuk mencoba password selain -p/-P:
Anda dapat menggunakan file teks di mana pasangan login dan password
dipisahkan oleh titik dua, mis.:

```
admin:password
test:test
foo:bar
```

Ini adalah gaya daftar akun bawaan yang umum, yang juga dibuat oleh
generator file akun bawaan dpl4hydra.sh yang disertakan dengan Hydra.
Anda menggunakan file teks semacam itu dengan opsi -C - perhatikan bahwa
dalam mode ini Anda tidak dapat menggunakan opsi -l/-L/-p/-P (namun
-e nsr bisa).
Contoh:

```
hydra -C default_accounts.txt ftp://localhost/
```

Dan terakhir, ada mode brute-force dengan opsi -x (yang tidak dapat Anda
gunakan dengan -p/-P/-C):

```
-x minimum_length:maximum_length:charset
```

Definisi charset adalah `a` untuk huruf kecil, `A` untuk huruf besar,
`1` untuk angka, dan untuk hal lainnya, apa yang Anda berikan adalah
representasi aslinya.
Contoh:

```
-x 1:3:a generate passwords from length 1 to 3 with all lowercase letters
-x 2:5:/ generate passwords from length 2 to 5 containing only slashes
-x 5:8:A1 generate passwords from length 5 to 8 with uppercase and numbers
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v generates length 3 passwords with all 95 characters, and verbose.
```

Contoh:

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

OPSI KHUSUS UNTUK MODUL
-----------------------
Melalui parameter baris perintah ketiga (TARGET SERVICE OPTIONAL) atau opsi
baris perintah -m, Anda dapat memberikan satu opsi ke sebuah modul.
Banyak modul menggunakan ini; beberapa membutuhkannya!

Untuk melihat opsi khusus dari sebuah modul, ketik:

  hydra -U <module>

mis.

  ./hydra -U http-post-form

Opsi khusus dapat diberikan melalui parameter -m, sebagai opsi baris
perintah ketiga atau dalam format service://target/option.

Contoh (semuanya setara):

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

MEMULIHKAN SESI YANG DIBATALKAN/CRASH
------------------------------------
Ketika Hydra dibatalkan dengan Control-C, di-kill, atau crash, ia
meninggalkan file "hydra.restore", yang berisi semua informasi yang
diperlukan untuk memulihkan sesi. File sesi ini ditulis setiap 5 menit.
CATATAN: file hydra.restore TIDAK DAPAT disalin ke platform yang berbeda
(mis. dari little endian ke big endian, atau dari Solaris ke AIX)

CARA SCAN/CRACK MELALUI PROXY
-----------------------------
Variabel lingkungan HYDRA_PROXY_HTTP mendefinisikan web proxy (ini hanya
berfungsi untuk layanan HTTP!).
Sintaks berikut adalah valid:

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

Contoh terakhir adalah file teks yang berisi hingga 64 proxy (dalam
definisi format yang sama seperti contoh-contoh lainnya).

Untuk semua layanan lainnya, gunakan variabel HYDRA_PROXY untuk
scan/crack. Variabel ini menggunakan sintaks yang sama. mis.:

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

sebagai contoh:

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

TIPS TAMBAHAN
----------------
* Urutkan file password Anda berdasarkan kemungkinan dan gunakan opsi -u
  untuk menemukan password jauh lebih cepat!
* Lakukan uniq pada file kamus Anda! Ini dapat menghemat banyak waktu Anda :-)
    cat words.txt | sort | uniq > dictionary.txt
* Jika Anda tahu bahwa target menggunakan kebijakan password (hanya
  mengizinkan pengguna memilih password dengan panjang minimum 6,
  berisi setidaknya satu huruf dan satu angka, dll.) gunakan alat
  pw-inspector, yang disertakan bersama paket hydra, untuk memperkecil
  daftar password:
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


OUTPUT HASIL
------------

Hasil ditampilkan ke stdio bersama dengan informasi lainnya. Melalui opsi
baris perintah -o, hasil juga dapat ditulis ke sebuah file. Dengan -b,
format output dapat ditentukan. Saat ini, yang didukung adalah:

* `text`   - format teks biasa
* `jsonv1` - data JSON menggunakan skema versi 1.x (didefinisikan di bawah).
* `json`   - data JSON menggunakan versi terbaru dari skema; saat ini, hanya
             ada versi 1.

Jika menggunakan output JSON, file hasil mungkin bukan JSON yang valid jika
ada kesalahan serius saat mem-boot Hydra.


Skema JSON
-----------
Berikut adalah contoh output JSON. Catatan tentang beberapa field:

* `errormessages` - sebuah array berisi nol atau lebih string yang biasanya
   dicetak ke stderr di akhir run Hydra. Teksnya sangat bebas bentuknya.
* `success` - indikasi apakah Hydra berjalan dengan benar tanpa error
   (**BUKAN** apakah password ditemukan). Parameter ini bernilai JSON
   `true` atau `false` tergantung pada penyelesaiannya.
* `quantityfound` - Berapa banyak kombinasi username+password yang
   ditemukan.
* `jsonoutputversion` - Versi skema, 1.00, 1.01, 1.11, 2.00, 2.03, dll.
   Hydra akan membuat tuple kedua dari versi selalu dua digit agar lebih
   mudah bagi prosesor hilir (sebagai lawan dari v1.1 vs v1.10).
   Versi-versi tingkat minor bersifat aditif, jadi 1.02 akan berisi lebih
   banyak field daripada versi 1.00 dan akan kompatibel ke belakang.
   Versi 2.x akan merusak sesuatu dari output versi 1.x.

Contoh versi 1.00:
```
{
    "errormessages": [
        "[ERROR] Error Message of Something",
        "[ERROR] Another Message",
        "These are very free form"
    ],
    "generator": {
        "built": "2021-03-01 14:44:22",
        "commandline": "hydra -b jsonv1 -o results.json ... ...",
        "jsonoutputversion": "1.00",
        "server": "127.0.0.1",
        "service": "http-post-form",
        "software": "Hydra",
        "version": "v8.5"
    },
    "quantityfound": 2,
    "results": [
        {
            "host": "127.0.0.1",
            "login": "bill@example.com",
            "password": "bill",
            "port": 9999,
            "service": "http-post-form"
        },
        {
            "host": "127.0.0.1",
            "login": "joe@example.com",
            "password": "joe",
            "port": 9999,
            "service": "http-post-form"
        }
    ],
    "success": false
}
```


KECEPATAN
-----
Melalui fitur pemit-paralelan, alat peretas password ini dapat sangat
cepat; namun, itu tergantung pada protokolnya. Yang tercepat umumnya
POP3 dan FTP.
Bereksperimenlah dengan opsi task (-t) untuk mempercepat semuanya! Semakin
tinggi - semakin cepat ;-) (tetapi terlalu tinggi - dan layanan
dinonaktifkan)



STATISTIK
----------
Dijalankan terhadap SuSE Linux 7.2 di localhost dengan "-C FILE" yang
berisi 295 entri (294 percobaan login tidak valid, 1 valid). Setiap tes
dijalankan tiga kali (hanya untuk "1 task" sekali saja), dan rata-ratanya
dicatat.

```
			P A R A L L E L    T A S K S
SERVICE	1	4	8	16	32	50	64	100	128
------- --------------------------------------------------------------------
telnet	23:20	5:58	2:58	1:34	1:05	0:33	0:45*	0:25*	0:55*
ftp	45:54	11:51	5:54	3:06	1:25	0:58	0:46	0:29	0:32
pop3	92:10	27:16	13:56	6:42	2:55	1:57	1:24	1:14	0:50
imap	31:05	7:41	3:51	1:58	1:01	0:39	0:32	0:25	0:21
```

(*)
Catatan: waktu telnet bisa SANGAT berbeda untuk 64 hingga 128 task! mis.
dengan 128 task, dijalankan empat kali, menghasilkan waktu antara 28 dan
97 detik!
Penyebabnya tidak diketahui...

tebakan per task (dibulatkan ke atas):

  295	74	38	19	10	6	5	3	3

tebakan yang mungkin per koneksi (tergantung pada perangkat lunak dan
konfigurasi server):

  telnet	4
	ftp	6
	pop3	1
	imap	3



BUG & FITUR
---------------
Hydra:
Email saya atau David jika Anda menemukan bug atau jika Anda telah
menulis modul baru.
vh@thc.org (dan cantumkan "antispam" di baris subjek)


Anda harus menggunakan PGP untuk mengenkripsi email ke vh@thc.org :

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
