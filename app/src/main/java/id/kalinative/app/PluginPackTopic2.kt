package id.kalinative.app

import id.kalinative.app.PluginRegistry.Plugin


/** code104: batch ke-2 dari github topics/kali-linux (stars>=150,
 *  tidak archived, jalan rootless, entry terdeteksi dari struktur repo).
 *  Semua official=false (tidak ada yang >=5000 bintang di batch ini). */
internal object Topic2Pack {

    private const val RAW = "https://raw.githubusercontent.com/"

    private fun pyTool(
        id: String, name: String, desc: String, owner: String, repo: String,
        main: String, bin: String = id, branch: String = "main"
    ): Plugin = Plugin(
        id, name, desc,
        emptyList(), listOf("usr/local/bin/$bin"),
        "https://github.com/$owner/$repo",
        readmeBase = RAW + "$owner/$repo/$branch/",
        installCmd =
            "apt-get install -y python3 python3-pip git >/dev/null 2>&1; " +
            "rm -rf /opt/$id; git clone --depth 1 https://github.com/$owner/$repo.git /opt/$id; " +
            "cd /opt/$id && (if [ -f requirements.txt ]; then python3 -m pip install --break-system-packages -q -r requirements.txt; elif [ -f requirments.txt ]; then python3 -m pip install --break-system-packages -q -r requirments.txt; elif [ -f setup.py ]; then python3 -m pip install --break-system-packages -q .; fi) >/dev/null 2>&1 || true; " +
            "printf '#!/bin/sh\\nexec python3 /opt/$id/$main \\\"\\\$@\\\"\\n' > /usr/local/bin/$bin && chmod +x /usr/local/bin/$bin; " +
            "echo '>> $name terpasang — menjalankan $bin...'; if command -v $bin >/dev/null 2>&1; then exec $bin; fi; exec bash --login -i",
        runCmd =
            "if command -v $bin >/dev/null 2>&1; then exec $bin; fi; " +
            "echo '>> $name belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "rm -f /usr/local/bin/$bin; rm -rf /opt/$id; " +
            "echo '>> $name dihapus'; exec bash --login -i",
        official = false
    )

    private fun shTool(
        id: String, name: String, desc: String, owner: String, repo: String,
        script: String, bin: String = id, branch: String = "main"
    ): Plugin = Plugin(
        id, name, desc,
        emptyList(), listOf("usr/local/bin/$bin"),
        "https://github.com/$owner/$repo",
        readmeBase = RAW + "$owner/$repo/$branch/",
        installCmd =
            "apt-get install -y git curl python3 >/dev/null 2>&1; " +
            "rm -rf /opt/$id; git clone --depth 1 https://github.com/$owner/$repo.git /opt/$id; " +
            "printf '#!/bin/sh\\nexec bash /opt/$id/$script \\\"\\\$@\\\"\\n' > /usr/local/bin/$bin && chmod +x /usr/local/bin/$bin; " +
            "echo '>> $name terpasang — menjalankan $bin...'; if command -v $bin >/dev/null 2>&1; then exec $bin; fi; exec bash --login -i",
        runCmd =
            "if command -v $bin >/dev/null 2>&1; then exec $bin; fi; " +
            "echo '>> $name belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "rm -f /usr/local/bin/$bin; rm -rf /opt/$id; " +
            "echo '>> $name dihapus'; exec bash --login -i",
        official = false
    )

    val all: List<Plugin> = listOf(
        shTool("instahack", "instahack", "instahack is a bash & python based script to test passwords (Instagram) · HANYA sistem sendiri/berizin", "evildevill", "instahack", script = "instahack.sh", branch = "main"),
        pyTool("impulse", "Impulse", "Impulse denial-of-service toolkit (Python) · HANYA sistem sendiri/berizin", "LimerBoy", "Impulse", main = "impulse.py", branch = "master"),
        pyTool("webkiller", "webkiller", "Agentic recon & exploitation engine for bug bounty & pentest · HANYA sistem sendiri/berizin", "ultrasecurity", "webkiller", main = "webkiller.py", branch = "main"),
        pyTool("humble", "humble", "Analisis HTTP headers yang cepat & aman (Python)", "rfc-st", "humble", main = "humble.py", branch = "master"),
        pyTool("badkarma", "badKarma", "Toolkit reconnaissance jaringan (Python)", "r3vn", "badKarma", main = "badkarma.py", branch = "master"),
        pyTool("dorkscanner", "dorkScanner", "Google dork scanner: scrape mesin pencari dgn dork (Python)", "madhavmehndiratta", "dorkScanner", main = "dorkScanner.py", branch = "master"),
        pyTool("firefly", "FireFly", "Phone number lookup — provider & info nomor (Python)", "Lexxrt", "FireFly", main = "FireFly.py", branch = "main"),
        pyTool("cyber-sploit", "Cyber-Sploit", "Framework pentest modular ala metasploit (Python) · HANYA sistem sendiri/berizin", "Cyber-Dioxide", "Cyber-Sploit", main = "Cyber-Sploit.py", branch = "master"),
        pyTool("l0p4-toolkit", "L0p4-Toolkit", "Toolset hacking serbaguna (Python) · HANYA sistem sendiri/berizin", "HaxL0p4", "L0p4-Toolkit", main = "main.py", branch = "main"),
        pyTool("symbiote", "symbiote", "Akses kamera depan/belakang target via link (Python) · HANYA sistem sendiri/berizin", "hasanfirnas", "symbiote", main = "symbiote.py", branch = "master"),
        pyTool("cyberphish", "CyberPhish", "Phishing tool kustom lengkap utk edukasi (Python) · HANYA sistem sendiri/berizin", "Cyber-Dioxide", "CyberPhish", main = "CyberPhish.py", branch = "master"),
        shTool("xinsta-brute", "xinsta_brute", "Instagram bruteforce super cepat (Shell) · HANYA sistem sendiri/berizin", "hackerxphantom", "xinsta_brute", script = "xinsta_brute.sh", branch = "Master"),
        shTool("venom-instagram-bruteforce", "venom-instagram-bruteforce", "Instagram bruteforce 10 juta password (Shell) · HANYA sistem sendiri/berizin", "krishealty", "venom-instagram-bruteforce", script = "main.sh", branch = "main"),
        pyTool("fbhacker", "fbhacker", "Facebook bruteforce utk edukasi (Python) · HANYA sistem sendiri/berizin", "thantzinoo-dev", "fbhacker", main = "fbbrute.py", branch = "master"),
        pyTool("gmail-hack-py", "gmail-hack.py", "Gmail bruteforce utk edukasi (Python) · HANYA sistem sendiri/berizin", "akashblackhat", "gmail-hack.py", main = "gmail-hack.py", branch = "main"),
        pyTool("hyprpulse", "hyprPulse-", "Brute force banyak akun sekaligus (Python) · HANYA sistem sendiri/berizin", "Bitwise-01", "hyprPulse-", main = "pulsar.py", branch = "master"),
        shTool("shark", "shark", "Phishing next-gen dgn delay rendah (Shell) · HANYA sistem sendiri/berizin", "Bhaviktutorials", "shark", script = "shark"),
        shTool("websift", "WebSift", "OSINT scraping: ekstrak email & info dari website (Shell)", "s-r-e-e-r-a-j", "WebSift", script = "WebSift/websift.sh"),
        shTool("onex", "onex", "Hacking tool installer & package manager (Shell)", "jackind424", "onex", script = "onex"),
        shTool("brutegram", "Brutegram", "Platform multi-bruteforce Instagram (bash) · HANYA sistem sendiri/berizin", "Err0r-ICA", "Brutegram", script = "Brutegram/Brutegram"),
        Plugin(
            "goshs", "goshs",
            "File server single-binary utk red teamer (HTTP/WebDAV) — rilis resmi arm64",
            emptyList(), listOf("usr/local/bin/goshs"),
            "https://github.com/goshs-labs/goshs",
            readmeBase = RAW + "goshs-labs/goshs/main/",
            installCmd =
                "curl -fsSL https://github.com/goshs-labs/goshs/releases/latest/download/goshs_v2.1.9_linux_arm64.tar.gz -o /tmp/goshs.tgz && " +
                "tar -xzf /tmp/goshs.tgz -C /usr/local/bin goshs && rm -f /tmp/goshs.tgz && chmod +x /usr/local/bin/goshs && " +
                "echo '>> goshs terpasang — menjalankan...'; exec goshs",
            runCmd =
                "if command -v goshs >/dev/null 2>&1; then exec goshs; fi; " +
                "echo '>> goshs belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -f /usr/local/bin/goshs; " +
                "echo '>> goshs dihapus'; exec bash --login -i",
            official = false
        )
    )
}
