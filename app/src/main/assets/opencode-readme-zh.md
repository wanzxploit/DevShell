<!-- DevShell：本节专门放在 opencode 原版 README 的上方 -->
## 📱 在 DevShell（Android / proot）上 — 请先阅读这一节

**安装和更新不要在 opencode 内部进行。** 请使用 DevShell 插件页面的按钮：

| 想做什么 | 在 DevShell 中的正确做法 |
|---|---|
| 尚未安装 | 插件页面上的 **安装** 按钮 — 通过 npm 自动安装。成功后状态变为 **已安装**，按钮变为 **运行** |
| 更新到新版本 | 插件页面上的 **更新** 按钮（此期间 opencode 不在运行） |
| 卸载 opencode | 插件页面上的 **卸载** 按钮 |
| 运行 | **运行** 按钮 |

### 为什么不要在 opencode 内部使用 `/update`？

1. **内存**：opencode 本身已占用约 0.5 GB 内存。执行 `/update` 时，它会在
   **自身仍在运行的同时**下载约 200 MB 的二进制文件 → Android 内存不足并
   **强制关闭应用**（这就是"反复闪退"的原因）。
2. **网络**：更新器的下载走的是 GitHub — 这条线路会被 ISP 限速
   （此处 npm 要快得多，约 7 MB/s，而 GitHub 慢很多）。
3. **proot**：更新器启动的每个辅助进程都要付出 37–97 毫秒的
   fork/exec 开销 — 下载 + 校验过程因此变得很吃力。

下方的 *Installation* 一节是 **opencode 面向 PC 的原版 README**
（Linux/macOS 桌面环境使用 curl/brew/npm）。在 DevShell 中，插件页面的
按钮会替您完成所有这些操作。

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
<p align="center">开源的 AI 编程助手。</p>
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

### 安装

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
> 安装前请先移除 0.1.x 及更早的版本。

### 桌面应用（BETA）

OpenCode 也提供桌面应用版本。请从 [opencode.ai/download](https://opencode.ai/download) 下载。

| 平台                  | 下载                               |
| --------------------- | ---------------------------------- |
| macOS（Apple Silicon）| `opencode-desktop-mac-arm64.dmg`   |
| macOS（Intel）        | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`、`.rpm` 或 `.AppImage`      |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### 安装目录

安装脚本会将 OpenCode 安装到 `$HOME/.opencode/bin`。

### 智能体（Agents）

OpenCode 内置两个智能体，您可以使用 `Tab` 键在它们之间切换。

- **build** — 默认智能体，拥有完整权限，适合开发工作
- **plan** — 只读智能体，适合分析和代码探索
  - 默认拒绝编辑文件
  - 运行 bash 命令前会先请求许可
  - 适合探索陌生的代码库或规划改动

此外还包含一个 **general** 子智能体，用于复杂的搜索和多步骤任务。
它在内部使用，也可以在消息中通过 `@general` 来调用。

了解更多关于[智能体](https://opencode.ai/docs/agents)的信息。

### 文档

有关如何配置 OpenCode 的更多信息，请[**前往我们的文档**](https://opencode.ai/docs)。

### 参与贡献

如果您有兴趣为 OpenCode 做贡献，请在提交 pull request 之前阅读我们的[贡献文档](./CONTRIBUTING.md)。

### 基于 OpenCode 构建

如果您正在开发一个与 OpenCode 相关、且名称中包含 "opencode" 的项目，例如 "opencode-dashboard" 或 "opencode-mobile"，请在您的 README 中添加说明，声明该项目并非由 OpenCode 团队构建，也与本团队没有任何隶属关系。

---

**加入我们的社区** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)
