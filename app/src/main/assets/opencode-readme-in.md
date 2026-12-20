<!-- DevShell: seksi khusus ditaruh di ATAS README asli opencode -->
## 📱 Di DevShell (Android / proot) — baca ini dulu

**PASANG dan UPDATE jangan dari dalam opencode.** Pakai tombol plugin DevShell:

| Yang mau kamu lakukan | Cara yang benar di DevShell |
|---|---|
| Belum terpasang | Tombol **PASANG** di halaman plugin — memasang via npm otomatis. Setelah sukses, status jadi **Terpasang** dan tombol berubah **JALANKAN** |
| Update ke versi baru | Tombol **PERBARUI** di halaman plugin (opencode TIDAK sedang jalan saat itu) |
| Hapus opencode | Tombol **UNINSTALL** di halaman plugin |
| Menjalankan | Tombol **JALANKAN** |

### Kenapa JANGAN `/update` di dalam opencode?

1. **RAM**: opencode sendiri sudah makan ±0,5 GB. Saat `/update` dia mengunduh
   biner ~200 MB **sambil masih jalan** → Android kehabisan memori dan
   **menutup app** (inilah "close berkali-kali").
2. **Jaringan**: unduhan updater lewat GitHub — jalur yang di-throttle ISP
   (npm jauh lebih cepat di sini, ±7 MB/s vs GitHub).
3. **proot**: setiap proses bantu yang diluncurkan updater bayar pajak
   fork/exec 37–97 ms — unduhan + verifikasi terasa berat.

Seksi *Installation* di bawah ini adalah README **asli opencode untuk PC**
(curl/brew/npm di Linux/macOS desktop). Di DevShell, tombol plugin yang
melakukan semua itu untukmu.

---

<p align="center">
  <a href="https://opencode.ai">
    <picture>
      <source srcset=".github/assets/logo-ornate-dark.svg" media="(prefers-color-scheme: dark)">
      <source srcset=".github/assets/logo-ornate-light.svg" media="(prefers-color-scheme: light)">
      <img src=".github/assets/logo-ornate-light.svg" alt="OpenCode logo">
    </picture>
  </a>
</p>
<p align="center">Agen coding AI open source.</p>
<p align="center">
  <a href="https://opencode.ai/discord"><img alt="Discord" src="https://img.shields.io/discord/1391832426048651334?style=flat-square&label=discord" /></a>
  <a href="https://www.npmjs.com/package/@opencode/cli"><img alt="npm" src="https://img.shields.io/npm/v/@opencode/cli?style=flat-square" /></a>
  <a href="https://github.com/anomalyco/opencode/actions/workflows/release.yml"><img alt="Build status" src="https://img.shields.io/github/actions/workflow/status/anomalyco/opencode/release.yml?style=flat-square&branch=dev" /></a>
</p>

<p align="center">
  <a href="README.md">English</a> |
  <a href="README.zh.md">简体中文</a> |
  <a href="README.zht.md">繁體中文</a> |
  <a href="README.ko.md">한국어</a> |
  <a href="README.de.md">Deutsch</a> |
  <a href="README.es.md">Español</a> |
  <a href="README.fr.md">Français</a> |
  <a href="README.it.md">Italiano</a> |
  <a href="README.da.md">Dansk</a> |
  <a href="README.ja.md">日本語</a> |
  <a href="README.pl.md">Polski</a> |
  <a href="README.ru.md">Русский</a> |
  <a href="README.bs.md">Bosanski</a> |
  <a href="README.ar.md">العربية</a> |
  <a href="README.no.md">Norsk</a> |
  <a href="README.br.md">Português (Brasil)</a> |
  <a href="README.th.md">ไทย</a> |
  <a href="README.tr.md">Türkçe</a> |
  <a href="README.uk.md">Українська</a> |
  <a href="README.bn.md">বাংলা</a> |
  <a href="README.gr.md">Ελληνικά</a> |
  <a href="README.vi.md">Tiếng Việt</a>
</p>

[![OpenCode Terminal UI](services/site/public/v1/docs/assets/lander/screenshot.png)](https://opencode.ai)

---

### Instalasi

```bash
# YOLO
curl -fsSL https://opencode.ai/v2/install | bash

# Package managers
npm i -g @opencode/cli@latest      # or bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS and Linux (recommended, always up to date)
brew install opencode              # macOS and Linux (official brew formula, updated less)
sudo pacman -S opencode            # Arch Linux (Stable)
paru -S opencode-beta              # Arch Linux (Latest from AUR)
mise use -g opencode               # Any OS
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> Hapus versi yang lebih lama dari 0.1.x sebelum menginstal.

### Aplikasi Desktop (BETA)

OpenCode juga tersedia sebagai aplikasi desktop. Unduh dari [opencode.ai/download](https://opencode.ai/download).

| Platform              | Unduhan                            |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm`, atau `.AppImage`   |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### Direktori Instalasi

Skrip instalasi memasang OpenCode ke `$HOME/.opencode/bin`.

### Agen

OpenCode menyertakan dua agen bawaan yang dapat kamu ganti dengan tombol `Tab`.

- **build** - Agen bawaan dengan akses penuh untuk pekerjaan pengembangan
- **plan** - Agen baca-saja untuk analisis dan eksplorasi kode
  - Menolak pengeditan berkas secara bawaan
  - Meminta izin sebelum menjalankan perintah bash
  - Ideal untuk menjelajahi codebase yang tidak dikenal atau merencanakan perubahan

Juga disertakan subagen **general** untuk pencarian kompleks dan tugas multilangkah.
Ini digunakan secara internal dan dapat dipanggil dengan `@general` di pesan.

Pelajari lebih lanjut tentang [agen](https://opencode.ai/docs/agents).

### Dokumentasi

Untuk info lebih lanjut tentang cara mengonfigurasi OpenCode, [**kunjugi dokumentasi kami**](https://opencode.ai/docs).

### Berkontribusi

Jika kamu tertarik berkontribusi pada OpenCode, silakan baca [dokumen kontribusi](./CONTRIBUTING.md) kami sebelum mengirimkan pull request.

### Membangun di atas OpenCode

Jika kamu mengerjakan proyek yang terkait dengan OpenCode dan menggunakan "opencode" sebagai bagian dari namanya, misalnya "opencode-dashboard" atau "opencode-mobile", tolong tambahkan catatan di README-mu untuk memperjelas bahwa proyek itu tidak dibangun oleh tim OpenCode dan tidak berafiliasi dengan kami dalam bentuk apa pun.

---

**Bergabung dengan komunitas kami** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)
