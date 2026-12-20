# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 はじめに

> Go で書かれた、高速かつ柔軟なブルートフォースツール

**Gobuster** は、Go で書かれた高性能なディレクトリ/ファイル、DNS、バーチャルホストのブルートフォースツールです。セキュリティ専門家やペネトレーションテスター向けに、高速で信頼性が高く、使いやすいように設計されています。

## ✨ 特徴

- 🚀 **高いパフォーマンス**: 並行度を設定できるマルチスレッドスキャン
- 🔍 **複数のモード**: ディレクトリ、DNS、バーチャルホスト、S3、GCS、TFTP、ファジングの各モード
- 🛡️ **セキュリティ重視**: ペネトレーションテストやセキュリティ評価のために構築
- 🐳 **Docker 対応**: Docker コンテナとして利用可能
- 🔧 **拡張性**: パターンベースのスキャンとカスタムワードリスト

## 🎯 Gobuster にできること

- **Web ディレクトリ/ファイルの列挙**: Web サーバー上の隠されたディレクトリやファイルを発見
- **DNS サブドメインの発見**: ワイルドカード対応でサブドメインを検出
- **バーチャルホストの検出**: 対象 Web サーバー上のバーチャルホストを特定
- **クラウドストレージの列挙**: 公開された Amazon S3 および Google Cloud Storage のバケットを発見
- **TFTP ファイルの発見**: TFTP サーバー上のファイルを検索
- **カスタムファジング**: パラメータをカスタマイズできる柔軟なファジング

## 🚀 クイックスタート

```bash
# Install gobuster
go install github.com/OJ/gobuster/v3@latest

# Basic directory enumeration
gobuster dir -u https://example.com -w /path/to/wordlist.txt

# DNS subdomain enumeration
gobuster dns -do example.com -w /path/to/wordlist.txt

# Virtual host discovery
gobuster vhost -u https://example.com -w /path/to/wordlist.txt

# S3 bucket enumeration
gobuster s3 -w /path/to/bucket-names.txt
```

## 📦 インストール

### クイックインストール（推奨）

```bash
go install github.com/OJ/gobuster/v3@latest
```

**要件**: Go 1.24 以降

### その他のインストール方法

#### バイナリリリースを使う

[リリースページ](https://github.com/OJ/gobuster/releases)からプリコンパイル済みバイナリをダウンロードしてください。

#### Docker を使う

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### ソースからビルドする

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### インストールのトラブルシューティング

問題が発生した場合：

- Go 1.24 以降がインストールされていることを確認：`go version`
- `$GOPATH` と `$GOBIN` 環境変数を確認
- `$GOPATH/bin` が `$PATH` に含まれていることを確認

## 🎯 使い方

Gobuster はモードベースのアプローチを採用しています。各モードは特定の列挙タスク向けに設計されています：

```bash
gobuster [mode] [options]
```

### ヘルプの表示

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 利用可能なモード

#### 🌐 ディレクトリモード (`dir`)

Web サーバー上のディレクトリとファイルを列挙します。

**基本的な使い方:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**高度なオプション:**

```bash
# With file extensions
gobuster dir -u https://example.com -w wordlist.txt -x php,html,js,txt

# With custom headers and cookies
gobuster dir -u https://example.com -w wordlist.txt -H "Authorization: Bearer token" -c "session=value"

# Show response length
gobuster dir -u https://example.com -w wordlist.txt -l

# Filter by status codes
gobuster dir -u https://example.com -w wordlist.txt -s 200,301,302
```

#### 🔍 DNS モード (`dns`)

DNS 解決によってサブドメインを発見します。

**基本的な使い方:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**高度なオプション:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 バーチャルホストモード (`vhost`)

Web サーバー上のバーチャルホストを発見します。

**基本的な使い方:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ S3 モード (`s3`)

Amazon S3 バケットを列挙します。

**基本的な使い方:**

```bash
gobuster s3 -w bucket-names.txt
```

**デバッグ出力あり:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ TFTP モード (`tftp`)

TFTP サーバー上のファイルを列挙します。

**基本的な使い方:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ GCS モード (`gcs`)

Google Cloud Storage バケットを列挙します。

**基本的な使い方:**

```bash
gobuster gcs -w bucket-names.txt
```

**デバッグ出力あり:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 ファジングモード (`fuzz`)

`FUZZ` キーワードを使ったカスタムファジングです。

**基本的な使い方:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**高度な例:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 サポート

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### このツールを気に入りましたか？支援してください！

すでに支援してくれている方、最高です。まだの方でももちろん大歓迎です！支援したいですか？[バッカーになる](https://opencollective.com/gobuster#backer)！

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

このプロジェクトに寄付されたすべての資金は、慈善活動に寄付されます。慈善寄付の完全な記録は、処理され次第このリポジトリで公開されます。

## 💡 よくあるユースケース

### Web アプリケーションのセキュリティテスト

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### DNS 偵察

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### クラウドストレージの評価

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 トラブルシューティング

### よくある問題

#### 「Permission Denied」や「Access Denied」が出る

- `-t` フラグでスレッド数を減らしてみる
- `--delay` でリクエスト間に遅延を入れる
- `-a` フラグで別のユーザーエージェントを使う

#### 「Connection Timeout」が出る

- `--timeout` フラグでタイムアウトを延ばす
- レスポンスの遅いターゲットに対してはスレッド数を減らす
- インターネット接続を確認する

#### 「No Results Found」（結果が見つからない）

- ターゲット URL にアクセス可能か確認する
- 別のワードリストを試す
- `-s` フラグのステータスコードフィルタリングを確認する

### パフォーマンスの問題

#### スキャンが遅い

- `-t` フラグでスレッド数を増やす（ただし、ターゲットに過大な負荷をかけないよう注意）
- より小さく、より的を絞ったワードリストを使う

## 🎯 ベストプラクティス

### セキュリティテストのガイドライン

1. 対象をテストする前に、**必ず適切な認可を得る**
2. サーバーに過大な負荷をかけないよう、**少ないスレッド数から始める**
3. 対象の技術に合わせて**適切なワードリストを使う**
4. レート制限を尊重し、必要なら遅延を設ける
5. 検知を避けるため**ネットワークトラフィックを監視する**

### ワードリストの選び方

- **Web アプリケーション向け**: 技術固有のワードリストを使う（PHP、ASP.NET など）
- **API 向け**: よく使われる API エンドポイントやバージョニングのパターンに絞る
- **DNS 向け**: 一般的なパターンを含むサブドメイン固有のワードリストを使う
- **クラウドストレージ向け**: 企業/ブランド固有のパターンを使う

### 出力の管理

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 その他のリソース

### 推奨ワードリスト

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**ハッキングを楽しんで！🚀**

_忘れないでください: 常に責任を持って、適切な認可のもとでテストすること。_

# 変更履歴

<details>

<summary>3.8.2</summary>

## 3.8.2

- Fix expanded mode to show the full url again

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Fix expanded mode showing the entries twice

</details>

<details>

<summary>3.8</summary>

## 3.8

- Add exclude-hostname-length flag to dynamically adjust exclude-length by @0xyy66
- Fix Fuzzing query parameters
- Add `--force` flag in `dir` mode to continue execution if precheck errors occur

</details>

<details>

<summary>3.7</summary>

## 3.7

- use new cli library
- a lot more short options due to the new cli library
- more user friendly error messages
- clean up DNS mode
- renamed `show-cname` to `check-cname` in dns mode
- got rid of `verbose` flag and introduced `debug` instead
- the version command now also shows some build variables for more info
- switched to another pkcs12 library to support p12s generated with openssl3 that use SHA256 HMAC
- comments in wordlists (strings starting with #) are no longer ignored
- warn in vhost mode if the --append-domain switch might have been forgotten
- allow to exclude status code and length in vhost mode
- added automaxprocs for use in docker with cpu limits
- log http requests with debug enabled
- allow fuzzing of Host header in fuzz mode
- automatically disable progress output when output is redirected
- fix extra special characters when run with `--no-progress`
- warn when using vhost mode with a proxy and http based urls as this might not work as expected
- add `interface` and `local-ip` parameters to specify the outgoing interface for http requests
- add support for tls renegotiation
- fix progress with patterns by @acammack
- fix backup discovery by @acammack
- support tcp protocol on dns servers
- add support for URL query parameters

</details>

<details>
<summary>3.6</summary>

## 3.6

- Wordlist offset parameter to skip x lines from the wordlist
- prevent double slashes when building up an url in dir mode
- allow for multiple values and ranges on `--exclude-length`
- `no-fqdn` parameter on dns bruteforce to disable the use of the systems search domains. This should speed up the run if you have configured some search domains. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Allow Ranges in status code and status code blacklist. Example: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Enable TLS1.0 and TLS1.1 support
- Add TFTP mode to search for files on tftp servers

</details>

<details>
<summary>3.3</summary>

## 3.3

- Support TLS client certificates / mtls
- support loading extensions from file
- support fuzzing POST body, HTTP headers and basic auth
- new option to not canonicalize header names

</details>

<details>
<summary>3.2</summary>

## 3.2

- Use go 1.19
- use contexts in the correct way
- get rid of the wildcard flag (except in DNS mode)
- color output
- retry on timeout
- google cloud bucket enumeration
- fix nil reference errors

</details>

<details>
<summary>3.1</summary>

## 3.1

- enumerate public AWS S3 buckets
- fuzzing mode
- specify HTTP method
- added support for patterns. You can now specify a file containing patterns that are applied to every word, one by line. Every occurrence of the term `{GOBUSTER}` in it will be replaced with the current wordlist item. Please use with caution as this can cause increase the number of requests issued a lot.
- The shorthand `p` flag which was assigned to proxy is now used by the pattern flag

</details>

<details>
<summary>3.0</summary>

## 3.0

- New CLI options so modes are strictly separated (`-m` is now gone!)
- Performance Optimizations and better connection handling
- Ability to enumerate vhost names
- Option to supply custom HTTP headers

</details>
