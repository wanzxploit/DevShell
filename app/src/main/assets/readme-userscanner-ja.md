# User Scanner

<p align="center">
  <img src="https://github.com/user-attachments/assets/49ec8d24-665b-4115-8525-01a8d0ca2ef4" alt="User Scanner Logo" width="600" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1.5.2.5-blueviolet?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/pepy/dt/user-scanner?style=for-the-badge" />
  <a href="https://discord.gg/tVNrKVXb49" target="_blank">
     <img src="https://img.shields.io/badge/Discord-Join%20Chat-7289da?style=for-the-badge&logo=discord&logoColor=white" alt="Discord" />
  </a>
  <a href="https://user-scanner.app?utm_source=github&utm_medium=readme&utm_campaign=repo-badge" target="_blank">
     <img src="https://img.shields.io/badge/Web%20App-user--scanner.app-000000?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Web App" />
  </a>
</p>


<p align="center">
  <a href="https://trendshift.io/repositories/16556" target="_blank">
    <img src="https://trendshift.io/api/badge/repositories/16556" alt="kaifcodec%2Fuser-scanner | Trendshift" width="250" height="55"/>
  </a>
</p>

---

**メールとユーザー名のインテリジェンス**を深く掘り下げるために設計された、強力な **2-in-1 OSINT スイート**です。

**合計 2720 以上のスキャンベクター**（**210 以上のメール対応サイト**と **2510 以上のユーザー名対応プラットフォーム**を含む）により、デジタルフットプリントのマッピング、ターゲットの行動分析、興味関心の把握、ユーザー名の完全なメタデータ取得、そしてアカウント登録の検証を数秒で行えます。

---

## 💖 スポンサー

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>アカウントの列挙にとどまらない調査へ。</strong> WebVetted は、メールアドレスやユーザー名を、ディープな OSINT エンリッチメント、侵害情報インテリジェンス、AI 分析、インタラクティブなアイデンティティグラフを備えた完全なアイデンティティ調査へと変えます。</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>調査を始める →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>プロフェッショナルな調査員とアナリストのための総合 OSINT プラットフォーム。</strong> 250 以上のモジュールを対象に、メールアドレス、電話番号、ユーザー名の逆引き検索に対応。強力なツールでインテリジェンス収集を自動化しましょう。</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>はじめる →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>Web スクレイピングと自動化のための信頼できるプロキシを入手。プロモコード <em>KAIF15</em> で 15% オフ！</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>15% オフで始める →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>電話番号の OSINT をお探しですか？</strong> 別プロジェクトの <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a> をチェックしてください。SMS 通知ゼロでアカウント、マスクされたメールアドレス、プロフィール写真を発見できます。
  <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint を見てみる →</strong></a>
</p>

## ✨ 主な機能

- 🔎 **ディープなメール & ユーザー名 OSINT：** メールアドレスの登録状況を調べ、2710 以上のプラットフォームを対象に高度なユーザー名プロファイリングを実行します。
- 👤 **リッチなメタデータ取得：** アバター、自己紹介、フォロワー数、UID 番号、セラーのステータス、アカウント属性をスクレイピングします。
- 🔀 **クロースキャン & ピボットエンジン：** 初回スキャンからハンドル名、プロフィールリンク、公開されているメールアドレスを掘り起こし、二次的なターゲットベクターへ自動的にピボットします。
- 🤖 **Model Context Protocol (MCP) サーバー：** Claude Desktop、Cursor、Antigravity、各種 LLM 向けのネイティブな AI エージェント統合により、自律的な OSINT スキャンと再帰的なピボットを実現します。
- 🛡️ **Hudson Rock インフォスティーラー侵害インテリジェンス：** `--hudson` フラグを使ってインフォスティーラーマルウェアの侵害ログを照会し、高優先度ターゲットとの相関を調べられます。
- ⚡ **高スループット並列エンジン：** `httpx` と `curl_cffi` により最大限の同時実行を実現し、TLS フィンガープリントのなりすましを自動化します。
- 🔀 **パーミュテーション & エイリアスジェネレーター：** ワイルドカードベースのユーザー名バリエーション生成により、タイポスクワッティングや代替エイリアスを検出します。
- 📂 **マルチフォーマットレポート：** パイプライン連携に対応した **PDF**（プロフィール写真付き）、**JSON**、**CSV** への自動エクスポートに対応しています。
- 🌐 **高度なプロキシピボット：** プロトコル自動検出（`http`、`socks5`）付きのプロキシローテーションと、スキャン前の到達性チェック（`--validate-proxies`）を内蔵しています。
- 🎨 **レスポンシブなターミナル UI：** 動的なプログレス表示、自己適応型のカテゴリグリッド（`-lu`/`-le`）、わかりやすいステータス報告を備えています。

---

## 🚀 インストール

### 🐍 PyPI 経由（推奨）

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 仮想環境のセットアップ

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ Nix 経由（Linux & macOS）

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 使い方ガイド

### 1. 基本的なユーザー名 & メールのスキャン

単一のユーザー名またはメールアドレスを、利用可能なすべてのプラットフォームモジュールを対象にスキャンします：

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. クロースキャン & ピボットインテリジェンス

メールのスキャンはアカウントの存在は証明できても、ハンドル名を明らかにできることはほとんどありません。`--cross-scan` はターゲットのプロフィールから公開されているハンドル名、プロフィールリンク、二次的なメールアドレスを掘り起こし、一致するすべてのプラットフォームにわたるマルチパスの偵察へとピボットします：

| ピボットの方向 | 掘り起こすもの |
| :--- | :--- |
| `-e` → **ユーザー名** | メールアドレスの登録済みプロフィールに公開されているハンドル名やソーシャルリンク |
| `-u` → **ユーザー名** | ターゲットのソーシャルプロフィール全体で使われている二次的なエイリアス |
| `-u` → **メール** | ターゲットのプロフィールページに公開されている公開メールアドレス |
| `-e` → **メール** | 初回のメールプロフィールで公開されている二次的なアドレス |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *信頼度スコアリング、リンク分類ルール、コストモデルについては、**[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)** を参照してください。*

### 3. Hudson Rock マルウェア侵害インテリジェンス

ターゲットのユーザー名またはメールアドレスが、**インフォスティーラーマルウェアの感染ログ**に含まれていないかを確認します：

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *出力ターミナルのスクリーンショットやビジュアルプレビューを見るには、**[docs/EXAMPLES.md](docs/EXAMPLES.md)** を参照してください。*

### 4. カテゴリ & モジュールを絞ったスキャン

特定のカテゴリや個別モジュールを対象にスキャンしたり、レスポンシブなグリッドで利用可能なモジュールを一覧表示したりできます：

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. 一括ファイルスキャン

入力ファイル（1 行に 1 ターゲット）から複数のターゲットをスキャンします：

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. レポート出力、各オプション、プロキシ

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. AI & LLM エージェント連携（MCP サーバー）

**Model Context Protocol (MCP)** を介して、`user-scanner` を AI コーディングアシスタントや LLM プラットフォームに直接接続できます。これにより、AI エージェント（Claude Desktop、Cursor、Antigravity、Open-WebUI）がハンドル名やメールアドレスを自律的に調査し、公開されているプロフィールを軸にピボットし、デジタルフットプリントを分析できるようになります。

#### サーバーの起動

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### MCP クライアントの設定

`claude_desktop_config.json` や `mcp_config.json` などのクライアント設定に `user-scanner` を追加してください：

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### 公開されている AI ツール

| Tool | Description | Capabilities |
| :--- | :--- | :--- |
| `scan_username` | プラットフォーム全体を対象としたディープなユーザー名 OSINT & プロフィールエンリッチメント | ターゲットを絞ったスキャン（`category`、`module`）、再帰的な `cross_scan`、プロキシの注入、詳細出力の切り替え |
| `scan_email` | プラットフォーム全体を対象としたディープなメール検証 & アカウント発見 | スコープ指定、自動的なリンクピボット（`cross_scan`）、カスタムプロキシ、詳細出力の切り替え |
| `list_available_modules` | 動的なカタログ & モジュール検出 | AI エージェントがサポート対象のすべてのプラットフォームとカテゴリを動的に照会できる |

存在しない `category` や `module` 名は、最も近い有効な名前を提示するエラーで拒否されるため、タイプミスが「何も見つからないスキャン」として返ってくることはありません。全カタログを確認するには `list_available_modules` を使用してください。

---

## 📚 ドキュメントハブ

[`docs/`](docs/) ディレクトリで詳しいドキュメントガイドを参照できます：

- 📋 **[CLI フラグリファレンス](docs/FLAGS.md)** — すべての CLI フラグとオプションの完全な解説。
- 🔀 **[クロースキャン & ピボットガイド](docs/CROSS_SCAN.md)** — マルチパスのクロースキャン偵察の詳細ガイド。
- 🔀 **[パターン構文ガイド](docs/PATTERNS.md)** — ユーザー名生成のためのワイルドカードとパーミュテーションのパターン。
- 🐍 **[ライブラリモードガイド](docs/USAGE.md)** — 自作のスクリプトから Python エンジンをプログラム的に呼び出す方法。
- 🌐 **[プロキシ & ネットワークガイド](docs/PROXIES.md)** — プロキシローテーションの書式、ヘルスチェック、地域 VPN のトラブルシューティング。
- 🖼️ **[メディア & 出力ギャラリー](docs/EXAMPLES.md)** — 動画デモ、ターミナル録画、スクリーンショットのプレビュー。

---

## 🐍 Python ライブラリモード

User Scanner エンジンを Python スクリプトに直接組み込めます：

```python
import asyncio
from user_scanner.core import engine
from user_scanner.email_scan.shopping import etsy

async def main():
    # Engine validates target against module and returns Result object
    result = await engine.check(etsy, "test@gmail.com")
    print(result.to_json())

asyncio.run(main())
```

> 💡 *完全な Python API ドキュメントとカテゴリ単位の一括チェックの例については、**[docs/USAGE.md](docs/USAGE.md)** を参照してください。*

---

## 💖 プロジェクトを支援する

Web プラットフォームは認証フローを絶えず更新しています。2710 以上のスキャンモジュールを維持するには、スイートをサイバーセキュリティコミュニティのために確実かつ無料であり続けさせるための、日夜の取り組みが必要です。

`user-scanner` が手作業によるピボットの何時間もを省き、皆さんの調査に役立ったなら、プロジェクトへのご支援をご検討ください：

👉 **[GitHub でスポンサーになる](https://github.com/sponsors/kaifcodec)**

### プロジェクトスポンサー

`user-scanner` の継続的な開発を支えてくれている素晴らしいスポンサーの皆さんに、心から感謝します！

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/soxoj">
        <img src="https://github.com/soxoj.png?size=100" width="50px;" alt="soxoj"/>
        <br />
        <sub><b>@soxoj</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/hienyimba">
        <img src="https://github.com/hienyimba.png?size=100" width="50px;" alt="hienyimba"/>
        <br />
        <sub><b>@hienyimba</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/InDieTasten">
        <img src="https://github.com/InDieTasten.png?size=100" width="50px;" alt="InDieTasten"/>
        <br />
        <sub><b>@InDieTasten</b></sub>
      </a>
    </td>
  </tr>
</table>

---

## 📜 コントリビューション

コミュニティからの貢献を歓迎します！PR を出す前や新しいスキャンモジュールを提出する前に、**[コントリビューションガイドライン](CONTRIBUTING.md)**をお読みください。

---

## ⚠️ 免責事項

このツールは、**教育目的**、**認可されたセキュリティ研究**、および**防御目的の OSINT 調査**のためだけに提供されています。開発者は一切の責任を負わず、このソフトウェアの使用によって生じたいかなる悪用、意図しない結果、法的措置についても責任を負いません。
