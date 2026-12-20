<!-- DevShell: DevShell 専用セクション。opencode の元の README より上部に配置 -->
## 📱 DevShell (Android / proot) での利用 — まずこちらをお読みください

**インストールと更新は、opencode の中から行わないでください。** DevShell のプラグインボタンを使ってください:

| やりたいこと | DevShell での正しい方法 |
|---|---|
| まだ未インストール | プラグインページの **PASANG（インストール）** ボタン — npm 経由で自動的にインストールされます。成功するとステータスが **Terpasang（インストール済み）** になり、ボタンは **JALANKAN（実行）** に変わります |
| 新しいバージョンへ更新 | プラグインページの **PERBARUI（更新）** ボタン（その時点で opencode が実行中でないこと） |
| opencode を削除 | プラグインページの **UNINSTALL（アンインストール）** ボタン |
| 実行 | **JALANKAN（実行）** ボタン |

### なぜ opencode の中で `/update` をしてはいけないのか?

1. **RAM**: opencode 自体がすでに約 0.5 GB を消費しています。`/update` の実行中には
   約 200 MB のバイナリを**実行したまま**ダウンロードするため、Android がメモリ不足になり
   **アプリが強制終了します**（これが「何度もクラッシュする」原因です）。
2. **ネットワーク**: アップデータのダウンロードは GitHub 経由 — ISP が速度制限をかける経路です
   （npm の方がはるかに速く、GitHub 比 約 7 MB/s が出ます）。
3. **proot**: アップデータが起動する補助プロセスは毎回 37〜97 ms の fork/exec コストがかかり、
   ダウンロード + 検証が重く感じられます。

以下の *Installation* セクションは、**PC 向けの元の opencode README** です
（Linux/macOS デスクトップ向けの curl/brew/npm）。DevShell では、プラグインの
ボタンがこれらすべてを代行します。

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
<p align="center">オープンソースの AI コーディングエージェント。</p>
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

### インストール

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
> インストール前に 0.1.x より古いバージョンを削除してください。

### デスクトップアプリ (BETA)

OpenCode はデスクトップアプリケーションとしても提供されています。[opencode.ai/download](https://opencode.ai/download) からダウンロードできます。

| プラットフォーム      | ダウンロード                       |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`、`.rpm`、`.AppImage`        |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### インストールディレクトリ

インストールスクリプトは、OpenCode を `$HOME/.opencode/bin` にインストールします。

### エージェント

OpenCode には 2 つの組み込みエージェントが付属しており、`Tab` キーで切り替えることができます。

- **build** - 開発作業向けのデフォルトのフルアクセスエージェント
- **plan** - 分析やコード調査向けの読み取り専用エージェント
  - デフォルトではファイル編集を拒否します
  - bash コマンドの実行前に許可を求めます
  - 慣れないコードベースの調査や変更の計画に最適です

さらに、複雑な検索や複数ステップのタスクのための **general** サブエージェントも含まれています。
これは内部的に使用されるもので、メッセージ内で `@general` を使って呼び出せます。

[エージェント](https://opencode.ai/docs/agents)について詳しくはこちら。

### ドキュメント

OpenCode の設定方法について詳しくは、[**ドキュメントをご覧ください**](https://opencode.ai/docs)。

### コントリビュート

OpenCode への貢献に興味をお持ちの方は、プルリクエストを送る前に[コントリビュートに関するドキュメント](./CONTRIBUTING.md)をお読みください。

### OpenCode を利用した開発について

OpenCode に関連するプロジェクトで、名前に "opencode" を含むもの（例: "opencode-dashboard" や "opencode-mobile"）を開発する場合は、それが OpenCode チームによって開発されたものではなく、当社といかなる形でも提携していないことを明確にするため、README にその旨を記載してください。

---

**コミュニティに参加しよう** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)