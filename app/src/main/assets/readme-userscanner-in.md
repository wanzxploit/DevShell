# User Scanner

<p align="center">
  <img src="https://github.com/user-attachments/assets/49ec8d24-665b-4115-8525-01a8d0ca2ef4" alt="User Scanner Logo" width="600" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1.5.2.5-blueviolet?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/pepy/dt/user-scanner?style=for-the-badge" />
  <a href="https://discord.gg/tVNrKVXb49" target="_blank">
     <img src="https://img.shields.io/badge/Discord-Join%20Chat-7289da?style=for-the-badge&logo=discord&logoColor=white" alt="Discord" />
  </a>
  <a href="https://user-scanner.app?utm_source=github&utm_medium=readme&utm_campaign=repo-badge" target="_blank">
     <img src="https://img.shields.io/badge/Web%20App-user--scanner.app-000000?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Web App" />
  </a>
</p>


<p align="center">
  <a href="https://trendshift.io/repositories/16556" target="_blank">
    <img src="https://trendshift.io/api/badge/repositories/16556" alt="kaifcodec%2Fuser-scanner | Trendshift" width="250" height="55"/>
  </a>
</p>

---

Sebuah **suite OSINT 2 dalam 1** yang dirancang untuk **Intelijen Email dan Username** secara mendalam.

Dengan **2720+ total vektor pemindaian**—termasuk **210+ situs terintegrasi email** dan **2510+ platform username**—Anda dapat memetakan jejak digital, menganalisis perilaku target, mengungkap minat, mendapatkan metadata lengkap dari username, dan memverifikasi registrasi akun dalam hitungan detik.

---

## 💖 Disponsori oleh

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>Melampaui enumerasi akun.</strong> WebVetted mengubah sebuah email atau username menjadi investigasi identitas lengkap dengan pengayaan OSINT mendalam, intel kebocoran data, analisis AI, dan grafik identitas interaktif.</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>Mulai Investigasi →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>Platform OSINT komprehensif untuk investigator dan analis profesional.</strong> Pencarian terbalik email, nomor telepon, dan username di lebih dari 250 modul. Otomatiskan pengumpulan intelijen Anda dengan tools kami yang powerful.</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>Mulai Sekarang →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>Dapatkan proxy yang andal untuk web scraping dan otomatisasi. Gunakan kode promo <em>KAIF15</em> untuk diskon 15%!</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>Mulai dengan Diskon 15% →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>Mencari OSINT Nomor Telepon?</strong> Lihat proyek kami yang lain <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a> untuk mengungkap akun, email tersamar, dan foto profil tanpa peringatan SMS sama sekali. 
  <a href="https://github.com/kaifcodec/phonsint"><strong>Jelajahi phonsint →</strong></a>
</p>

## ✨ Fitur Utama

- 🔎 **OSINT Email & Username Mendalam:** Telusuri registrasi email dan lakukan profiling username tingkat lanjut di 2710+ platform.
- 👤 **Pengambilan Metadata Kaya:** Mengambil avatar, deskripsi bio, jumlah pengikut, nomor UID, status penjual, dan atribut akun.
- 🔀 **Mesin Cross-Scan & Pivot:** Menggali handle, tautan profil, dan alamat email yang terekspos dari pemindaian awal, dengan pivot otomatis ke vektor target sekunder.
- 🤖 **Server Model Context Protocol (MCP):** Integrasi native dengan agen AI untuk Claude Desktop, Cursor, Antigravity, dan LLM agar dapat menjalankan pemindaian OSINT otonom dan pivot rekursif.
- 🛡️ **Intel Kebocoran Hudson Rock Infostealer:** Kueri log kebocoran malware infostealer menggunakan flag `--hudson` untuk korelasi target berprioritas tinggi.
- ⚡ **Mesin Paralel Throughput Tinggi:** Didukung oleh `httpx` dan `curl_cffi` untuk konkurensi maksimal dengan impersonasi fingerprint TLS otomatis.
- 🔀 **Generator Permutasi & Alias:** Pembuatan variasi username berbasis wildcard untuk menangkap typosquatting atau alias alternatif.
- 📂 **Laporan Multi-Format:** Ekspor otomatis ke **PDF** (dengan foto profil), **JSON**, dan **CSV** untuk integrasi pipeline.
- 🌐 **Proxy Pivoting Tingkat Lanjut:** Rotasi proxy bawaan dengan deteksi protokol otomatis (`http`, `socks5`) dan pemeriksaan keterjangkauan pra-pindai (`--validate-proxies`).
- 🎨 **UI Terminal Responsif:** Pelacakan progres dinamis, grid kategori yang adaptif mandiri (`-lu`/`-le`), dan pelaporan status yang jelas.

---

## 🚀 Instalasi

### 🐍 Via PyPI (Direkomendasikan)

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 Setup Virtual Environment

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ Via Nix (Linux & macOS)

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 Panduan Penggunaan

### 1. Pemindaian Username & Email Dasar

Pindai satu username atau alamat email di semua modul platform yang tersedia:

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. Intelijen Cross-Scan & Pivot

Pemindaian email membuktikan bahwa sebuah akun ada, tetapi jarang mengungkap handle-nya. `--cross-scan` menggali handle yang terekspos, tautan profil, dan alamat email sekunder dari profil target, lalu beralih (pivot) ke rekon multi-tahap di semua platform yang cocok:

| Arah Pivot | Yang Digali |
| :--- | :--- |
| `-e` → **username** | Handle atau tautan sosial yang terekspos pada profil terdaftar milik sebuah email |
| `-u` → **username** | Alias sekunder yang diiklankan di seluruh profil sosial target |
| `-u` → **email** | Alamat email publik yang dipublikasikan di halaman profil target |
| `-e` → **email** | Alamat sekunder yang terekspos oleh profil email awal |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *Untuk confidence scoring, aturan klasifikasi tautan, dan model biaya, lihat **[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)**.*

### 3. Intelijen Kebocoran Malware Hudson Rock

Periksa apakah username atau alamat email target telah terekspos dalam **log infeksi malware infostealer**:

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *Untuk melihat tangkapan layar terminal dan pratinjau visual, lihat **[docs/EXAMPLES.md](docs/EXAMPLES.md)**.*

### 4. Pemindaian Kategori & Modul Tertarget

Pindai kategori tertentu atau modul individual, atau daftarkan modul yang tersedia dalam grid responsif:

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. Pemindaian Massal dari File

Pindai beberapa target dari file input (satu target per baris):

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. Ekspor Laporan, Opsi & Proxy

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. Integrasi Agen AI & LLM (Server MCP)

Hubungkan `user-scanner` langsung ke asisten coding AI dan platform LLM melalui **Model Context Protocol (MCP)**. Ini memungkinkan agen AI (Claude Desktop, Cursor, Antigravity, Open-WebUI) menyelidiki handle dan email secara otonom, beralih pivot ke profil yang terekspos, dan menganalisis jejak digital.

#### Menjalankan Server

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### Konfigurasi Klien MCP

Tambahkan `user-scanner` ke konfigurasi klien Anda (mis. `claude_desktop_config.json` atau `mcp_config.json`):

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### Tools AI yang Terekspos

| Tool | Deskripsi | Kemampuan |
| :--- | :--- | :--- |
| `scan_username` | OSINT username mendalam & pengayaan profil di berbagai platform | Pemindaian tertarget (`category`, `module`), `cross_scan` rekursif, injeksi proxy, toggle loudness |
| `scan_email` | Verifikasi email mendalam & penemuan akun di berbagai platform | Pembatasan target, pivot tautan otomatis (`cross_scan`), proxy kustom, toggle loudness |
| `list_available_modules` | Katalog dinamis & penemuan modul | Memungkinkan agen AI mengkueri semua platform dan kategori yang didukung secara dinamis |

Nama `category` atau `module` yang tidak dikenal akan ditolak dengan pesan error yang menyarankan nama valid terdekat, sehingga kesalahan ketik tidak pernah menghasilkan pemindaian tanpa temuan. Gunakan `list_available_modules` untuk melihat katalog lengkapnya.

---

## 📚 Pusat Dokumentasi

Jelajahi panduan dokumentasi terperinci di direktori [`docs/`](docs/):

- 📋 **[Referensi Flag CLI](docs/FLAGS.md)** — Rincian lengkap setiap flag dan opsi CLI.
- 🔀 **[Panduan Cross-Scan & Pivoting](docs/CROSS_SCAN.md)** — Panduan mendalam tentang rekon multi-tahap dengan cross-scan.
- 🔀 **[Panduan Sintaks Pola](docs/PATTERNS.md)** — Pola wildcard dan permutasi untuk pembuatan username.
- 🐍 **[Panduan Mode Library](docs/USAGE.md)** — Memanggil engine Python secara programatik dari skrip Anda sendiri.
- 🌐 **[Panduan Proxy & Jaringan](docs/PROXIES.md)** — Format rotasi proxy, pemeriksaan kesehatan, dan pemecahan masalah VPN regional.
- 🖼️ **[Galeri Media & Output](docs/EXAMPLES.md)** — Demonstrasi video, rekaman terminal, dan pratinjau tangkapan layar.

---

## 🐍 Mode Library Python

Integrasikan engine User Scanner langsung ke dalam skrip Python Anda:

```python
import asyncio
from user_scanner.core import engine
from user_scanner.email_scan.shopping import etsy

async def main():
    # Engine validates target against module and returns Result object
    result = await engine.check(etsy, "test@gmail.com")
    print(result.to_json())

asyncio.run(main())
```

> 💡 *Untuk dokumentasi API Python lengkap dan contoh pemeriksaan kategori secara batch, lihat **[docs/USAGE.md](docs/USAGE.md)**.*

---

## 💖 Dukung Proyek Ini

Platform web terus memperbarui alur autentikasinya. Memelihara lebih dari 2710+ modul pemindaian membutuhkan komitmen tanpa henti agar suite ini tetap andal dan gratis bagi komunitas keamanan siber.

Jika `user-scanner` telah menghemat waktu Anda dari pivot manual berjam-jam atau membantu investigasi Anda, pertimbangkan untuk mendukung proyek ini:

👉 **[Sponsor di GitHub](https://github.com/sponsors/kaifcodec)**

### Sponsor Proyek

Terima kasih besar kepada sponsor luar biasa kami yang mendukung pengembangan berkelanjutan `user-scanner`!

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/soxoj">
        <img src="https://github.com/soxoj.png?size=100" width="50px;" alt="soxoj"/>
        <br />
        <sub><b>@soxoj</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/hienyimba">
        <img src="https://github.com/hienyimba.png?size=100" width="50px;" alt="hienyimba"/>
        <br />
        <sub><b>@hienyimba</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/InDieTasten">
        <img src="https://github.com/InDieTasten.png?size=100" width="50px;" alt="InDieTasten"/>
        <br />
        <sub><b>@InDieTasten</b></sub>
      </a>
    </td>
  </tr>
</table>

---

## 📜 Berkontribusi

Kami menyambut kontribusi dari komunitas! Silakan baca **[Panduan Kontribusi](CONTRIBUTING.md)** kami sebelum membuka PR atau mengirimkan modul pemindaian baru.

---

## ⚠️ Penafian

Tool ini disediakan secara ketat untuk **tujuan edukasi**, **riset keamanan resmi (authorized)**, dan **investigasi OSINT defensif**. Para pengembang tidak bertanggung jawab dan tidak bertanggung jawab atas penyalahgunaan, konsekuensi yang tidak diinginkan, atau tindakan hukum yang diakibatkan oleh penggunaan software ini.
