package id.kalinative.app

import java.io.File

/** REGISTRY plugin DevShell — tab PLUGIN di drawer = "toko plugin" ala
 *  VSCode/Acode: kategori TERINSTALL & BELUM TERINSTALL. v1.61: 54 plugin + code102: 13 tool Wanz + 9 topic + 21 topic2 = 97 plugin
 *  (7 agent AI + essentials + 89 tool Kali/GitHub/Wanz/Topic, urut popularitas).
 *
 *  Sumber verifikasi (jangan tebak-tebak):
 *   • nama paket apt: pkg.kali.org/pkg/<pkg> — dicek HTTP 200 16 Nov 2026:
 *     nmap, metasploit-framework, sqlmap, hydra, gobuster, nikto, binwalk,
 *     sherlock, h8mail (tshark = biner dari source "wireshark"; john = biner
 *     /usr/sbin/john dari source "john")
 *   • tools GitHub di-install PAKAI CARA RESMI README masing-masing
 *     (git clone + install.sh / bash script / pip3), README ASLI-nya
 *     dibundel di assets (readme-<id>.md) — diambil dari repo resmi:
 *     raw.githubusercontent / mirror gitlab Kali, 16 Nov 2026.
 *   • ikon resmi: menu-icons/scalable/apps/kali-<tool>.svg dari repo
 *     kalilinux/packages/kali-menu (branch kali/master) dirasterisasi 96px
 *     → drawable tool_<id>.png. Tool di luar menu Kali (seeker, zphisher,
 *     hound, holehe, user-scanner, h8mail) = avatar huruf.
 *
 *  SELEKTIF (cek komunitas, jangan masukin semua): hanya tool yang benar-benar
 *  jalan di rootless proot. YANG DIBUANG: aircrack-ng (monitor mode butuh
 *  kernel custom/root/USB adapter), hashcat (butuh OpenCL runtime, di proot
 *  gagal "Not enough memory" — hashcat #3607, termux TUR #1866),
 *  evil-twin/airodump (monitor mode).
 */
object PluginRegistry {

    data class Plugin(
        val id: String,             // dipakai di mode "pkg:<id>:install|uninstall|run"
        val name: String,
        val desc: String,           // deskripsi singkat fungsi tool
        val pkgs: List<String>,     // nama paket apt (kosong = install cara resmi GitHub)
        val binPaths: List<String>, // path biner di rootfs (deteksi terpasang)
        val docsUrl: String,        // link repo/dokumentasi resmi
        val icon: String = "",      // nama drawable (tool_nmap dst) — kosong = avatar huruf
        val readmeAsset: String = "", // README asli di assets (readme-<id>.md)
        val readmeBase: String = "",  // base URL repo utk gambar relative README
        val installCmd: String? = null, // payload install khusus (cara resmi README)
        val runCmd: String? = null,
        val uninstallCmd: String? = null,
        val big: Boolean = false,   // true = instalasi besar (metasploit ±1 GB)
        val official: Boolean = true // tampilkan badge verified
    )

    val opencode = Plugin(
        id = "opencode",
        name = "opencode",
        desc = "AI coding agent — Terminal, Plan, Build (jalur installer resmi + npm)",
        pkgs = emptyList(),
        binPaths = listOf("root/.opencode/bin/opencode", "usr/local/bin/opencode"),
        docsUrl = "https://github.com/anomalyco/opencode",
        readmeAsset = "opencode-readme.md",
        readmeBase = "https://raw.githubusercontent.com/anomalyco/opencode/dev/"
    )

    private const val RAW = "https://raw.githubusercontent.com/"

    val all: List<Plugin> = listOf(
        opencode,
        // ── v1.61: agent AI CLI tambahan (definisi di PluginPack.kt) ──
        PluginPack.all.first(), PluginPack.all[1], PluginPack.all[2],
        PluginPack.all[3], PluginPack.all[4], PluginPack.all[5],
        // ── paket CLI harian (BUG-07 laporan 17 Nov: wget/unzip/nc/htop/tmux
        //    dll belum ada) — SATU-KETUK di toko, BUKAN preinstall otomatis
        //    (rootfs-mini tetap ramping; APK tidak bengkak). Nama paket
        //    diverifikasi pkg.kali.org 17 Nov: dnsutils → bind9-dnsutils,
        //    p7zip-full → 7zip (dahulu diganti di Kali rolling).
        //    tcpdump/iptables TIDAK dimasukkan: raw socket diblok rootless.
        Plugin("essentials", "DevShell Essentials",
            "Paket CLI harian: wget unzip zip htop tmux screen sqlite3 rsync ncdu dnsutils net-tools netcat 7zip man-db lsof file python3-pip python3.14-venv",
            listOf("wget", "unzip", "zip", "htop", "tmux", "screen", "sqlite3",
                "rsync", "ncdu", "bind9-dnsutils", "net-tools", "netcat-traditional",
                "7zip", "man-db", "lsof", "file", "python3-pip", "python3.14-venv"),
            listOf("usr/bin/wget"), "https://www.kali.org/tools/",
            readmeAsset = "", readmeBase = "",
            runCmd =
                "echo '>> DevShell Essentials — tool harian terpasang:'; " +
                "dpkg -l wget unzip zip htop tmux screen sqlite3 rsync ncdu " +
                "bind9-dnsutils net-tools netcat-traditional 7zip man-db lsof file python3-pip python3.14-venv 2>/dev/null | " +
                "grep '^ii' | awk '{print \\\$2}'; " +
                "echo '>> tips: ncdu = cek disk, tmux = multi jendela, netcat = uji port'; " +
                "exec bash --login -i"),
        // ── tools Kali (apt — cara install Kali Linux asli) ──
        Plugin("nmap", "nmap",
            "Pemindai port & jaringan paling populer — wajib recon. Di proot pakai -sT -Pn",
            listOf("nmap"), listOf("usr/bin/nmap"), "https://nmap.org",
            icon = "tool_nmap", readmeAsset = "readme-nmap.md",
            readmeBase = RAW + "nmap/nmap/master/"),
        Plugin("nuclei", "nuclei",
            "Pemindai kerentanan template-based (Go, ±26k star) — 9000+ template komunitas · HANYA sistem sendiri/berizin",
            listOf("nuclei"), listOf("usr/bin/nuclei"),
            "https://github.com/projectdiscovery/nuclei",
            icon = "tool_nuclei",
            readmeAsset = "readme-nuclei.md",
            readmeBase = RAW + "projectdiscovery/nuclei/main/",
            runCmd =
                "if command -v nuclei >/dev/null 2>&1; then echo '>> nuclei — target HANYA sistem milikmu/berizin'; exec nuclei -h; fi; " +
                "echo '>> nuclei belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("subfinder", "subfinder",
            "Pengumpul subdomain pasif dari 100+ sumber OSINT — tidak menyentuh target langsung",
            listOf("subfinder"), listOf("usr/bin/subfinder"),
            "https://github.com/projectdiscovery/subfinder",
            icon = "tool_subfinder",
            readmeAsset = "readme-subfinder.md",
            readmeBase = RAW + "projectdiscovery/subfinder/main/"),
        Plugin("httpx", "httpx",
            "Pemindai HTTP massal: host hidup, judul, status, teknologi, screenshot (proyekdiscovery)",
            listOf("httpx-toolkit"), listOf("usr/bin/httpx", "usr/bin/httpx-toolkit"),
            "https://github.com/projectdiscovery/httpx",
            readmeAsset = "readme-httpx.md",
            readmeBase = RAW + "projectdiscovery/httpx/main/"),
        Plugin("msf", "metasploit-framework",
            "Kerangka eksploitasi terpopuler (msfconsole). BESAR ±1 GB — butuh waktu & ruang",
            listOf("metasploit-framework"), listOf("usr/bin/msfconsole"),
            "https://www.metasploit.com", icon = "tool_msf",
            readmeAsset = "readme-msf.md",
            readmeBase = RAW + "rapid7/metasploit-framework/master/", big = true),
        Plugin("netexec", "netexec",
            "NetExec (nxc): enumerasi & eksploitasi SMB/SSH/LDAP/RDP penerus CrackMapExec · HANYA sistem sendiri/berizin",
            listOf("netexec"), listOf("usr/bin/netexec", "usr/bin/nxc"),
            "https://github.com/Pennyw0rth/NetExec",
            icon = "tool_netexec",
            readmeAsset = "readme-netexec.md",
            readmeBase = RAW + "Pennyw0rth/NetExec/main/",
            runCmd =
                "if command -v netexec >/dev/null 2>&1; then echo '>> nxc — target HANYA sistem milikmu/berizin'; exec netexec --help; fi; " +
                "echo '>> netexec belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("sqlmap", "sqlmap",
            "Otomatisasi pengujian & eksploitasi SQL injection",
            listOf("sqlmap"), listOf("usr/bin/sqlmap"), "https://sqlmap.org",
            icon = "tool_sqlmap", readmeAsset = "readme-sqlmap.md",
            readmeBase = RAW + "sqlmapproject/sqlmap/master/"),
        Plugin("ffuf", "ffuf",
            "Fuzzer web super cepat (Go, ±13k star): direktori, parameter, vhost, proxy · HANYA sistem sendiri/berizin",
            listOf("ffuf"), listOf("usr/bin/ffuf"),
            "https://github.com/ffuf/ffuf",
            icon = "tool_ffuf",
            readmeAsset = "readme-ffuf.md",
            readmeBase = RAW + "ffuf/ffuf/master/"),
        Plugin("feroxbuster", "feroxbuster",
            "Brute-force direktori web rekursif (Rust, sangat cepat) — penerus dirb modern · HANYA sistem sendiri/berizin",
            listOf("feroxbuster"), listOf("usr/bin/feroxbuster"),
            "https://github.com/epi052/feroxbuster",
            icon = "tool_feroxbuster",
            readmeAsset = "readme-feroxbuster.md",
            readmeBase = RAW + "epi052/feroxbuster/main/"),
        Plugin("dirsearch", "dirsearch",
            "Brute-force path web berbasis Python dengan 40+ wordlist bawaan · HANYA sistem sendiri/berizin",
            listOf("dirsearch"), listOf("usr/bin/dirsearch"),
            "https://github.com/maurosoria/dirsearch",
            icon = "tool_dirsearch",
            readmeAsset = "readme-dirsearch.md",
            readmeBase = RAW + "maurosoria/dirsearch/master/"),
        Plugin("dirb", "dirb",
            "Klasik Kali: brute-force direktori web pakai wordlist bawaan /usr/share/dirb · HANYA sistem sendiri/berizin",
            listOf("dirb"), listOf("usr/bin/dirb"),
            "https://www.kali.org/tools/dirb/",
            icon = "tool_dirb",
            readmeAsset = "readme-dirb.md"),
        Plugin("whatweb", "whatweb",
            "Identifikasi teknologi web: CMS, framework, server — 1800+ plugin fingerprint",
            listOf("whatweb"), listOf("usr/bin/whatweb"),
            "https://github.com/urbanadventurer/WhatWeb",
            icon = "tool_whatweb",
            readmeAsset = "readme-whatweb.md",
            readmeBase = RAW + "urbanadventurer/WhatWeb/master/"),
        Plugin("arjun", "arjun",
            "Temukan parameter HTTP tersembunyi (query/body/header) pada target web · HANYA sistem sendiri/berizin",
            listOf("arjun"), listOf("usr/bin/arjun"),
            "https://github.com/s0md3v/Arjun",
            icon = "tool_arjun",
            readmeAsset = "readme-arjun.md",
            readmeBase = RAW + "s0md3v/Arjun/master/"),
        Plugin("wafw00f", "wafw00f",
            "Deteksi & fingerprint Web Application Firewall (150+ WAF dikenali)",
            listOf("wafw00f"), listOf("usr/bin/wafw00f"),
            "https://github.com/EnableSecurity/wafw00f",
            icon = "tool_wafw00f",
            readmeAsset = "readme-wafw00f.md",
            readmeBase = RAW + "EnableSecurity/wafw00f/master/"),
        Plugin("hydra", "hydra",
            "Brute-force login SSH/FTP/HTTP/web form — uji kekuatan password",
            listOf("hydra"), listOf("usr/bin/hydra", "usr/sbin/hydra"),
            "https://github.com/vanhauser-thc/thc-hydra", icon = "tool_hydra",
            readmeAsset = "readme-hydra.md",
            readmeBase = RAW + "vanhauser-thc/thc-hydra/master/"),
        Plugin("medusa", "medusa",
            "Brute-force login paralel multi-protokol (SSH/FTP/HTTP/SMB/RDP) pendamping hydra · HANYA sistem sendiri/berizin",
            listOf("medusa"), listOf("usr/bin/medusa", "usr/sbin/medusa"),
            "https://github.com/jmk-foofus/medusa",
            icon = "tool_medusa",
            readmeAsset = "readme-medusa.md"),
        Plugin("john", "john",
            "John the Ripper — password cracker klasik (offline hash cracking, CPU)",
            listOf("john"), listOf("usr/sbin/john", "usr/bin/john"),
            "https://github.com/openwall/john", icon = "tool_john",
            readmeAsset = "readme-john.md",
            readmeBase = RAW + "openwall/john/master/"),
        Plugin("hashid", "hashid",
            "Identifikasi 220+ tipe hash + mode hashcat/john yang cocok (pemasangan pair john)",
            listOf("hashid"), listOf("usr/bin/hashid"),
            "https://www.kali.org/tools/hashid/",
            icon = "tool_hashid",
            readmeAsset = "readme-hashid.md"),
        Plugin("cewl", "cewl",
            "Generator wordlist dari isi situs target — pasangan hydra/medusa/john · HANYA sistem sendiri/berizin",
            listOf("cewl"), listOf("usr/bin/cewl"),
            "https://github.com/digininja/CeWL",
            icon = "tool_cewl",
            readmeAsset = "readme-cewl.md",
            readmeBase = RAW + "digininja/CeWL/master/"),
        Plugin("gobuster", "gobuster",
            "Brute-force direktori/URL & vhost pada web server",
            listOf("gobuster"), listOf("usr/bin/gobuster"),
            "https://github.com/OJ/gobuster", icon = "tool_gobuster",
            readmeAsset = "readme-gobuster.md",
            readmeBase = RAW + "OJ/gobuster/master/"),
        Plugin("nikto", "nikto",
            "Pemindai kerentanan web server klasik",
            listOf("nikto"), listOf("usr/bin/nikto"), "https://cirt.net/Nikto2",
            icon = "tool_nikto", readmeAsset = "readme-nikto.md",
            readmeBase = RAW + "sullo/nikto/main/"),
        Plugin("wpscan", "wpscan",
            "Pemindai keamanan WordPress resmi: user, plugin, tema, vuln (DB diperbarui harian) · HANYA sistem sendiri/berizin",
            listOf("wpscan"), listOf("usr/bin/wpscan"),
            "https://github.com/wpscanteam/wpscan",
            icon = "tool_wpscan",
            readmeAsset = "readme-wpscan.md",
            readmeBase = RAW + "wpscanteam/wpscan/master/"),
        Plugin("binwalk", "binwalk",
            "Analisis & ekstraksi firmware/binary image",
            listOf("binwalk"), listOf("usr/bin/binwalk"),
            "https://github.com/ReFirmLabs/binwalk", icon = "tool_binwalk",
            readmeAsset = "readme-binwalk.md",
            readmeBase = RAW + "ReFirmLabs/binwalk/master/"),
        Plugin("tshark", "tshark",
            "Wireshark CLI — analisis file .pcap (capture langsung tidak bisa: rootless)",
            listOf("tshark"), listOf("usr/bin/tshark"), "https://www.wireshark.org",
            icon = "tool_tshark", readmeAsset = "readme-tshark.md",
            readmeBase = RAW + "wireshark/wireshark/master/"),
        Plugin("sherlock", "sherlock",
            "OSINT — lacak akun media sosial berdasarkan username (ratusan situs)",
            listOf("sherlock"), listOf("usr/bin/sherlock"),
            "https://github.com/sherlock-project/sherlock", icon = "tool_sherlock",
            readmeAsset = "readme-sherlock.md",
            readmeBase = RAW + "sherlock-project/sherlock/master/docs/"),
        Plugin("maigret", "maigret",
            "OSINT username: cari akun di 2000+ situs (penerus sherlock yang lebih agresif)",
            emptyList(), listOf("root/.local/bin/maigret"),
            "https://github.com/soxoj/maigret",
            readmeAsset = "readme-maigret.md",
            readmeBase = RAW + "soxoj/maigret/main/",
            installCmd =
                "apt-get install -y pipx >/dev/null 2>&1; " +
                "pipx install maigret && echo '>> maigret terpasang — jalankan: maigret username'; " +
                "echo '>> bila belum ada di PATH: ~/.local/bin/maigret'",
            runCmd =
                "if command -v maigret >/dev/null 2>&1; then exec maigret --help; fi; " +
                "if [ -x /root/.local/bin/maigret ]; then exec /root/.local/bin/maigret --help; fi; " +
                "echo '>> maigret belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "pipx uninstall maigret 2>/dev/null; " +
                "echo '>> maigret dihapus'; exec bash --login -i"),
        Plugin("theharvester", "theHarvester",
            "OSINT email/domain/nama dari 100+ sumber publik (bing, crt.sh, github dll)",
            listOf("theharvester"), listOf("usr/bin/theHarvester", "usr/bin/theharvester"),
            "https://github.com/laramies/theHarvester",
            readmeAsset = "readme-theharvester.md",
            readmeBase = RAW + "laramies/theHarvester/master/"),
        Plugin("sublist3r", "sublist3r",
            "Subdomain pasif via Google/Yahoo/VirusTotal/Netcraft dll (Python klasik)",
            listOf("sublist3r"), listOf("usr/bin/sublist3r"),
            "https://github.com/aboul3la/Sublist3r",
            icon = "tool_sublist3r",
            readmeAsset = "readme-sublist3r.md",
            readmeBase = RAW + "aboul3la/Sublist3r/master/"),
        Plugin("recon-ng", "recon-ng",
            "Kerangka recon ala metasploit: modul OSINT, database hasil, laporan — INTERAKTIF",
            listOf("recon-ng"), listOf("usr/bin/recon-ng"),
            "https://github.com/lanmaster53/recon-ng",
            icon = "tool_reconng",
            readmeAsset = "readme-recon-ng.md",
            readmeBase = RAW + "lanmaster53/recon-ng/master/",
            runCmd =
                "if command -v recon-ng >/dev/null 2>&1; then echo '>> recon-ng — marketplace: marketplace search / modules search'; exec recon-ng; fi; " +
                "echo '>> recon-ng belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("h8mail", "h8mail",
            "OSINT email — cari kebocoran (breach) & kredensial dari database publik",
            listOf("h8mail"), listOf("usr/bin/h8mail"),
            "https://github.com/s0md3v/h8mail",
            readmeAsset = "readme-h8mail.md",
            readmeBase = RAW + "s0md3v/h8mail/main/"),
        // ── tools GitHub terkenal (install PAKAI CARA RESMI README-nya) ──
        Plugin("seeker", "seeker",
            "Dapatkan lokasi presisi via halaman web + tunnel (whitehat location test)",
            emptyList(), listOf("opt/seeker/seeker.py"),
            "https://github.com/thewhiteh4t/seeker",
            readmeAsset = "readme-seeker.md",
            readmeBase = RAW + "thewhiteh4t/seeker/master/",
            installCmd =
                "echo '>> memasang seeker (cara resmi: install.sh)...'; " +
                "apt-get update && apt-get install -y git php python3 python3-pip; " +
                "rm -rf /opt/seeker; " +
                "git clone --depth=1 https://github.com/thewhiteh4t/seeker.git /opt/seeker && " +
                "cd /opt/seeker && chmod +x install.sh && ./install.sh; " +
                "pip3 install --break-system-packages -U requests packaging psutil 2>/dev/null; " +
                "if [ -f /opt/seeker/seeker.py ]; then " +
                "echo '>> seeker terpasang di /opt/seeker — JALANKAN lewat tombol plugin'; " +
                "else echo '>> pemasangan gagal — cek /opt/seeker/logs/install.log'; fi; " +
                "exec bash --login -i",
            runCmd =
                "if [ -f /opt/seeker/seeker.py ]; then cd /opt/seeker; " +
                "exec python3 seeker.py; fi; " +
                "echo '>> seeker belum terpasang — PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "rm -rf /opt/seeker; " +
                "echo '>> seeker dihapus — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"),
        Plugin("zphisher", "zphisher",
            "Perangkat phishing otomatis 30+ template (hanya utk uji keamanan berizin!)",
            emptyList(), listOf("opt/zphisher/zphisher.sh"),
            "https://github.com/htr-tech/zphisher",
            readmeAsset = "readme-zphisher.md",
            readmeBase = RAW + "htr-tech/zphisher/master/",
            installCmd =
                "echo '>> memasang zphisher (cara resmi: git clone --depth=1)...'; " +
                "apt-get update && apt-get install -y git curl php wget unzip; " +
                "rm -rf /opt/zphisher; " +
                "git clone --depth=1 https://github.com/htr-tech/zphisher.git /opt/zphisher; " +
                "if [ -f /opt/zphisher/zphisher.sh ]; then " +
                "echo '>> zphisher terpasang di /opt/zphisher — JALANKAN lewat tombol plugin'; " +
                "else echo '>> pemasangan gagal — cek koneksi'; fi; " +
                "exec bash --login -i",
            runCmd =
                "if [ -f /opt/zphisher/zphisher.sh ]; then " +
                "exec bash /opt/zphisher/zphisher.sh; fi; " +
                "echo '>> zphisher belum terpasang — PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "rm -rf /opt/zphisher; " +
                "echo '>> zphisher dihapus — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"),
        Plugin("set", "setoolkit",
            "Social-Engineer Toolkit (TrustedSec): kerangka uji rekayasa sosial — INTERAKTIF · HANYA sistem sendiri/berizin",
            listOf("set"), listOf("usr/bin/setoolkit", "usr/share/set"),
            "https://github.com/trustedsec/social-engineer-toolkit",
            readmeAsset = "readme-set.md",
            readmeBase = RAW + "trustedsec/social-engineer-toolkit/master/",
            runCmd =
                "if command -v setoolkit >/dev/null 2>&1; then echo '>> SET — kerangka uji rekayasa sosial. HANYA sistem milikmu/berizin'; exec setoolkit; fi; " +
                "echo '>> setoolkit belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("gophish", "gophish",
            "Kerangka simulasi phishing untuk pelatihan keamanan (kampanye email uji) — server web port 3333 · HANYA sistem sendiri/berizin",
            listOf("gophish"), listOf("usr/bin/gophish"),
            "https://github.com/gophish/gophish",
            readmeAsset = "readme-gophish.md",
            readmeBase = RAW + "gophish/gophish/master/",
            runCmd =
                "if command -v gophish >/dev/null 2>&1; then echo '>> gophish: buka https://127.0.0.1:3333 (login default admin/gophish — ganti!). HANYA untuk simulasi berizin'; exec gophish; fi; " +
                "echo '>> gophish belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("hound", "hound",
            "Dapatkan lokasi GPS + info perangkat via link & tunnel Cloudflare",
            emptyList(), listOf("opt/hound/hound.sh"),
            "https://github.com/techchipnet/hound",
            readmeAsset = "readme-hound.md",
            readmeBase = RAW + "techchipnet/hound/master/",
            installCmd =
                "echo '>> memasang hound (cara resmi README: php + clone)...'; " +
                "apt-get update && apt-get install -y php unzip git wget; " +
                "rm -rf /opt/hound; " +
                "git clone --depth=1 https://github.com/techchipnet/hound /opt/hound; " +
                "if [ -f /opt/hound/hound.sh ]; then " +
                "echo '>> hound terpasang di /opt/hound — JALANKAN lewat tombol plugin'; " +
                "else echo '>> pemasangan gagal — cek koneksi'; fi; " +
                "exec bash --login -i",
            runCmd =
                "if [ -f /opt/hound/hound.sh ]; then cd /opt/hound; " +
                "exec bash hound.sh; fi; " +
                "echo '>> hound belum terpasang — PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "rm -rf /opt/hound; " +
                "echo '>> hound dihapus — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"),
        Plugin("gitleaks", "gitleaks",
            "Pemindai rahasia bocor (API key/token/password) di repo & riwayat git",
            listOf("gitleaks"), listOf("usr/bin/gitleaks"),
            "https://github.com/gitleaks/gitleaks",
            readmeAsset = "readme-gitleaks.md",
            readmeBase = RAW + "gitleaks/gitleaks/master/"),
        Plugin("holehe", "holehe",
            "OSINT email — cek apakah email terdaftar di 120+ situs (via reset password)",
            emptyList(), listOf("usr/local/bin/holehe"),
            "https://github.com/megadose/holehe",
            readmeAsset = "readme-holehe.md",
            readmeBase = RAW + "megadose/holehe/master/",
            installCmd =
                "echo '>> memasang holehe (cara resmi: pip install)...'; " +
                "apt-get update && apt-get install -y python3-pip; " +
                "pip3 install --break-system-packages holehe; " +
                "if command -v holehe >/dev/null 2>&1; then " +
                "echo '>> holehe terpasang:'; holehe --version 2>/dev/null | head -1 || true; " +
                "echo '>> kembali ke plugin — tombolnya sekarang JALANKAN'; " +
                "else echo '>> pemasangan gagal — lihat pesan pip di atas'; fi; " +
                "exec bash --login -i",
            runCmd =
                "if command -v holehe >/dev/null 2>&1; then exec holehe; fi; " +
                "echo '>> holehe belum terpasang — PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "pip3 uninstall -y --break-system-packages holehe 2>/dev/null; " +
                "echo '>> holehe dihapus — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"),
        Plugin("userscanner", "user-scanner",
            "OSINT 2-in-1: email + username di 2700+ vektor pemindaian (kaifcodec)",
            emptyList(), listOf("usr/local/bin/user-scanner"),
            "https://github.com/kaifcodec/user-scanner",
            readmeAsset = "readme-userscanner.md",
            readmeBase = RAW + "kaifcodec/user-scanner/main/",
            installCmd =
                "echo '>> memasang user-scanner (cara resmi: pip install)...'; " +
                "apt-get update && apt-get install -y python3-pip; " +
                "pip3 install --break-system-packages user-scanner; " +
                "if command -v user-scanner >/dev/null 2>&1; then " +
                "echo '>> user-scanner terpasang — kembali ke plugin, tombolnya JALANKAN'; " +
                "else echo '>> pemasangan gagal — lihat pesan pip di atas'; fi; " +
                "exec bash --login -i",
            runCmd =
                "if command -v user-scanner >/dev/null 2>&1; then exec user-scanner; fi; " +
                "echo '>> user-scanner belum terpasang — PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "pip3 uninstall -y --break-system-packages user-scanner 2>/dev/null; " +
                "echo '>> user-scanner dihapus — tombol plugin kembali ke PASANG'; " +
                "exec bash --login -i"),
        Plugin("impacket", "impacket",
            "Kelas Python + contoh SMB/MSRPC: secretsdump.py GetNPUsers.py psexec.py dll · HANYA sistem sendiri/berizin",
            listOf("python3-impacket"), listOf("usr/lib/python3/dist-packages/impacket"),
            "https://github.com/fortra/impacket",
            readmeAsset = "readme-impacket.md",
            readmeBase = RAW + "fortra/impacket/master/",
            runCmd =
                "dpkg -L python3-impacket 2>/dev/null | grep 'examples/' | grep '[.]py' | head -20; " +
                "echo '>> jalankan contoh: python3 <path>.py --help'; exec bash --login -i"),
        Plugin("smbmap", "smbmap",
            "Enumerasi share SMB: izin baca/tulis, daftar file, download · HANYA sistem sendiri/berizin",
            listOf("smbmap"), listOf("usr/bin/smbmap"),
            "https://github.com/ShawnDEvans/smbmap",
            icon = "tool_smbmap",
            readmeAsset = "readme-smbmap.md",
            readmeBase = RAW + "ShawnDEvans/smbmap/master/"),
        Plugin("enum4linux", "enum4linux",
            "Enumerasi Windows/Samba via SMB null session: user, share, policy",
            listOf("enum4linux"), listOf("usr/bin/enum4linux", "usr/bin/enum4linux.pl"),
            "https://www.kali.org/tools/enum4linux/",
            icon = "tool_enum4linux",
            readmeAsset = "readme-enum4linux.md"),
        Plugin("fierce", "fierce",
            "DNS recon: brute subdomain + deteksi wildcard + reverse lookup tetangga",
            listOf("fierce"), listOf("usr/bin/fierce"),
            "https://github.com/mschwager/fierce",
            icon = "tool_fierce",
            readmeAsset = "readme-fierce.md",
            readmeBase = RAW + "mschwager/fierce/master/"),
        Plugin("dnsrecon", "dnsrecon",
            "Enumerasi DNS: rekursif, brute, zone transfer, cache snooping, SE",
            listOf("dnsrecon"), listOf("usr/bin/dnsrecon"),
            "https://github.com/darkoperator/dnsrecon",
            icon = "tool_dnsrecon",
            readmeAsset = "readme-dnsrecon.md",
            readmeBase = RAW + "darkoperator/dnsrecon/master/"),
        Plugin("aircrack", "aircrack-ng",
            "Crack WPA/WEP dari file capture. JUJUR: capture butuh mode monitor (kernel) — TIDAK bisa di rootless; cracking file .cap tetap jalan",
            listOf("aircrack-ng"), listOf("usr/bin/aircrack-ng", "usr/sbin/aircrack-ng"),
            "https://github.com/aircrack-ng/aircrack-ng",
            icon = "tool_aircrack",
            readmeAsset = "readme-aircrack.md",
            readmeBase = RAW + "aircrack-ng/aircrack-ng/master/",
            runCmd =
                "if command -v aircrack-ng >/dev/null 2>&1; then echo '>> JUJUR: capture (airodump) butuh mode monitor — tidak bisa di rootless. Cracking file .cap JALAN'; exec aircrack-ng --help 2>&1 | head -30; exec bash --login -i; fi; " +
                "echo '>> aircrack-ng belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("exiftool", "exiftool",
            "Baca/edit metadata EXIF/GPS/IPTC — OSINT foto: kamera, koordinat, software",
            listOf("libimage-exiftool-perl"), listOf("usr/bin/exiftool"),
            "https://exiftool.org",
            readmeAsset = "readme-exiftool.md",
            runCmd =
                "if command -v exiftool >/dev/null 2>&1; then echo '>> contoh: exiftool -gps:all foto.jpg'; exec exiftool; fi; " +
                "echo '>> exiftool belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i"),
        Plugin("cloudflared", "cloudflared",
            "Terowongan Cloudflare: beri URL publik ke server lokal (pasangan seeker/zphisher)",
            emptyList(), listOf("usr/bin/cloudflared"),
            "https://github.com/cloudflare/cloudflared",
            readmeAsset = "readme-cloudflared.md",
            readmeBase = RAW + "cloudflare/cloudflared/master/",
            installCmd =
                "curl -fsSL https://github.com/cloudflare/cloudflared/releases/latest/download/cloudflared-linux-arm64.deb -o /tmp/cloudflared.deb && " +
                "dpkg -i /tmp/cloudflared.deb && rm -f /tmp/cloudflared.deb && " +
                "echo '>> cloudflared terpasang — contoh: cloudflared tunnel --url http://localhost:8080' && cloudflared --version",
            runCmd =
                "if command -v cloudflared >/dev/null 2>&1; then echo '>> contoh: cloudflared tunnel --url http://localhost:8080 (URL publik muncul di layar)'; exec bash --login -i; fi; " +
                "echo '>> cloudflared belum terpasang — tekan PASANG dulu di tab PLUGIN'; " +
                "exec bash --login -i",
            uninstallCmd =
                "dpkg -r cloudflared 2>/dev/null; " +
                "echo '>> cloudflared dihapus'; exec bash --login -i"),

    ) + WanzPack.all + TopicPack.all + Topic2Pack.all

    fun byId(id: String): Plugin = all.firstOrNull { it.id == id } ?: opencode

    /** terpasang = salah satu biner/kandidat ada di rootfs */
    fun installed(p: Plugin): Boolean = try {
        p.binPaths.any { File(KaliPaths.rootfsDir, it).exists() }
    } catch (_: Throwable) { false }
}
