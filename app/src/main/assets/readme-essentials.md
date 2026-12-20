# DevShell Essentials

Paket CLI harian yang dipasang **otomatis pada sesi pertama** (sekali saja, butuh internet), atau kapan pun lewat tombol PASANG di tab PLUGIN / perintah `devshell-essentials`.

## Isi paket (18)

| Paket | Fungsi |
|---|---|
| `wget` | Unduh file dari internet |
| `unzip` / `zip` | Ekstrak & arsip |
| `htop` | Monitor proses & resource |
| `tmux` / `screen` | Multiplexer terminal (sesi persisten) |
| `sqlite3` | Database SQLite dari CLI |
| `rsync` | Sinkronisasi file cepat (`devshell-storage sync`) |
| `ncdu` | Analisa pemakaian disk interaktif |
| `bind9-dnsutils` | DNS tools (`dig`, `host`, `nslookup`) |
| `net-tools` | `ifconfig`, `route`, `arp` klasik |
| `netcat-traditional` | Uji koneksi port (`nc`) |
| `7zip` | Arsip 7z/rar/zip multi-format |
| `man-db` | Manual pages (`man`) |
| `lsof` | Daftar file terbuka proses |
| `file` | Deteksi tipe file |
| `python3-pip` | pip untuk Python (`python3 -m pip`) |
| `python3.14-venv` | `python3 -m venv` + ensurepip |

## Cara pakai

```bash
devshell-essentials   # pasang / perbarui semua paket di atas
devshell-doctor       # verifikasi: baris "tool essentials lengkap (17/17)"
                      # dan "venv+pip siap (ensurepip)"
```

Di tab PLUGIN, kartu **DevShell Essentials** menunjukkan status terpasang
dan tombol JALANKAN-nya merangkum paket yang sudah terpasang di terminal.
