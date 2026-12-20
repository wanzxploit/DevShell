package id.kalinative.app

import android.content.Context
import android.graphics.Typeface
import com.termux.terminal.TerminalColors
import java.util.Properties

/** Pusat tema DevShell: tema warna (Gogh, MIT), font (OFL), prompt, tool info sistem.
    Semua file asli dari proyek upstream — kredit ada di tab LISENSI. */
object ThemeStore {

    // ── tema warna: dibaca dinamis dari assets/themes/colors (91 tema) ──
    private var themeCache: List<Pair<String, String>>? = null

    fun colorThemes(ctx: Context): List<Pair<String, String>> {
        themeCache?.let { return it }
        val l = mutableListOf("kali" to "Kali Default")
        try {
            ctx.assets.list("themes/colors")!!
                .filter { it != "kali.properties" && it.endsWith(".properties") }
                .map { it.removeSuffix(".properties") }
                .sorted()
                .forEach { id ->
                    val label = try {
                        ctx.assets.open("themes/colors/$id.properties")
                            .bufferedReader().use { r ->
                                r.readLine()?.removePrefix("# Tema: ")?.trim()?.ifEmpty { null } ?: id
                            }
                    } catch (_: Throwable) { id }
                    l.add(id to label)
                }
        } catch (_: Throwable) {}
        themeCache = l
        return l
    }

    fun themeLabel(ctx: Context, id: String): String =
        colorThemes(ctx).firstOrNull { it.first == id }?.second ?: "Kali Default"

    // ── font: id → (label, file asset, kredit) ──
    data class FontDef(val id: String, val label: String, val file: String?,
                       val credit: String)
    val fonts = listOf(
        FontDef("mono", "Mono Sistem (bawaan)", null, "bawaan Android"),
        FontDef("jetbrains", "JetBrains Mono", "JetBrainsMono-Regular.ttf",
            "JetBrains — OFL 1.1 — github.com/JetBrains/JetBrainsMono"),
        FontDef("fira", "Fira Code", "FiraCode-Regular.ttf",
            "Nikita Prokopov — OFL 1.1 — github.com/tonsky/FiraCode"),
        FontDef("hack", "Hack", "Hack-Regular.ttf",
            "Source Foundry — OFL 1.1 — github.com/source-foundry/Hack"),
        FontDef("robotomono", "Roboto Mono", "RobotoMono-Regular.ttf",
            "Christian Robertson — OFL 1.1 — github.com/googlefonts/RobotoMono"),
        FontDef("meslo", "MesloLGS NF (powerline)", "MesloLGSNF-Regular.ttf",
            "Román González dsb — OFL 1.1 — github.com/romkatv/powerlevel10k-media"),
        FontDef("sourcecodepro", "Source Code Pro", "SourceCodePro-Regular.ttf",
            "Adobe — OFL 1.1 — github.com/adobe-fonts/source-code-pro"),
        FontDef("spacemono", "Space Mono", "SpaceMono-Regular.ttf",
            "Colophon Foundry — OFL 1.1 — fonts.google.com/specimen/Space+Mono"),
        FontDef("inconsolata", "Inconsolata", "Inconsolata-Regular.ttf",
            "Raph Levien — OFL 1.1 — github.com/googlefonts/inconsolata"),
        FontDef("ibmplexmono", "IBM Plex Mono", "IBMPlexMono-Regular.ttf",
            "IBM — OFL 1.1 — github.com/IBM/plex"),
        FontDef("dejavu", "DejaVu Sans Mono (font default Kali)", "DejaVuSansMono.ttf",
            "DejaVu — Bitstream Vera License — github.com/dejavu-fonts"),
        FontDef("ptmono", "PT Mono", "PTMono-Regular.ttf",
            "ParaType — OFL 1.1 — fonts.google.com/specimen/PT+Mono"),
        FontDef("anonymouspro", "Anonymous Pro", "AnonymousPro-Regular.ttf",
            "Mark Simonson — OFL 1.1 — fonts.google.com/specimen/Anonymous+Pro"),
        FontDef("cousine", "Cousine", "Cousine-Regular.ttf",
            "Steve Matteson — OFL 1.1 — fonts.google.com/specimen/Cousine"),
        FontDef("firamono", "Fira Mono", "FiraMono-Regular.ttf",
            "Mozilla — OFL 1.1 — github.com/mozilla/Fira"),
        FontDef("notosansmono", "Noto Sans Mono", "NotoSansMono-Regular.ttf",
            "Google — OFL 1.1 — github.com/notofonts/mono"),
        FontDef("overpassmono", "Overpass Mono", "OverpassMono-Regular.ttf",
            "Steve Matteson — OFL 1.1 — github.com/RedHatOfficial/Overpass"))

    // ── tema prompt: id → (label, sub, sampel preview) ──
    data class PromptDef(val id: String, val label: String, val sub: String,
                         val sample: List<Pair<Int, String>>) // (warna, teks)
    private fun C(v: Long): Int = v.toInt()
    val prompts = listOf(
        PromptDef("default", "Kali Default", "prompt asli Kali — tidak diubah", listOf(
            C(0xFF63B3FF) to "┌──(", C(0xFFFF5555) to "root㉿localhost",
            C(0xFF63B3FF) to ")-[", C(0xFFFFFFFF) to "~", C(0xFF63B3FF) to "]\n",
            C(0xFF63B3FF) to "└─", C(0xFFFF5555) to "# neofetch")),
        PromptDef("twoline", "Two-Line", "gaya robbyrussell (oh-my-zsh)", listOf(
            C(0xFF2BD96B) to "root@localhost ", C(0xFF5FA8D3) to "~/kali", C(0xFF2BD96B) to "\n➜ ")),
        PromptDef("minimal", "Minimal", "satu panah saja", listOf(
            C(0xFF39C5CF) to "❯ ")),
        PromptDef("power", "Powerline", "segmen blok warna", listOf(
            C(0xFFE5E5E5) to " root@localhost ", C(0xFFE5E5E5) to " ~ ", C(0xFF9AA0A6) to " $ ")),
        PromptDef("matrix", "Matrix", "hijau penuh + jam", listOf(
            C(0xFF2BD96B) to "[12:00:00] root@localhost:~$ ")),
        PromptDef("bureau", "Bureau", "gaya bureau — ringkas satu baris", listOf(
            C(0xFF2BD96B) to "root@localhost ", C(0xFF5FA8D3) to "~/kali", C(0xFFE5E5E5) to " $ ")),
        PromptDef("clean", "Clean", "teal bersih", listOf(
            C(0xFF39C5CF) to "root@localhost ~ ", C(0xFFE5E5E5) to "$ ")),
        PromptDef("arrow", "Arrow", "panah kuning — gaya oh-my-zsh arrow", listOf(
            C(0xFFF1FA8C) to "➜ ", C(0xFF2BD96B) to "~/kali ", C(0xFFE5E5E5) to "$ ")),
        PromptDef("bira", "Bira", "dua panah biru", listOf(
            C(0xFF5FA8D3) to "~/kali ", C(0xFF2BD96B) to "❯❯ ")),
        PromptDef("danger", "Danger", "merah tegas (gaya root)", listOf(
            C(0xFFFF5555) to "root@localhost:~$ ")),
        PromptDef("hour", "Hour", "jam abu + path biru", listOf(
            C(0xFF9AA0A6) to "[12:00:00] ", C(0xFF5FA8D3) to "~/kali ", C(0xFFE5E5E5) to "$ ")),
        PromptDef("retro", "Retro", "kuning + hijau klasik", listOf(
            C(0xFFF1FA8C) to "localhost", C(0xFFE5E5E5) to ":", C(0xFF2BD96B) to "~", C(0xFFE5E5E5) to "$ ")),
        PromptDef("cyber", "Cyber", "jam sian + magenta", listOf(
            C(0xFF39C5CF) to "⟨12:00⟩ ", C(0xFFFF79C6) to "~/kali ", C(0xFF2BD96B) to "❯")),
        PromptDef("blocks", "Blocks", "segmen gelap merah-abu", listOf(
            C(0xFFFF5555) to " root ", C(0xFF9AA0A6) to " ~/kali ", C(0xFFE5E5E5) to " $ ")))

    // ── tool info sistem (fetch): semuanya tool ASLI, dipilih user ──
    // art: naga Kali ASLI — diambil dari script neofetch (colors 4 8)
    val KALI_ART = """..............
            ..,;:ccc,.
          ......''';lxO.
.....''''..........,:ld;
           .';;;:::;,,.x,
      ..'''.            0Xxoc:,.  ...
  ....                ,ONkc;,;cokOdc',.
 .                   OMo           ':ddo.
                    dMc               :OO;
                    0M.                 .:o.
                    ;Wd
                     ;XO,
                       ,d0Odlc;,..
                           ..',;:cdOOd::,.
                                    .:d;.':;.
                                       'd,  .'
                                         ;l   ..
                                          .o
                                            c
                                            .'
                                             ."""

    /** art Tux — ASLI pfetch (distro tanpa art khusus; Kali tampil penguin ini) */
    val TUX_ART = """    ___
   (.. |
   (<> |
  / __  \
 ( /  \ /|
_/\ __)/_)
\/-____\/"""

    /** art swirl Debian — PERSIS output macchina (theme default; putih 38;5;15) */
    val SWIRL_ART = """        a8888b.
       d888888b.
       8P"YP"Y88
       8|o||o|88
       8'    .88
       8`._.' Y8.
      d/      `8b.
     dP        Y8b.
    d8:       ::88b.
   d8"         'Y88b
  :8P           :888
   8a.         _a88P
 ._/"Yaa     .| 88P|
 \    YP"    `|     `.
 /     \.___.d|    .'
 `--..__)     `._.'"""

    data class FetchTool(val id: String, val label: String, val sub: String,
                         val art: String?,        // "dragon" | "sf" | "swirl" | "tux" | "rainbow" | null
                         val lines: List<Pair<Int, String>>) // info di samping art
    val fetchTools = listOf(
        FetchTool("neofetch", "Neofetch",
            "bawaan DevShell — sudah terpasang", "dragon", listOf(
            C(0xFF2BD96B) to "root@localhost", C(0xFFE5E5E5) to "\n", C(0xFFE5E5E5) to
                "OS: Kali GNU/Linux Rolling\nKernel: 6.12.0\nUptime: 2 jam\nPackages: 512 (dpkg)\nShell: bash 5.2\nTerminal: DevShell\nCPU: (8) @ 2.4GHz\nMemory: 812MiB / 7942MiB")),
        FetchTool("fastfetch", "Fastfetch",
            "paling cepat — SUDAH DI-BUNDLE, tanpa unduh", "dragon", listOf(
            C(0xFF2BD96B) to "root@localhost", C(0xFFE5E5E5) to "\n", C(0xFFE5E5E5) to
                "OS: Kali GNU/Linux Rolling aarch64\nKernel: 6.12.0\nUptime: 2 hours\nPackages: 512 (dpkg)\nShell: bash 5.2\nMemory: 812 MiB / 7942 MiB")),
        FetchTool("hyfetch", "HyFetch",
            "warna neon — SUDAH DI-BUNDLE (via python3 rootfs)", "rainbow", listOf(
            C(0xFFFF79C6) to "root@localhost", C(0xFFE5E5E5) to "\n", C(0xFF39C5CF) to
                "OS: Kali GNU/Linux Rolling\nKernel: 6.12.0\nUptime: 2 hours\nPackages: 512\nShell: bash 5.2")),
        FetchTool("screenfetch", "Screenfetch",
            "klasik veteran — SUDAH DI-BUNDLE, tanpa unduh", "sf", listOf(
            C(0xFFE5E5E5) to "root@localhost\n",
            C(0xFFE5E5E5) to "OS: ", C(0xFFB2B2B2) to "kali\n",
            C(0xFFE5E5E5) to "Kernel: ", C(0xFFB2B2B2) to "aarch64 Linux 6.12\n",
            C(0xFFE5E5E5) to "Uptime: ", C(0xFFB2B2B2) to "2 jam\n",
            C(0xFFE5E5E5) to "Packages: ", C(0xFFB2B2B2) to "694 (dpkg)\n",
            C(0xFFE5E5E5) to "Shell: ", C(0xFFB2B2B2) to "bash 5.2\n",
            C(0xFFE5E5E5) to "Disk: ", C(0xFFB2B2B2) to "12G / 40G\n",
            C(0xFFE5E5E5) to "CPU: ", C(0xFFB2B2B2) to "8x\n",
            C(0xFFE5E5E5) to "RAM: ", C(0xFFB2B2B2) to "812MiB / 7942MiB")),
        FetchTool("macchina", "Macchina",
            "Rust ringkas — SUDAH DI-BUNDLE, tanpa unduh", "mach", listOf(
            C(0xFF5FA8D3) to "Distro", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "Kali GNU/Linux 2026.3\n",
            C(0xFF5FA8D3) to "Packages", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "694 (dpkg)\n",
            C(0xFF5FA8D3) to "Shell", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "bash\n",
            C(0xFF5FA8D3) to "Terminal", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "DevShell\n",
            C(0xFF5FA8D3) to "Uptime", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "8d 3h 18m\n",
            C(0xFF5FA8D3) to "CPU", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to " (8)\n",
            C(0xFF5FA8D3) to "CPU Load", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "12%\n",
            C(0xFF5FA8D3) to "Memory", C(0xFFF1FA8C) to " - ", C(0xFFE5E5E5) to "3.0 GB / 7.9 GB")),
        FetchTool("pfetch", "Pfetch",
            "script mini super cepat — SUDAH DI-BUNDLE", "tux", listOf(
            C(0xFF2BD96B) to "root@localhost", C(0xFFE5E5E5) to "\n", C(0xFFE5E5E5) to
                "os     Kali GNU/Linux\nkernel 6.12.0\nshell  bash")))

    // ── parse & apply ──

    data class ColorTheme(val bg: Int, val fg: Int, val cursor: Int, val ansi: IntArray, val raw: Properties)

    /** muat file properties tema (asli format Termux) */
    fun loadColorTheme(ctx: Context, id: String): ColorTheme? = try {
        val p = Properties()
        ctx.assets.open("themes/colors/$id.properties").use { p.load(it) }
        fun c(k: String) = android.graphics.Color.parseColor(p.getProperty(k, "#000000"))
        val ansi = IntArray(16) { c("color$it") }
        ColorTheme(c("background"), c("foreground"), c("cursor"), ansi, p)
    } catch (_: Throwable) { null }

    /** pasang tema warna: palet default mesin terminal diganti, sesi hidup ikut berubah */
    fun applyColorTheme(ctx: Context, id: String) {
        val t = loadColorTheme(ctx, id) ?: return
        TerminalColors.COLOR_SCHEME.updateWith(t.raw)
        // sesi yang jalan: salin default baru ke palet aktif, lalu gambar ulang
        for (s in RootfsState.liveSessions) {
            try { s.emulator?.mColors?.reset() } catch (_: Throwable) {}
        }
    }

    fun typeface(ctx: Context, fontId: String): Typeface {
        val f = fonts.firstOrNull { it.id == fontId } ?: fonts[0]
        if (f.file == null) return Typeface.MONOSPACE
        return try { Typeface.createFromAsset(ctx.assets, "fonts/" + f.file) }
        catch (_: Throwable) { Typeface.MONOSPACE }
    }
}
