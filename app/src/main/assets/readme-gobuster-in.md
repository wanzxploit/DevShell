# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 Pendahuluan

> Alat brute-forcing yang cepat dan fleksibel, ditulis dalam Go

**Gobuster** adalah alat brute-forcing direktori/berkas, DNS dan virtual host berperforma tinggi yang ditulis dalam Go. Alat ini dirancang agar cepat, andal, dan mudah digunakan bagi para profesional keamanan dan penguji penetrasi.

## ✨ Fitur

- 🚀 **Performa Tinggi**: Pemindaian multi-thread dengan konkurensi yang dapat dikonfigurasi
- 🔍 **Beragam Mode**: Mode direktori, DNS, virtual host, S3, GCS, TFTP, dan fuzzing
- 🛡️ **Berfokus pada Keamanan**: Dibuat untuk pengujian penetrasi dan penilaian keamanan
- 🐳 **Dukungan Docker**: Tersedia sebagai kontainer Docker
- 🔧 **Dapat Diperluas**: Pemindaian berbasis pola dan wordlist kustom

## 🎯 Apa yang Dapat Dilakukan Gobuster?

- **Enumerasi Direktori/Berkas Web**: Menemukan direktori dan berkas tersembunyi di server web
- **Penemuan Subdomain DNS**: Menemukan subdomain dengan dukungan wildcard
- **Deteksi Virtual Host**: Mengidentifikasi virtual host di server web target
- **Enumerasi Penyimpanan Cloud**: Menemukan bucket Amazon S3 dan Google Cloud Storage yang terbuka
- **Penemuan Berkas TFTP**: Menemukan berkas di server TFTP
- **Fuzzing Kustom**: Fuzzing yang fleksibel dengan parameter yang dapat disesuaikan

## 🚀 Mulai Cepat

```bash
# Install gobuster
go install github.com/OJ/gobuster/v3@latest

# Basic directory enumeration
gobuster dir -u https://example.com -w /path/to/wordlist.txt

# DNS subdomain enumeration
gobuster dns -do example.com -w /path/to/wordlist.txt

# Virtual host discovery
gobuster vhost -u https://example.com -w /path/to/wordlist.txt

# S3 bucket enumeration
gobuster s3 -w /path/to/bucket-names.txt
```

## 📦 Instalasi

### Instalasi Cepat (Direkomendasikan)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**Persyaratan**: Go 1.24 atau lebih tinggi

### Metode Instalasi Alternatif

#### Menggunakan Rilis Biner

Unduh biner yang sudah dikompilasi dari [halaman rilis](https://github.com/OJ/gobuster/releases).

#### Menggunakan Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### Membangun dari Sumber

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### Pemecahan Masalah Instalasi

Jika Anda mengalami masalah:

- Pastikan Go versi 1.24+ sudah terpasang: `go version`
- Periksa variabel lingkungan `$GOPATH` dan `$GOBIN` Anda
- Verifikasi `$GOPATH/bin` ada di dalam `$PATH` Anda

## 🎯 Penggunaan

Gobuster menggunakan pendekatan berbasis mode. Setiap mode dirancang untuk tugas enumerasi tertentu:

```bash
gobuster [mode] [options]
```

### Mendapatkan Bantuan

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 Mode yang Tersedia

#### 🌐 Mode Direktori (`dir`)

Mengenumerasi direktori dan berkas di server web.

**Penggunaan Dasar:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**Opsi Lanjutan:**

```bash
# With file extensions
gobuster dir -u https://example.com -w wordlist.txt -x php,html,js,txt

# With custom headers and cookies
gobuster dir -u https://example.com -w wordlist.txt -H "Authorization: Bearer token" -c "session=value"

# Show response length
gobuster dir -u https://example.com -w wordlist.txt -l

# Filter by status codes
gobuster dir -u https://example.com -w wordlist.txt -s 200,301,302
```

#### 🔍 Mode DNS (`dns`)

Menemukan subdomain melalui resolusi DNS.

**Penggunaan Dasar:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**Opsi Lanjutan:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 Mode Virtual Host (`vhost`)

Menemukan virtual host di server web.

**Penggunaan Dasar:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ Mode S3 (`s3`)

Mengenumerasi bucket Amazon S3.

**Penggunaan Dasar:**

```bash
gobuster s3 -w bucket-names.txt
```

**Dengan Output Debug:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ Mode TFTP (`tftp`)

Mengenumerasi berkas di server tftp.

**Penggunaan Dasar:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ Mode GCS (`gcs`)

Mengenumerasi Bucket Google Cloud Storage.

**Penggunaan Dasar:**

```bash
gobuster gcs -w bucket-names.txt
```

**Dengan Output Debug:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Mode Fuzz (`fuzz`)

Fuzzing kustom dengan kata kunci `FUZZ`.

**Penggunaan Dasar:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**Contoh Lanjutan:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 Dukungan

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### Suka alat ini? Dukung kami!

Jika Anda sudah mendukung kami, Anda luar biasa. Jika belum, tidak apa-apa! Ingin mendukung kami? [Jadi backer](https://opencollective.com/gobuster#backer)!

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

Semua dana yang disumbangkan ke proyek ini akan disumbangkan ke amal. Catatan lengkap sumbangan amal akan tersedia di repositori ini saat diproses.

## 💡 Kasus Penggunaan Umum

### Pengujian Keamanan Aplikasi Web

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### Rekonesansi DNS

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### Penilaian Penyimpanan Cloud

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 Pemecahan Masalah

### Masalah Umum

#### "Permission Denied" atau "Access Denied"

- Coba kurangi jumlah thread dengan flag `-t`
- Tambahkan jeda antar permintaan dengan `--delay`
- Gunakan user agent berbeda dengan flag `-a`

#### "Connection Timeout"

- Tingkatkan timeout dengan flag `--timeout`
- Kurangi jumlah thread untuk target yang lambat
- Periksa koneksi internet Anda

#### "No Results Found"

- Pastikan URL target dapat diakses
- Coba wordlist yang berbeda
- Periksa penyaringan kode status dengan flag `-s`

### Masalah Performa

#### Pemindaian Lambat

- Tingkatkan jumlah thread dengan flag `-t` (tetapi hati-hati agar tidak membebani target)
- Gunakan wordlist yang lebih kecil dan lebih tepat sasaran

## 🎯 Praktik Terbaik

### Panduan Pengujian Keamanan

1. **Selalu dapatkan otorisasi yang sah** sebelum menguji target apa pun
2. **Mulai dengan jumlah thread rendah** agar tidak membebani server
3. **Gunakan wordlist yang sesuai** dengan teknologi target
4. **Hormati batas laju** (rate limit) dan terapkan jeda bila diperlukan
5. **Pantau lalu lintas jaringan Anda** agar tidak terdeteksi

### Pemilihan Wordlist

- **Untuk aplikasi web**: Gunakan wordlist spesifik teknologi (PHP, ASP.NET, dll.)
- **Untuk API**: Fokus pada endpoint API umum dan pola versi (versioning)
- **Untuk DNS**: Gunakan wordlist spesifik subdomain dengan pola umum
- **Untuk penyimpanan cloud**: Gunakan pola spesifik perusahaan/merek

### Pengelolaan Output

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 Sumber Daya Tambahan

### Wordlist yang Direkomendasikan

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**Selamat berkarya! 🚀**

_Ingat: Selalu uji secara bertanggung jawab dan dengan otorisasi yang sah._

# Changes

<details>

<summary>3.8.2</summary>

## 3.8.2

- Perbaikan mode expanded agar kembali menampilkan URL lengkap

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Perbaikan mode expanded yang menampilkan entri dua kali

</details>

<details>

<summary>3.8</summary>

## 3.8

- Penambahan flag exclude-hostname-length untuk menyesuaikan exclude-length secara dinamis oleh @0xyy66
- Perbaikan parameter query fuzzing
- Penambahan flag `--force` pada mode `dir` untuk melanjutkan eksekusi jika terjadi galat precheck

</details>

<details>

<summary>3.7</summary>

## 3.7

- menggunakan pustaka cli baru
- jauh lebih banyak opsi pendek (short options) berkat pustaka cli baru
- pesan galat yang lebih ramah pengguna
- membersihkan mode DNS
- mengganti nama `show-cname` menjadi `check-cname` di mode dns
- menghapus flag `verbose` dan menggantinya dengan `debug`
- perintah version kini juga menampilkan beberapa variabel build sebagai info tambahan
- beralih ke pustaka pkcs12 lain agar mendukung p12 yang dibuat dengan openssl3 yang memakai HMAC SHA256
- komentar dalam wordlist (string yang diawali dengan #) tidak lagi diabaikan
- peringatan di mode vhost jika switch --append-domain mungkin terlupa
- memungkinkan pengecualian status code dan length di mode vhost
- menambahkan automaxprocs untuk penggunaan di docker dengan batas cpu
- mencatat permintaan http saat debug diaktifkan
- memungkinkan fuzzing pada header Host di mode fuzz
- otomatis menonaktifkan output progres saat output dialihkan (redirect)
- perbaikan karakter spesial berlebih saat dijalankan dengan `--no-progress`
- peringatan saat menggunakan mode vhost dengan proxy dan url berbasis http karena mungkin tidak berjalan sesuai harapan
- penambahan parameter `interface` dan `local-ip` untuk menentukan interface keluar bagi permintaan http
- penambahan dukungan untuk tls renegotiation
- perbaikan progres dengan pola oleh @acammack
- perbaikan penemuan backup oleh @acammack
- dukungan protokol tcp pada server dns
- penambahan dukungan untuk parameter query URL

</details>

<details>
<summary>3.6</summary>

## 3.6

- Parameter offset wordlist untuk melewati x baris dari wordlist
- mencegah garis miring ganda saat menyusun url di mode dir
- memungkinkan beberapa nilai dan rentang pada `--exclude-length`
- parameter `no-fqdn` pada dns bruteforce untuk menonaktifkan penggunaan search domain sistem. Ini seharusnya mempercepat proses jika Anda telah mengonfigurasi beberapa search domain. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Dukungan Rentang pada status code dan blacklist status code. Contoh: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Mengaktifkan dukungan TLS1.0 dan TLS1.1
- Penambahan mode TFTP untuk mencari berkas di server tftp

</details>

<details>
<summary>3.3</summary>

## 3.3

- Dukungan sertifikat klien TLS / mtls
- dukungan memuat ekstensi dari berkas
- dukungan fuzzing POST body, HTTP headers dan basic auth
- opsi baru untuk tidak menisalkan (canonicalize) nama header

</details>

<details>
<summary>3.2</summary>

## 3.2

- Menggunakan go 1.19
- penggunaan contexts dengan cara yang benar
- menghapus flag wildcard (kecuali di mode DNS)
- output berwarna
- mencoba ulang saat timeout
- enumerasi bucket google cloud
- perbaikan galat referensi nil

</details>

<details>
<summary>3.1</summary>

## 3.1

- enumerasi bucket AWS S3 publik
- mode fuzzing
- penentuan HTTP method
- penambahan dukungan pola. Kini Anda dapat menentukan berkas yang berisi pola-pola yang diterapkan pada setiap kata, satu per baris. Setiap kemunculan istilah `{GOBUSTER}` di dalamnya akan diganti dengan item wordlist saat ini. Gunakan dengan hati-hati karena ini dapat meningkatkan jumlah permintaan yang dikirim secara signifikan.
- Flag singkat `p` yang sebelumnya untuk proxy kini digunakan oleh flag pattern

</details>

<details>
<summary>3.0</summary>

## 3.0

- Opsi CLI baru sehingga mode terpisah dengan ketat (`-m` kini hilang!)
- Optimasi Performa dan penanganan koneksi yang lebih baik
- Kemampuan mengenumerasi nama vhost
- Opsi untuk menyediakan HTTP headers kustom

</details>
