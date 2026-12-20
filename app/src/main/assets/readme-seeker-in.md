<p align="center"><img src="https://i.imgur.com/DIpuNTI.jpg"></p>

<p align="center">
    <a href="https://twitter.com/thewhiteh4t">
      <img src="https://img.shields.io/badge/-TWITTER-black?logo=twitter&style=for-the-badge">
    </a>
    &nbsp;
    <a href="https://twc1rcle.com/">
      <img src="https://img.shields.io/badge/-THE WHITE CIRCLE-black?logo=&style=for-the-badge">
    </a>
    &nbsp;
    <a href="https://thewhiteh4t.github.io/">
      <img src="https://img.shields.io/badge/-BLOG-black?logo=dialogflow&style=for-the-badge">
    </a>
</p>

<p align="center">
  <br>
  <b>Tersedia dalam</b>
  <br>
  <img src="https://i.imgur.com/1wJVDV5.png">
</p>

<p>
  <a style="margin-right: 10px;" href="https://github.com/thewhiteh4t/seeker#installation">
    <img src="https://dabuttonfactory.com/button.png?t=INSTALL&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
  <a style="margin-right: 10px;" href="https://github.com/thewhiteh4t/seeker#usage">
    <img src="https://dabuttonfactory.com/button.png?t=USAGE&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
  <a href="https://github.com/thewhiteh4t/seeker#demo">
    <img src="https://dabuttonfactory.com/button.png?t=DEMO&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
</p>

Konsep di balik Seeker sederhana, sama seperti kita meng-host halaman phishing untuk mendapatkan kredensial, mengapa tidak meng-host halaman palsu yang meminta lokasi Anda seperti banyak situs web populer berbasis lokasi. Baca lebih lanjut di <a href="https://thewhiteh4t.github.io"> Blog thewhiteh4t </a>.Seeker meng-host situs web palsu yang meminta Izin Lokasi dan jika target mengizinkannya, kita bisa mendapatkan :

* Bujur (Longitude)
* Lintang (Latitude)
* Akurasi
* Ketinggian (Altitude) - Tidak selalu tersedia
* Arah - Hanya tersedia jika pengguna sedang bergerak
* Kecepatan - Hanya tersedia jika pengguna sedang bergerak

Bersama dengan Informasi Lokasi kita juga mendapatkan **Informasi Perangkat** tanpa izin apa pun :

* ID Unik menggunakan Canvas Fingerprinting
* Model Perangkat - Tidak selalu tersedia
* Sistem Operasi
* Platform
* Jumlah Core CPU - Hasil Perkiraan
* Jumlah RAM - Hasil Perkiraan
* Resolusi Layar
* Informasi GPU
* Nama dan Versi Browser
* Alamat IP Publik
* Alamat IP Lokal
* Port Lokal

**Rekonesi Alamat IP Otomatis** dilakukan setelah informasi di atas diterima.

**Tool ini adalah Proof of Concept dan hanya untuk Tujuan Edukasi, Seeker menunjukkan data apa yang dapat dikumpulkan oleh situs web berbahaya tentang Anda dan perangkat Anda serta mengapa Anda tidak boleh mengklik tautan acak dan mengizinkan izin kritis seperti Lokasi dll.**

## Apa yang Membedakannya dari IP GeoLocation

* Tools dan layanan lain menawarkan IP Geolocation yang TIDAK akurat sama sekali dan tidak memberikan lokasi target, melainkan lokasi perkiraan dari ISP-nya.

* Seeker menggunakan API HTML dan mendapatkan Izin Lokasi lalu mengambil Bujur dan Lintang menggunakan Perangkat Keras GPS yang ada di dalam perangkat, jadi Seeker bekerja paling baik dengan Smartphone, jika Perangkat Keras GPS tidak tersedia, misalnya di Laptop, Seeker akan fallback ke IP Geolocation atau akan mencari Koordinat yang di-Cache.

* Secara umum, jika pengguna menerima izin lokasi, Akurasi dari informasi yang diterima adalah **akurat hingga sekitar 30 meter**

* Akurasi bergantung pada beberapa faktor yang mungkin atau mungkin tidak Anda kendalikan, seperti :
  * Perangkat - Tidak akan bekerja di laptop atau ponsel yang GPS-nya rusak
  * Browser - Beberapa browser memblokir javascript
  * Kalibrasi GPS - Jika GPS tidak terkalibrasi, Anda mungkin mendapatkan hasil yang tidak akurat dan ini sangat umum terjadi

## Template

Template yang Tersedia : 

* NearYou
* Google Drive (Disarankan oleh @Akaal_no_one)
* WhatsApp (Disarankan oleh @Dazmed707)
* Telegram
* Zoom (Dibuat oleh @a7maadf)
* Google reCAPTCHA (Dibuat oleh @MrEgyptian)

Buat template Anda sendiri ! 
Langkah-langkah untuk membuat template Anda dijelaskan di [how-to](./createTemplate.md) ini

Setelah template Anda siap, **jangan lupa untuk mengusulkannya ke komunitas melalui PR (pull request)**

## Diuji Pada :

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## Instalasi

### Kali Linux / Arch Linux / Ubuntu / Fedora / Parrot OS / Termux

```bash
git clone https://github.com/thewhiteh4t/seeker.git
cd seeker/
chmod +x install.sh
./install.sh
```

### BlackArch Linux

```bash
sudo pacman -S seeker
```

### Docker

```bash
docker pull thewhiteh4t/seeker
```

### OSX
```bash
git clone https://github.com/thewhiteh4t/seeker.git
cd seeker/
python3 seeker.py
````

Untuk menjalankan dalam mode tunnel, instal ngrok dengan menjalankan perintah ini di terminal:
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## Penggunaan

```bash
python3 seeker.py -h

usage: seeker.py [-h] [-k KML] [-p PORT] [-u] [-v] [-t TEMPLATE] [-d] [--telegram token:chatId] [--webhook WEBHOOK]

options:
  -h, --help                            show this help message and exit
  -k KML, --kml KML                     KML filename
  -p PORT, --port PORT                  Web server port [ Default : 8080 ]
  -u, --update                          Check for updates
  -v, --version                         Prints version
  -t TEMPLATE, --template TEMPLATE      Auto choose the template with the given index
  -d, --debugHTTP                       Disable auto http --> https redirection for testing purposes 
                                        (only works for the templates having index_temp.html file)
  --telegram                            Send info to a telegram bot, provide telegram token and chat to use
                                        format = token:chatId separated by a colon
  --webhook                             Send events to a webhook endpoint to be processed
                                        Note : endpoint must be unauthenticated and accept POST request

#########################
# Environment Variables #
#########################

Some of the options above can also be enabled via environment variables, to ease deployment.
Other parameters can be provided via environment variables to avoid interactive mode.

Variables:
  DEBUG_HTTP            Same as -d, --debugHTTP
  PORT                  Same as -p, --port
  TEMPLATE              Same as -t, --template
  TITLE                 Provide the group title or the page title
  REDIRECT              Provide the URL to redirect the user to, after the job is done
  IMAGE                 Provide the image to use, can either be remote (http or https) or local
                        Note : Remote image will be downloaded locally during the startup
  DESC                  Provide the description of the item (group or webpage depending on the template)
  SITENAME              Provide the name of the website
  DISPLAY_URL           Provide the URL to display on the page
  MEM_NUM               Provide the number of group membres (Telegram so far)
  ONLINE_NUM            Provide the number of the group online members (Telegram so far)
  TELEGRAM              Provide telegram token and chat to use to send info to a telegram bot
                        format = token:chatId separated by a colon
  WEBHOOK               Provide the webhook url to forward the events to 
                        Note : endpoint should be unauthenticated and accept POST method
                        

##################
# Usage Examples #
##################

# Step 1 : In first terminal
$ python3 seeker.py

# Step 2 : In second terminal start a tunnel service such as ngrok
$ ./ngrok http 8080

###########
# Options #
###########

# Ouput KML File for Google Earth
$ python3 seeker.py -k <filename>

# Use Custom Port
$ python3 seeker.py -p 1337
$ ./ngrok http 1337

# Pre-select a specific template
$ python3 seeker.py -t 1

################
# Docker Usage #
################

# Step 1
$ docker network create ngroknet

# Step 2
$ docker run --rm -it --net ngroknet --name seeker thewhiteh4t/seeker

# Step 3
$ docker run --rm -it --net ngroknet --name ngrok wernight/ngrok ngrok http seeker:8080
```

## Tunnel Lokal
Gunakan
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
sebagai alternatif pengganti ngrok

## Demo

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
