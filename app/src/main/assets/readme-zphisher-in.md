<!-- Zphisher -->

<p align="center">
  <img src=".github/misc/logo.png">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-2.3.5-green?style=for-the-badge">
  <img src="https://img.shields.io/github/license/htr-tech/zphisher?style=for-the-badge">
  <img src="https://img.shields.io/github/stars/htr-tech/zphisher?style=for-the-badge">
  <img src="https://img.shields.io/github/issues/htr-tech/zphisher?color=red&style=for-the-badge">
  <img src="https://img.shields.io/github/forks/htr-tech/zphisher?color=teal&style=for-the-badge">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Author-htr--tech-blue?style=flat-square">
  <img src="https://img.shields.io/badge/Open%20Source-Yes-darkgreen?style=flat-square">
  <img src="https://img.shields.io/badge/Maintained%3F-Yes-lightblue?style=flat-square">
  <img src="https://img.shields.io/badge/Written%20In-Bash-darkcyan?style=flat-square">
  <img src="https://hits.seeyoufarm.com/api/count/incr/badge.svg?url=https%3A%2F%2Fgithub.com%2Fhtr-tech%2Fzphisher&title=Visitors&edge_flat=false"/></a>
</p>

<p align="center"><b>Alat phishing otomatis yang ramah untuk pemula, dengan lebih dari 30 template.</b></p>

##

<h3><p align="center">Penafian</p></h3>

<i>Segala tindakan dan/atau aktivitas terkait <b>Zphisher</b> merupakan tanggung jawab Anda sendiri. Penyalahgunaan toolkit ini dapat mengakibatkan <b>tuntutan pidana</b> terhadap pihak-pihak yang bersangkutan. <b>Kontributor tidak akan dimintai tanggung jawab</b> apabila terjadi tuntutan pidana terhadap individu mana pun yang menyalahgunakan toolkit ini untuk melanggar hukum.

<b>Toolkit ini berisi materi yang berpotensi merusak atau berbahaya bagi media sosial</b>. Rujuklah hukum di wilayah/negara Anda sebelum mengakses, menggunakan, atau dengan cara apa pun memanfaatkan ini secara tidak semestinya.

<b>Alat ini dibuat hanya untuk tujuan edukasi</b>. Jangan mencoba melanggar hukum dengan apa pun yang terdapat di sini. <b>Jika itu niat Anda, maka pergilah dari sini</b>!

Alat ini hanya menunjukkan "bagaimana phishing bekerja". <b>Anda tidak boleh menyalahgunakan informasi ini untuk memperoleh akses tidak sah ke media sosial orang lain</b>. Namun, Anda boleh mencobanya dengan risiko Anda sendiri.</i>

##

### Fitur

- Halaman login terbaru dan sudah diperbarui.
- Ramah untuk pemula
- Beberapa pilihan tunneling
  - Localhost
  - Cloudflared
  - LocalXpose
- Dukungan Mask URL
- Dukungan Docker

##

### Instalasi

- Cukup, clone repositori ini -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- Sekarang masuk ke direktori hasil clone dan jalankan `zphisher.sh` -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- Pada peluncuran pertama, alat ini akan menginstal dependensinya, dan selesai. ***Zphisher*** telah terinstal.

##

### Instalasi (Termux)
Anda dapat menginstal zphisher di Termux dengan mudah menggunakan tur-repo
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### Sebuah Catatan :
***Termux tidak menganjurkan hacking*** .. Jadi jangan pernah membahas apa pun yang terkait dengan *zphisher* di grup diskusi termux mana pun. Untuk selengkapnya lihat : [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### Instalasi melalui berkas ".deb"

- Unduh berkas `.deb` dari [**Rilis Terbaru**](https://github.com/htr-tech/zphisher/releases/latest)
- Jika Anda menggunakan ***termux***, maka unduh `*_termux.deb`

- Instal berkas `.deb` dengan mengeksekusi
  ```
  apt install <your path to deb file>
  ```
  Atau
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### Menjalankan di Docker

- Mirror Image Docker:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- Dengan menggunakan skrip wrapper [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- Kontainer sementara

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - Ingat untuk melakukan mount pada direktori `auth`.

##

<details>
  <summary><h3>Dependensi</h3></summary>

<b>Zphisher</b> memerlukan program-program berikut agar dapat berjalan dengan baik -
- `git`
- `curl`
- `php`

> Semua dependensi akan diinstal secara otomatis saat Anda menjalankan **Zphisher** untuk pertama kalinya.
</details>

<details>
  <summary><h3>Diuji pada</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Alur Kerja ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### Temukan Saya di:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *Terima kasih kepada semua kontributor*:

<table>
  <tr align="center">
    <td><a href="https://github.com/1RaY-1"><img src="https://avatars.githubusercontent.com/u/78962948?s=100" /><br /><sub><b>1RaY-1</b></sub></a></td>
    <td><a href="https://github.com/adi1090x"><img src="https://avatars.githubusercontent.com/u/26059688?s=100" /><br /><sub><b>Aditya Shakya</b></sub></a></td>
    <td><a href="https://github.com/AliMilani"><img src="https://avatars.githubusercontent.com/u/59066012?s=100" /><br /><sub><b>Ali Milani</b></sub></a></td>
    <td><a href="https://github.com/Meht-evaS"><img src="https://avatars.githubusercontent.com/u/57435273?s=100" /><br /><sub><b>AmnesiA</b></sub></a></td>
    <td><a href="https://github.com/KasRoudra"><img src="https://avatars.githubusercontent.com/u/78908440?s=100" /><br /><sub><b>KasRoudra</b></sub></a></td>
   <td><a href="https://github.com/MoisesTapia"><img src="https://avatars.githubusercontent.com/u/28166400?s=100" /><br /><sub><b>Moises Tapia</b></sub></a></td>
  </tr>
  <tr align="center">
   <td><a href="https://github.com/E343IO"><img src="https://avatars.githubusercontent.com/u/74646789?s=100" /><br /><sub><b>Mr.Derek</b></sub></a></td>
    <td><a href="https://github.com/BDhackers009"><img src="https://avatars.githubusercontent.com/u/67186139?s=100" /><br /><sub><b>Mustakim Ahmed</b></sub></a></td>
    <td><a href="https://github.com/sepp0"><img src="https://avatars.githubusercontent.com/u/36642137?s=100" /><br /><sub><b>sepp0</b></sub></a></td>
    <td><a href="https://github.com/TripleHat"><img src="https://avatars.githubusercontent.com/u/68332137?s=100" /><br /><sub><b>TripleHat</b></sub></a></td>
    <td><a href="https://github.com/Yisus7u7"><img src="https://avatars.githubusercontent.com/u/64093255?s=100" /><br /><sub><b>Yisus7u7</b></sub></a></td>
  </tr>
<table>

<!-- // -->