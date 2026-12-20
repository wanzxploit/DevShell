package id.kalinative.app

import id.kalinative.app.PluginRegistry.Plugin

/** v1.61 — agent AI CLI tambahan (permintaan user): semua terverifikasi jalan
 *  di Kali arm64 rootless (proot glibc):
 *   • claude-code & codex & qwen-code: installer STANDALONE resmi (tanpa Node)
 *   • gemini-cli: npm (Node 20+ dipasang otomatis saat PASANG)
 *   • crush: repo apt resmi Charm (Debian — Kali kompatibel)
 *   • aider: installer resmi Python (aider-install)
 *  Kunci OpenRouter bisa dipakai di dalam opencode/crush/aider (provider). */
internal object PluginPack {

    private const val RAW = "https://raw.githubusercontent.com/"

    val claude = Plugin(
        "claude", "claude-code",
        "Agent AI coding Anthropic — installer resmi (binary native, TANPA Node). Login via URL di layar",
        emptyList(), listOf("root/.local/bin/claude", "usr/local/bin/claude"),
        "https://code.claude.com/docs",
        icon = "tool_claude", readmeAsset = "readme-claude.md",
        readmeBase = RAW + "anthropics/claude-code/main/",
        installCmd =
            "curl -fsSL https://claude.ai/install.sh | bash && " +
            "echo '>> claude terpasang di ~/.local/bin — jalankan: claude' && " +
            "/root/.local/bin/claude --version",
        runCmd =
            "if command -v claude >/dev/null 2>&1; then exec claude; fi; " +
            "echo '>> claude-code belum terpasang — tekan PASANG dulu'; " +
            "exec bash --login -i",
        uninstallCmd =
            "rm -f /root/.local/bin/claude /usr/local/bin/claude 2>/dev/null; " +
            "rm -rf /root/.local/share/claude /root/.claude/local 2>/dev/null; " +
            "echo '>> claude-code dihapus'; exec bash --login -i")

    val codex = Plugin(
        "codex", "codex",
        "Codex CLI OpenAI — installer standalone resmi (binary musl arm64, TANPA Node). Login ChatGPT/API",
        emptyList(), listOf("root/.local/bin/codex", "usr/local/bin/codex"),
        "https://github.com/openai/codex",
        icon = "tool_codex", readmeAsset = "readme-codex.md",
        readmeBase = RAW + "openai/codex/main/",
        installCmd =
            "curl -fsSL https://chatgpt.com/codex/install.sh | sh && " +
            "echo '>> codex terpasang di ~/.local/bin — jalankan: codex' && " +
            "/root/.local/bin/codex --version",
        runCmd =
            "if command -v codex >/dev/null 2>&1; then exec codex; fi; " +
            "echo '>> codex belum terpasang — tekan PASANG dulu'; " +
            "exec bash --login -i",
        uninstallCmd =
            "rm -f /root/.local/bin/codex /usr/local/bin/codex 2>/dev/null; " +
            "rm -rf /root/.codex 2>/dev/null; " +
            "echo '>> codex dihapus'; exec bash --login -i")

    val gemini = Plugin(
        "gemini", "gemini-cli",
        "Gemini CLI Google — gratis dgn akun Google. Butuh Node.js 20+ (dipasang otomatis saat PASANG)",
        emptyList(), listOf("usr/bin/gemini", "usr/local/bin/gemini"),
        "https://github.com/google-gemini/gemini-cli",
        icon = "tool_gemini", readmeAsset = "readme-gemini.md",
        readmeBase = RAW + "google-gemini/gemini-cli/main/",
        installCmd =
            "apt-get install -y nodejs npm >/dev/null 2>&1 && " +
            "npm install -g @google/gemini-cli && " +
            "echo '>> gemini terpasang — jalankan: gemini' && gemini --version",
        runCmd =
            "if command -v gemini >/dev/null 2>&1; then exec gemini; fi; " +
            "echo '>> gemini-cli belum terpasang — tekan PASANG dulu'; " +
            "exec bash --login -i",
        uninstallCmd =
            "npm uninstall -g @google/gemini-cli 2>/dev/null; " +
            "echo '>> gemini-cli dihapus (Node.js dibiarkan — plugin lain memakainya)'; " +
            "exec bash --login -i")

    val qwen = Plugin(
        "qwen", "qwen-code",
        "Qwen Code Alibaba — agent AI open-source; installer standalone (Node runtime dibawa ikut)",
        emptyList(), listOf("root/.local/bin/qwen"),
        "https://github.com/QwenLM/qwen-code",
        icon = "tool_qwen", readmeAsset = "readme-qwen.md",
        readmeBase = RAW + "QwenLM/qwen-code/main/",
        installCmd =
            "curl -fsSL https://qwen-code-assets.oss-cn-hangzhou.aliyuncs.com/installation/install-qwen-standalone.sh | bash || " +
            "(apt-get install -y nodejs npm >/dev/null 2>&1 && npm install -g @qwen-code/qwen-code); " +
            "echo '>> qwen terpasang — jalankan: qwen'; /root/.local/bin/qwen --version 2>/dev/null || qwen --version",
        runCmd =
            "if command -v qwen >/dev/null 2>&1; then exec qwen; fi; " +
            "echo '>> qwen-code belum terpasang — tekan PASANG dulu'; " +
            "exec bash --login -i",
        uninstallCmd =
            "rm -f /root/.local/bin/qwen 2>/dev/null; rm -rf /root/.qwen 2>/dev/null; " +
            "npm uninstall -g @qwen-code/qwen-code 2>/dev/null; " +
            "echo '>> qwen-code dihapus'; exec bash --login -i")

    val crush = Plugin(
        "crush", "crush",
        "Crush (Charm) — agent AI multi-model; kunci OpenRouter/OpenAI/Anthropic dipakai langsung",
        listOf("crush"), listOf("usr/bin/crush"),
        "https://github.com/charmbracelet/crush",
        readmeAsset = "readme-crush.md",
        readmeBase = RAW + "charmbracelet/crush/main/",
        installCmd =
            "mkdir -p /etc/apt/keyrings && " +
            "curl -fsSL https://repo.charm.sh/apt/gpg.key | gpg --dearmor -o /etc/apt/keyrings/charm.gpg && " +
            "echo 'deb [signed-by=/etc/apt/keyrings/charm.gpg] https://repo.charm.sh/apt/ * *' > /etc/apt/sources.list.d/charm.list && " +
            "apt-get update -qq && apt-get install -y crush && " +
            "echo '>> crush terpasang — jalankan: crush' && crush --version",
        runCmd =
            "if command -v crush >/dev/null 2>&1; then exec crush; fi; " +
            "echo '>> crush belum terpasang — tekan PASANG dulu'; " +
            "exec bash --login -i")

    val aider = Plugin(
        "aider", "aider",
        "Aider — AI pair programming di terminal (Python); kunci OpenRouter didukung resmi",
        emptyList(), listOf("root/.local/bin/aider"),
        "https://aider.chat",
        readmeAsset = "readme-aider.md",
        readmeBase = RAW + "Aider-AI/aider/main/",
        installCmd =
            "apt-get install -y python3-pip python3-venv >/dev/null 2>&1; " +
            "python3 -m pip install --break-system-packages -q aider-install && aider-install && " +
            "echo '>> aider terpasang di ~/.local/bin — jalankan: aider'",
        runCmd =
            "if command -v aider >/dev/null 2>&1; then exec aider; fi; " +
            "echo '>> aider belum terpasang — tekan PASANG dulu'; " +
            "exec bash --login -i",
        uninstallCmd =
            "python3 -m pip uninstall -y --break-system-packages aider-install aider-chat 2>/dev/null; " +
            "uv tool uninstall aider-chat 2>/dev/null; rm -f /root/.local/bin/aider; " +
            "echo '>> aider dihapus'; exec bash --login -i")

    val all: List<Plugin> = listOf(claude, codex, gemini, qwen, crush, aider)
}
