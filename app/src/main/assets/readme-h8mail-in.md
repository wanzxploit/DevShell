<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** adalah alat OSINT dan berburu kebocoran data (breach hunting) untuk email yang menggunakan [berbagai layanan kebocoran dan rekonesansi](#apis), atau kebocoran lokal seperti "Collection1" milik Troy Hunt dan torrent "Breach Compilation" yang terkenal itu.  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: Daftar Isi

- [Daftar Isi](#book-Table-of-Content)
- [Fitur](#tangerine-Features)
    - [APIs](#APIs)
- [Penggunaan](#tangerine-Usage)
- [Contoh penggunaan](#tangerine-Usage-examples)
- [Ucapan terima kasih & kredit](#tangerine-Thanks--Credits)
- [Proyek open source terkait](#tangerine-Related-open-source-projects)


----


##  :tangerine: Fitur

* :mag_right: Pencocokan pola email (reg exp), berguna untuk membaca output dari alat lain
* :earth_africa: Meneruskan URL untuk langsung menemukan dan menargetkan email di halaman
* :dizzy: Pola longgar (loose) untuk pencarian lokal ("john.smith", "evilcorp")
* :package: Instalasi tanpa ribet. Tersedia melalui `pip`, hanya membutuhkan `requests`
* :white_check_mark: Pembacaan berkas massal untuk penargetan
* :memo: Output ke berkas CSV atau JSON
* :muscle: Kompatibel dengan skrip torrent "Breach Compilation"
* :house: Mencari berkas teks polos dan terkompresi .gz secara lokal menggunakan multiprocessing
  * :cyclone: Kompatibel dengan "Collection#1"
* :fire: Mendapatkan email terkait
* :dragon_face: Mengejar email terkait dengan menambahkannya ke pencarian yang sedang berjalan
* :crown: Mendukung layanan lookup premium untuk pengguna tingkat lanjut
* :factory: API premium kueri kustom. Mendukung username, hash, ip, domain dan password, dan lainnya
* :books: Mengelompokkan kembali hasil kebocoran untuk semua target dan metode
* :eyes: Menyertakan opsi untuk menyembunyikan password untuk keperluan demonstrasi
* :rainbow: Warna-warna yang memikat

---

### :package: `pip3 install h8mail`

-----


####  APIs
| Layanan | Fungsi | Status |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | Jumlah kebocoran email | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | URL berkas teks yang menyebut target | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Publik | Jumlah email terkait | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Layanan (tier gratis) | Email terkait dalam teks polos, Chasing | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Layanan | Password, hash dan salt dalam teks polos, username, IP - Cepat :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Publik | Jumlah hasil kebocoran yang dapat dicari | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Layanan | Password, hash dan salt dalam teks polos, username, IP, domain | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Layanan (gratis) | Terakhir terlihat dalam kebocoran, profil media sosial | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Layanan (gratis) | Password, hash dan salt dalam teks polos, username, IP, domain | :construction: |
| [Dehashed.com](https://dehashed.com/) - Layanan | Password, hash dan salt dalam teks polos, username, IP, domain | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Layanan (uji coba gratis) | Password, hash dan salt dalam teks polos, username, IP, domain, Dompet Bitcoin, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Layanan (gratis) | Password, hash dan salt dalam teks polos, username, domain | :construction: :key: |

*:key: - Membutuhkan kunci API*  




-----

##  :tangerine: Penggunaan

```bash
usage: h8mail [-h] [-t USER_TARGETS [USER_TARGETS ...]]
              [-u USER_URLS [USER_URLS ...]] [-q USER_QUERY] [--loose]
              [-c CONFIG_FILE [CONFIG_FILE ...]] [-o OUTPUT_FILE]
              [-j OUTPUT_JSON] [-bc BC_PATH] [-sk]
              [-k CLI_APIKEYS [CLI_APIKEYS ...]]
              [-lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]]
              [-gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]] [-sf]
              [-ch [CHASE_LIMIT]] [--power-chase] [--hide] [--debug]
              [--gen-config]

Email information and password lookup tool

optional arguments:
  -h, --help            show this help message and exit
  -t USER_TARGETS [USER_TARGETS ...], --targets USER_TARGETS [USER_TARGETS ...]
                        Either string inputs or files. Supports email pattern
                        matching from input or file, filepath globing and
                        multiple arguments
  -u USER_URLS [USER_URLS ...], --url USER_URLS [USER_URLS ...]
                        Either string inputs or files. Supports URL pattern
                        matching from input or file, filepath globing and
                        multiple arguments. Parse URLs page for emails.
                        Requires http:// or https:// in URL.
  -q USER_QUERY, --custom-query USER_QUERY
                        Perform a custom query. Supports username, password,
                        ip, hash, domain. Performs an implicit "loose" search
                        when searching locally
  --loose               Allow loose search by disabling email pattern
                        recognition. Use spaces as pattern seperators
  -c CONFIG_FILE [CONFIG_FILE ...], --config CONFIG_FILE [CONFIG_FILE ...]
                        Configuration file for API keys. Accepts keys from
                        Snusbase, WeLeakInfo, Leak-Lookup, HaveIBeenPwned,
                        Emailrep, Dehashed and hunterio
  -o OUTPUT_FILE, --output OUTPUT_FILE
                        File to write CSV output
  -j OUTPUT_JSON, --json OUTPUT_JSON
                        File to write JSON output
  -bc BC_PATH, --breachcomp BC_PATH
                        Path to the breachcompilation torrent folder. Uses the
                        query.sh script included in the torrent
  -sk, --skip-defaults  Skips Scylla and HunterIO check. Ideal for local scans
  -k CLI_APIKEYS [CLI_APIKEYS ...], --apikey CLI_APIKEYS [CLI_APIKEYS ...]
                        Pass config options. Supported format: "K=V,K=V"
  -lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...], --local-breach LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]
                        Local cleartext breaches to scan for targets. Uses
                        multiprocesses, one separate process per file, on
                        separate worker pool by arguments. Supports file or
                        folder as input, and filepath globing
  -gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...], --gzip LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]
                        Local tar.gz (gzip) compressed breaches to scans for
                        targets. Uses multiprocesses, one separate process per
                        file. Supports file or folder as input, and filepath
                        globing. Looks for 'gz' in filename
  -sf, --single-file    If breach contains big cleartext or tar.gz files, set
                        this flag to view the progress bar. Disables
                        concurrent file searching for stability
  -ch [CHASE_LIMIT], --chase [CHASE_LIMIT]
                        Add related emails from hunter.io to ongoing target
                        list. Define number of emails per target to chase.
                        Requires hunter.io private API key if used without
                        power-chase
  --power-chase         Add related emails from ALL API services to ongoing
                        target list. Use with --chase
  --hide                Only shows the first 4 characters of found passwords
                        to output. Ideal for demonstrations
  --debug               Print request debug information
  --gen-config, -g      Generates a configuration file template in the current
                        working directory & exits. Will overwrite existing
                        h8mail_config.ini file

```

-----

## :tangerine: Contoh penggunaan

###### Kueri untuk satu target

```bash
$ h8mail -t target@example.com
```

###### Kueri untuk daftar target, tentukan berkas konfigurasi untuk kunci API, output ke `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Kueri daftar target terhadap salinan lokal Breach Compilation, berikan kunci API untuk [Snusbase](https://snusbase.com/) dari baris perintah
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Kueri tanpa melakukan panggilan API terhadap salinan lokal Breach Compilation
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### Mencari setiap berkas .gz untuk target yang ditemukan di targets.txt secara lokal, lewati pemeriksaan bawaan

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### Memeriksa dump teks polos untuk target. Menambahkan 10 email terkait berikutnya ke daftar target yang akan diperiksa. Membaca kunci dari CLI

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### Kueri username. Membaca kunci dari CLI

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### Kueri IP. Mengejar semua target terkait. Membaca kunci dari CLI


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### Mengambil konten URL (CLI + berkas). Menargetkan semua email yang ditemukan


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: Ucapan terima kasih & kredit

* [Snusbase](https://snusbase.com/) karena sangat ramah terhadap developer
* [kodykinzie](https://twitter.com/kodykinzie) karena membuat [artikel pengantar dan panduan](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) serta [video](https://www.youtube.com/watch?v=z8G_vBBHtfA) yang bagus tentang pemasangan dan penggunaan h8mail
* [Leak-Lookup](https://leak-lookup.com/) karena sangat ramah terhadap developer
* [Dehashed](https://dehashed.com/) karena sangat ramah terhadap developer  
* Integrasi Pypi h8mail sangat berdasarkan pada karya [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage) milik audreyr
* Logo dibuat menggunakan Hatchful by Shopify
* [Jake Creps](https://twitter.com/jakecreps) untuk [pengantar h8mail v2](https://jakecreps.com/2019/06/21/h8mail/) miliknya  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) karena membuat scylla.so tersedia. Jangan lupa [mendukung](https://www.buymeacoffee.com/Eiw47ImnT) dia bila memungkinkan
* [IntelX](https://intelx.io) karena sangat ramah terhadap developer
* [Breachdirectory.tk](https://breachdirectory.tk) karena sangat ramah terhadap developer

:purple_heart: **h8mail dapat ditemukan di:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: Proyek open source terkait
* [WhatBreach](https://github.com/Ekultek/WhatBreach) oleh Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster) oleh s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery) oleh g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker) oleh woj-ciech
* [buster](https://github.com/sham00n/buster) oleh sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger) oleh ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb) oleh davidtavarez


-----

## :tangerine: Catatan

* Penyedia layanan yang ingin diintegrasikan dapat mengirim email ke `k at khast3x dot club` (ramah PGP)
* h8mail dirawat pada waktu luang saya. Umpan balik dan kisah perang disambut baik.
* Lisensinya adalah BSD 3 clause
* Kode saya [ditandatangani](https://help.github.com/en/articles/signing-commits) dengan kunci PGP [Keybase](https://keybase.io/ktx) saya. Anda bisa mendapatkannya melalui:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*Jika Anda ingin tetap mengikuti perkembangan proyek ini:*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
