package id.kalinative.app

import id.kalinative.app.PluginRegistry.Plugin

/** code102: tools milik Wanz Xploit dari github.com/wanzxploit — dipasang
 *  dengan cara resmi README masing-masing: git clone --depth 1 ke /opt/<id>,
 *  dependensi Python via pip (--break-system-packages) bila ada
 *  requirements.txt, launcher /usr/local/bin/<bin>. Fork ditandai
 *  official=false (tanpa badge terverifikasi). */
internal object WanzPack {

    private const val RAW = "https://raw.githubusercontent.com/"

    private fun pyTool(
        id: String, name: String, desc: String, repo: String,
        main: String = "main.py", bin: String = id, branch: String = "main",
        official: Boolean = true, aptExtra: String = ""
    ): Plugin = Plugin(
        id, name, desc,
        emptyList(), listOf("usr/local/bin/$bin"),
        "https://github.com/wanzxploit/$repo",
        readmeBase = RAW + "wanzxploit/$repo/$branch/",
        installCmd =
            "apt-get install -y python3 python3-pip git $aptExtra >/dev/null 2>&1; " +
            "rm -rf /opt/$id; git clone --depth 1 https://github.com/wanzxploit/$repo.git /opt/$id; " +
            "cd /opt/$id && (test -f requirements.txt && python3 -m pip install --break-system-packages -q -r requirements.txt || true); " +
            "printf '#!/bin/sh\\nexec python3 /opt/$id/$main \\\"\\\$@\\\"\\n' > /usr/local/bin/$bin && chmod +x /usr/local/bin/$bin; " +
            "echo '>> $name terpasang — menjalankan $bin...'; if command -v $bin >/dev/null 2>&1; then exec $bin; fi; exec bash --login -i",
        runCmd =
            "if command -v $bin >/dev/null 2>&1; then exec $bin; fi; " +
            "echo '>> $name belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "rm -f /usr/local/bin/$bin; rm -rf /opt/$id; " +
            "echo '>> $name dihapus'; exec bash --login -i",
        official = official
    )

    private fun phpTool(
        id: String, name: String, desc: String, repo: String,
        main: String, bin: String = id
    ): Plugin = Plugin(
        id, name, desc,
        emptyList(), listOf("usr/local/bin/$bin"),
        "https://github.com/wanzxploit/$repo",
        readmeBase = RAW + "wanzxploit/$repo/main/",
        installCmd =
            "apt-get install -y php-cli git >/dev/null 2>&1; " +
            "rm -rf /opt/$id; git clone --depth 1 https://github.com/wanzxploit/$repo.git /opt/$id; " +
            "printf '#!/bin/sh\\nexec php /opt/$id/$main \\\"\\\$@\\\"\\n' > /usr/local/bin/$bin && chmod +x /usr/local/bin/$bin; " +
            "echo '>> $name terpasang — menjalankan $bin...'; if command -v $bin >/dev/null 2>&1; then exec $bin; fi; exec bash --login -i",
        runCmd =
            "if command -v $bin >/dev/null 2>&1; then exec $bin; fi; " +
            "echo '>> $name belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "rm -f /usr/local/bin/$bin; rm -rf /opt/$id; " +
            "echo '>> $name dihapus'; exec bash --login -i"
    )

    val all: List<Plugin> = listOf(
        pyTool(
            "doble-short", "Doble-Short",
            "Pemendek URL (Bitly/TinyURL/Cutt.ly) tunggal & massal dgn indikator progres",
            "Doble-Short"
        ),
        pyTool(
            "zero-eight", "zero-eight",
            "OSINT nomor HP Indonesia: provider & area asal nomor — tanpa dependensi eksternal",
            "zero-eight"
        ),
        pyTool(
            "ip-loc", "IP-LOC",
            "Lacak lokasi dari alamat IP (kota, ISP, provider) — edukasi privasi",
            "IP-LOC"
        ),
        pyTool(
            "tempmail", "TempMail",
            "Email sementara: buat alamat, baca inbox & isi email langsung dari terminal",
            "TempMail"
        ),
        pyTool(
            "webscan", "WebScan",
            "Scan website: IP, kerentanan, detail SSL & info sensitif (Python/Rich) · HANYA sistem sendiri/berizin",
            "WebScan"
        ),
        pyTool(
            "secret", "secret",
            "Enkripsi/obfuscate file skrip (Python/Bash/HTML/JS/PHP) sekali klik",
            "secret", main = "secret.py", bin = "secret"
        ),
        pyTool(
            "dos", "DoS",
            "Framework uji ketahanan DoS interaktif (Python/Rich) — edukasi · HANYA sistem sendiri/berizin",
            "DoS", bin = "dos"
        ),
        phpTool(
            "mata", "MATA",
            "Kirim traffic kunjungan ke URL lewat proxy (PHP, terminal) · HANYA sistem sendiri/berizin",
            "MATA", main = "visitor.php"
        ),
        Plugin(
            "mata-server", "MATA-SERVER",
            "Server web MATA: simulasi traffic situs dari dashboard lokal (PHP) · HANYA sistem sendiri/berizin",
            emptyList(), listOf("opt/mata-server/index.php"),
            "https://github.com/wanzxploit/MATA-SERVER",
            readmeBase = RAW + "wanzxploit/MATA-SERVER/main/",
            installCmd =
                "apt-get install -y php-cli python3 python3-pip git >/dev/null 2>&1; " +
                "rm -rf /opt/mata-server; git clone --depth 1 https://github.com/wanzxploit/MATA-SERVER.git /opt/mata-server; " +
                "cd /opt/mata-server && (test -f requirements.txt && python3 -m pip install --break-system-packages -q -r requirements.txt || true); " +
                "echo '>> MATA-SERVER terpasang — menjalankan server...'; exec php -S 127.0.0.1:8080 -t /opt/mata-server",
            runCmd =
                "if [ -f /opt/mata-server/index.php ]; then echo '>> MATA-SERVER di http://127.0.0.1:8080 — HANYA sistem sendiri/berizin'; exec php -S 127.0.0.1:8080 -t /opt/mata-server; fi; " +
                "echo '>> MATA-SERVER belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -rf /opt/mata-server; " +
                "echo '>> MATA-SERVER dihapus'; exec bash --login -i"
        ),
        Plugin(
            "gemini-server", "GEMINI-SERVER",
            "Chatbot Gemini AI lokal di localhost (Node.js — pakai API key Google AI kamu sendiri)",
            emptyList(), listOf("usr/local/bin/gemini-server"),
            "https://github.com/wanzxploit/GEMINI-SERVER",
            readmeBase = RAW + "wanzxploit/GEMINI-SERVER/main/",
            installCmd =
                "apt-get install -y nodejs git >/dev/null 2>&1; " +
                "rm -rf /opt/gemini-server; git clone --depth 1 https://github.com/wanzxploit/GEMINI-SERVER.git /opt/gemini-server; " +
                "cd /opt/gemini-server && (test -f package.json && npm install --omit=dev || true); " +
                "printf '#!/bin/sh\\nexec node /opt/gemini-server/server.js \\\"\\\$@\\\"\\n' > /usr/local/bin/gemini-server && chmod +x /usr/local/bin/gemini-server; " +
                "echo '>> GEMINI-SERVER terpasang — menjalankan...'; exec gemini-server",
            runCmd =
                "if command -v gemini-server >/dev/null 2>&1; then exec gemini-server; fi; " +
                "echo '>> GEMINI-SERVER belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -f /usr/local/bin/gemini-server; rm -rf /opt/gemini-server; " +
                "echo '>> GEMINI-SERVER dihapus'; exec bash --login -i"
        ),
        Plugin(
            "tunnel", "Tunnel",
            "Peluncur tunnel publik all-in-one: Cloudflare, localhost.run, Pinggy, Serveo + auto-reconnect",
            emptyList(), listOf("usr/local/bin/tunnel"),
            "https://github.com/wanzxploit/Tunnel",
            readmeBase = RAW + "wanzxploit/Tunnel/main/",
            installCmd =
                "apt-get install -y git curl openssh-client >/dev/null 2>&1; " +
                "rm -rf /opt/tunnel; git clone --depth 1 https://github.com/wanzxploit/Tunnel.git /opt/tunnel; " +
                "printf '#!/bin/sh\\nexec bash /opt/tunnel/run.sh \\\"\\\$@\\\"\\n' > /usr/local/bin/tunnel && chmod +x /usr/local/bin/tunnel; " +
                "echo '>> Tunnel terpasang — menjalankan...'; exec tunnel",
            runCmd =
                "if command -v tunnel >/dev/null 2>&1; then exec tunnel; fi; " +
                "echo '>> Tunnel belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -f /usr/local/bin/tunnel; rm -rf /opt/tunnel; " +
                "echo '>> Tunnel dihapus'; exec bash --login -i"
        ),
        Plugin(
            "camphish", "CamPhish",
            "Ambil foto kamera depan via link (fork CamPhish) · HANYA sistem sendiri/berizin",
            emptyList(), listOf("opt/camphish/camphish.sh"),
            "https://github.com/wanzxploit/CamPhish",
            readmeBase = RAW + "wanzxploit/CamPhish/master/",
            installCmd =
                "echo '>> memasang CamPhish (git clone + php)... HANYA utk sistem sendiri/berizin'; " +
                "apt-get update && apt-get install -y php openssh-client git wget curl; " +
                "rm -rf /opt/camphish; git clone --depth 1 https://github.com/wanzxploit/CamPhish.git /opt/camphish; " +
                "if [ -f /opt/camphish/camphish.sh ]; then echo '>> CamPhish terpasang di /opt/camphish — menjalankan...'; else echo '>> pemasangan gagal — cek koneksi'; fi; if [ -f /opt/camphish/camphish.sh ]; then exec bash /opt/camphish/camphish.sh; fi; " +
                "exec bash --login -i",
            runCmd =
                "if [ -f /opt/camphish/camphish.sh ]; then " +
                "echo '>> CamPhish — hanya perangkat sendiri/berizin'; exec bash /opt/camphish/camphish.sh; fi; " +
                "echo '>> CamPhish belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -rf /opt/camphish; " +
                "echo '>> CamPhish dihapus'; exec bash --login -i",
            official = false
        ),
        pyTool(
            "spectra", "Spectra",
            "Lokasi smartphone akurat via social engineering (fork Seeker, edukasi) · HANYA sistem sendiri/berizin",
            "spectra", main = "spectra.py", bin = "spectra", branch = "master",
            official = false, aptExtra = "php-cli"
        )
    )
}
