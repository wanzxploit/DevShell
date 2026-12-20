# hound 🐶
Hound adalah alat yang sederhana dan ringan untuk pengumpulan informasi dan menangkap koordinat GPS secara tepat
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# Apa itu Hound?
<p>Hound adalah alat yang dapat menangkap koordinat GPS yang tepat dari perangkat target dari jarak jauh menggunakan server PHP, dan juga dapat mengambil informasi dasar tentang sistem dan ISP. Alat ini dapat sangat membantu dalam pengumpulan informasi. Anda bisa mendapatkan informasi berikut dari perangkat target</p>
<ul>
  <li>Longitude</li>
  <li>Latitude</li>
  <li>Model Perangkat</li>
  <li>Sistem Operasi</li>
  <li>Jumlah Core CPU</li>
  <li>Resolusi Layar</li>
  <li>User agent</li>
  <li>Alamat IP Publik</li>
  <li>Nama Peramban</li>
  <li>Informasi ISP</li>
</ul>

## Fitur
  <p>Alat ini menawarkan berbagai macam fitur dan fungsionalitas, termasuk:</p>
    <ul>
  <li>Menangkap Lokasi GPS secara Tepat</li>
  <li>Pengumpulan Data Otomatis</li>
   <li>Antarmuka yang Mudah Digunakan</li>
</ul>

## Alat Ini Diuji Pada :
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## Instalasi dan persyaratan
<p>Alat ini memerlukan PHP untuk webserver, wget & unzip untuk mengunduh dan mengekstrak cloudflare. Pertama jalankan perintah berikut di terminal Anda</p>

```
apt-get -y install php unzip git wget
```

## Instalasi (Kali Linux/Termux):

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## Catatan perubahan:
Versi: 0.2: Menghapus Ngrok dan memperbarui tunnel cloudflared

### Demo Video
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### Untuk video lainnya, berlangganan <a href="http://youtube.com/techchipnet">TechChip YouTube Channel</a>
<p>Hound dibuat untuk membantu dalam penetration testing dan tidak bertanggung jawab atas penyalahgunaan atau tujuan ilegal apa pun.</p>
credit - Templat Chatbot : Masud Rana
