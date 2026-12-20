package id.kalinative.app

import id.kalinative.app.PluginRegistry.Plugin

/** code103: tools pilihan dari github.com/topics/kali-linux (sorted stars,
 *  disaring: jalan rootless di proot, belum ada di registry, bukan list/
 *  ebook/kernel-only). Badge verified HANYA utk yang populer banget
 *  (hexstrike-ai 15,5k★) — sisanya official=false. */
internal object TopicPack {

    private const val RAW = "https://raw.githubusercontent.com/"

    private fun pyTool(
        id: String, name: String, desc: String, owner: String, repo: String,
        main: String = "main.py", bin: String = id, branch: String = "main",
        aptExtra: String = ""
    ): Plugin = Plugin(
        id, name, desc,
        emptyList(), listOf("usr/local/bin/$bin"),
        "https://github.com/$owner/$repo",
        readmeBase = RAW + "$owner/$repo/$branch/",
        installCmd =
            "apt-get install -y python3 python3-pip git $aptExtra >/dev/null 2>&1; " +
            "rm -rf /opt/$id; git clone --depth 1 https://github.com/$owner/$repo.git /opt/$id; " +
            "cd /opt/$id && (if [ -f requirements.txt ]; then python3 -m pip install --break-system-packages -q -r requirements.txt; elif [ -f setup.py ]; then python3 -m pip install --break-system-packages -q .; fi) >/dev/null 2>&1 || true; " +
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

    val hexstrike = Plugin(
        "hexstrike-ai", "HexStrike AI",
        "Server MCP pentest utk agen AI: 150+ tool keamanan via HTTP 8888 · HANYA sistem sendiri/berizin",
        emptyList(), listOf("opt/hexstrike-ai/hexstrike_server.py"),
        "https://github.com/0x4m4/hexstrike-ai",
        readmeBase = RAW + "0x4m4/hexstrike-ai/main/",
        installCmd =
            "apt-get install -y python3 python3-pip git >/dev/null 2>&1; " +
            "rm -rf /opt/hexstrike-ai; git clone --depth 1 https://github.com/0x4m4/hexstrike-ai.git /opt/hexstrike-ai; " +
            "cd /opt/hexstrike-ai && python3 -m pip install --break-system-packages -q -r requirements.txt; " +
            "echo '>> HexStrike — menjalankan server :8888...'; exec python3 /opt/hexstrike-ai/hexstrike_server.py",
        runCmd =
            "if [ -f /opt/hexstrike-ai/hexstrike_server.py ]; then echo '>> HexStrike di http://127.0.0.1:8888 — HANYA sistem sendiri/berizin'; exec python3 /opt/hexstrike-ai/hexstrike_server.py; fi; " +
            "echo '>> HexStrike belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "rm -rf /opt/hexstrike-ai; " +
            "echo '>> HexStrike dihapus'; exec bash --login -i",
        official = true    // 15,5k★ — populer banget, badge dibenarkan
    )

    val reconnoitre = Plugin(
        "reconnoitre", "Reconnoitre",
        "Reconnoitre: info gathering & service enumeration multithread (Python)",
        emptyList(), listOf("usr/local/bin/reconnoitre"),
        "https://github.com/codingo/Reconnoitre",
        readmeBase = RAW + "codingo/Reconnoitre/main/",
        installCmd =
            "apt-get install -y python3 python3-pip git >/dev/null 2>&1; " +
            "rm -rf /opt/reconnoitre; git clone --depth 1 https://github.com/codingo/Reconnoitre.git /opt/reconnoitre; " +
            "cd /opt/reconnoitre && python3 -m pip install --break-system-packages -q .; " +
            "echo '>> Reconnoitre terpasang — menjalankan...'; if command -v reconnoitre >/dev/null 2>&1; then exec reconnoitre; fi; exec bash --login -i",
        runCmd =
            "if command -v reconnoitre >/dev/null 2>&1; then exec reconnoitre; fi; " +
            "echo '>> Reconnoitre belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "python3 -m pip uninstall -y --break-system-packages reconnoitre >/dev/null 2>&1; rm -rf /opt/reconnoitre; " +
            "echo '>> Reconnoitre dihapus'; exec bash --login -i",
        official = false
    )

    val oneLin3r = Plugin(
        "one-lin3r", "One-Lin3r",
        "Database one-liners pentest: reverse shell, privilege escalation, web attack (Python/PyPI)",
        emptyList(), listOf("usr/local/bin/one-lin3r"),
        "https://github.com/D4Vinci/One-Lin3r",
        readmeBase = RAW + "D4Vinci/One-Lin3r/main/",
        installCmd =
            "apt-get install -y python3 python3-pip >/dev/null 2>&1; " +
            "python3 -m pip install --break-system-packages -q one-lin3r; " +
            "echo '>> One-Lin3r terpasang — menjalankan...'; if command -v one-lin3r >/dev/null 2>&1; then exec one-lin3r; fi; exec bash --login -i",
        runCmd =
            "if command -v one-lin3r >/dev/null 2>&1; then exec one-lin3r; fi; " +
            "echo '>> One-Lin3r belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
        uninstallCmd =
            "python3 -m pip uninstall -y --break-system-packages one-lin3r >/dev/null 2>&1; " +
            "echo '>> One-Lin3r dihapus'; exec bash --login -i",
        official = false
    )

    val all: List<Plugin> = listOf(
        hexstrike,
        pyTool(
            "mr-holmes", "Mr.Holmes",
            "OSINT lengkap: username, email, domain, foto (Python)",
            "Lucksi", "Mr.Holmes", main = "MrHolmes.py"
        ),
        pyTool(
            "sudomy", "Sudomy",
            "Enumerasi subdomain pasif + analisis recon otomatis (Python)",
            "screetsec", "Sudomy", main = "sudomy"
        ),
        reconnoitre,
        pyTool(
            "rapidscan", "RapidScan",
            "Scanner web multi-tool: rantai nmap/wafw00f/sslyze/nikto otomatis · HANYA sistem sendiri/berizin",
            "skavngr", "rapidscan"
        ),
        Plugin(
            "sandmap", "sandmap",
            "Nmap dgn tampilan web + 31 modul (wrapper NSE — butuh nmap terpasang)",
            emptyList(), listOf("usr/local/bin/sandmap"),
            "https://github.com/trimstray/sandmap",
            readmeBase = RAW + "trimstray/sandmap/master/",
            installCmd =
                "apt-get install -y git nmap >/dev/null 2>&1; " +
                "rm -rf /opt/sandmap; git clone --recursive --depth 1 https://github.com/trimstray/sandmap.git /opt/sandmap; " +
                "printf '#!/bin/sh\\nexec bash /opt/sandmap/bin/sandmap \\\"\\\$@\\\"\\n' > /usr/local/bin/sandmap && chmod +x /usr/local/bin/sandmap; " +
                "echo '>> sandmap terpasang — menjalankan...'; if command -v sandmap >/dev/null 2>&1; then exec sandmap; fi; exec bash --login -i",
            runCmd =
                "if command -v sandmap >/dev/null 2>&1; then exec sandmap; fi; " +
                "echo '>> sandmap belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -f /usr/local/bin/sandmap; rm -rf /opt/sandmap; " +
                "echo '>> sandmap dihapus'; exec bash --login -i",
            official = false
        ),
        oneLin3r,
        Plugin(
            "username-anarchy", "username-anarchy",
            "Generator username dari nama asli utk OSINT (Ruby)",
            emptyList(), listOf("usr/local/bin/username-anarchy"),
            "https://github.com/urbanadventurer/username-anarchy",
            readmeBase = RAW + "urbanadventurer/username-anarchy/master/",
            installCmd =
                "apt-get install -y ruby git >/dev/null 2>&1; " +
                "rm -rf /opt/username-anarchy; git clone --depth 1 https://github.com/urbanadventurer/username-anarchy.git /opt/username-anarchy; " +
                "printf '#!/bin/sh\\nexec ruby /opt/username-anarchy/username-anarchy \\\"\\\$@\\\"\\n' > /usr/local/bin/username-anarchy && chmod +x /usr/local/bin/username-anarchy; " +
                "echo '>> username-anarchy terpasang — menjalankan...'; if command -v username-anarchy >/dev/null 2>&1; then exec username-anarchy; fi; exec bash --login -i",
            runCmd =
                "if command -v username-anarchy >/dev/null 2>&1; then exec username-anarchy; fi; " +
                "echo '>> username-anarchy belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -f /usr/local/bin/username-anarchy; rm -rf /opt/username-anarchy; " +
                "echo '>> username-anarchy dihapus'; exec bash --login -i",
            official = false
        ),
        Plugin(
            "adb-toolkit", "ADB-Toolkit",
            "Toolkit ADB: trik Android dari terminal (screenshot, screenrecord, sysdump)",
            emptyList(), listOf("usr/local/bin/adb-toolkit"),
            "https://github.com/ASHWIN990/ADB-Toolkit",
            readmeBase = RAW + "ASHWIN990/ADB-Toolkit/main/",
            installCmd =
                "apt-get install -y git curl adb >/dev/null 2>&1; " +
                "rm -rf /opt/adb-toolkit; git clone --depth 1 https://github.com/ASHWIN990/ADB-Toolkit.git /opt/adb-toolkit; " +
                "printf '#!/bin/sh\\nexec bash /opt/adb-toolkit/ADB-Toolkit.sh \\\"\\\$@\\\"\\n' > /usr/local/bin/adb-toolkit && chmod +x /usr/local/bin/adb-toolkit; " +
                "echo '>> ADB-Toolkit terpasang — menjalankan...'; if command -v adb-toolkit >/dev/null 2>&1; then exec adb-toolkit; fi; exec bash --login -i",
            runCmd =
                "if command -v adb-toolkit >/dev/null 2>&1; then exec adb-toolkit; fi; " +
                "echo '>> ADB-Toolkit belum terpasang — tekan PASANG dulu di tab PLUGIN'; exec bash --login -i",
            uninstallCmd =
                "rm -f /usr/local/bin/adb-toolkit; rm -rf /opt/adb-toolkit; " +
                "echo '>> ADB-Toolkit dihapus'; exec bash --login -i",
            official = false
        )
    )
}
