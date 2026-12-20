<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** は、[さまざまな漏洩データ・リコンネサンスサービス](#apis)や、Troy Hunt の「Collection1」、悪名高い「Breach Compilation」トレントなどのローカル漏洩データを利用する、メール OSINT および漏洩調査ツールです。  

----



<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----



## :book: 目次

- [目次](#book-Table-of-Content)
- [機能](#tangerine-Features)
    - [API](#APIs)
- [使い方](#tangerine-Usage)
- [使用例](#tangerine-Usage-examples)
- [謝辞 & クレジット](#tangerine-Thanks--Credits)
- [関連オープンソースプロジェクト](#tangerine-Related-open-source-projects)



----



##  :tangerine: 機能

* :mag_right: メールのパターンマッチング（正規表現）。他のツールの出力を読み込む際に便利
* :earth_africa: URL を渡して、ページ内のメールを直接検索してターゲット化
* :dizzy: ローカル検索用の緩いパターン（"john.smith"、"evilcorp"）
* :package: 簡単インストール。`pip` で利用可能。必要なのは `requests` だけ
* :white_check_mark: ターゲティングのための一括ファイル読み込み
* :memo: CSV ファイルまたは JSON への出力
* :muscle: 「Breach Compilation」トレントのスクリプトと互換性あり
* :house: マルチプロセスを使ってローカルの平文ファイルと圧縮 .gz ファイルを検索
  * :cyclone: 「Collection#1」と互換性あり
* :fire: 関連メールの取得
* :dragon_face: 関連メールを進行中の検索に追加して追跡
* :crown: 上級ユーザー向けのプレミアムルックアップサービスをサポート
* :factory: カスタムクエリ対応のプレミアム API。ユーザー名、ハッシュ、IP、ドメイン、パスワードなどをサポート
* :books: すべてのターゲットと手法について漏洩結果を一括集約
* :eyes: デモ用にパスワードを非表示にするオプション付き
* :rainbow: 美しい配色

---

### :package: `pip3 install h8mail`

-----



####  API
| サービス | 機能 | 状態 |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | メール漏洩の件数 | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | ターゲットに言及しているテキストファイルの URL | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Public | 関連メールの件数 | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Service (free tier) | 平文の関連メール、チェイス（追跡） | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Service | 平文パスワード、ハッシュとソルト、ユーザー名、IP - 高速 :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Public | 検索可能な漏洩結果の件数 | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Service | 平文パスワード、ハッシュとソルト、ユーザー名、IP、ドメイン | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Service (free) | 最終漏洩確認日、ソーシャルメディアプロファイル | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Service (free) | 平文パスワード、ハッシュとソルト、ユーザー名、IP、ドメイン | :construction: |
| [Dehashed.com](https://dehashed.com/) - Service | 平文パスワード、ハッシュとソルト、ユーザー名、IP、ドメイン | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Service (free trial) | 平文パスワード、ハッシュとソルト、ユーザー名、IP、ドメイン、Bitcoin ウォレット、IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Service (free) | 平文パスワード、ハッシュとソルト、ユーザー名、ドメイン | :construction: :key: |

*:key: - API キーが必要*





-----

##  :tangerine: 使い方

```bash
usage: h8mail [-h] [-t USER_TARGETS [USER_TARGETS ...]]
              [-u USER_URLS [USER_URLS ...]] [-q USER_QUERY] [--loose]
              [-c CONFIG_FILE [CONFIG_FILE ...]] [-o OUTPUT_FILE]
              [-j OUTPUT_JSON] [-bc BC_PATH] [-sk]
              [-k CLI_APIKEYS [CLI_APIKEYS ...]]
              [-lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]]
              [-gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]] [-sf]
              [-ch [CHASE_LIMIT]] [--power-chase] [--hide] [--debug]
              [--gen-config]

Email information and password lookup tool

optional arguments:
  -h, --help            show this help message and exit
  -t USER_TARGETS [USER_TARGETS ...], --targets USER_TARGETS [USER_TARGETS ...]
                        Either string inputs or files. Supports email pattern
                        matching from input or file, filepath globing and
                        multiple arguments
  -u USER_URLS [USER_URLS ...], --url USER_URLS [USER_URLS ...]
                        Either string inputs or files. Supports URL pattern
                        matching from input or file, filepath globing and
                        multiple arguments. Parse URLs page for emails.
                        Requires http:// or https:// in URL.
  -q USER_QUERY, --custom-query USER_QUERY
                        Perform a custom query. Supports username, password,
                        ip, hash, domain. Performs an implicit "loose" search
                        when searching locally
  --loose               Allow loose search by disabling email pattern
                        recognition. Use spaces as pattern seperators
  -c CONFIG_FILE [CONFIG_FILE ...], --config CONFIG_FILE [CONFIG_FILE ...]
                        Configuration file for API keys. Accepts keys from
                        Snusbase, WeLeakInfo, Leak-Lookup, HaveIBeenPwned,
                        Emailrep, Dehashed and hunterio
  -o OUTPUT_FILE, --output OUTPUT_FILE
                        File to write CSV output
  -j OUTPUT_JSON, --json OUTPUT_JSON
                        File to write JSON output
  -bc BC_PATH, --breachcomp BC_PATH
                        Path to the breachcompilation torrent folder. Uses the
                        query.sh script included in the torrent
  -sk, --skip-defaults  Skips Scylla and HunterIO check. Ideal for local scans
  -k CLI_APIKEYS [CLI_APIKEYS ...], --apikey CLI_APIKEYS [CLI_APIKEYS ...]
                        Pass config options. Supported format: "K=V,K=V"
  -lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...], --local-breach LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]
                        Local cleartext breaches to scan for targets. Uses
                        multiprocesses, one separate process per file, on
                        separate worker pool by arguments. Supports file or
                        folder as input, and filepath globing
  -gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...], --gzip LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]
                        Local tar.gz (gzip) compressed breaches to scans for
                        targets. Uses multiprocesses, one separate process per
                        file. Supports file or folder as input, and filepath
                        globing. Looks for 'gz' in filename
  -sf, --single-file    If breach contains big cleartext or tar.gz files, set
                        this flag to view the progress bar. Disables
                        concurrent file searching for stability
  -ch [CHASE_LIMIT], --chase [CHASE_LIMIT]
                        Add related emails from hunter.io to ongoing target
                        list. Define number of emails per target to chase.
                        Requires hunter.io private API key if used without
                        power-chase
  --power-chase         Add related emails from ALL API services to ongoing
                        target list. Use with --chase
  --hide                Only shows the first 4 characters of found passwords
                        to output. Ideal for demonstrations
  --debug               Print request debug information
  --gen-config, -g      Generates a configuration file template in the current
                        working directory & exits. Will overwrite existing
                        h8mail_config.ini file

```

-----

## :tangerine: 使用例

###### 単一ターゲットへのクエリ

```bash
$ h8mail -t target@example.com
```

###### ターゲットリストへのクエリ、API キーの設定ファイルを指定、`pwned_targets.csv` へ出力
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Breach Compilation のローカルコピーに対してターゲットリストをクエリし、[Snusbase](https://snusbase.com/) の API キーをコマンドラインから渡す
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### API 呼び出しを行わずに Breach Compilation のローカルコピーへクエリ
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### targets.txt にあるターゲットをローカルのすべての .gz ファイルから検索、デフォルトチェックをスキップ

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### 平文ダンプからターゲットをチェック。次の 10 件の関連メールをチェック対象ターゲットに追加。キーは CLI から読み込む

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### ユーザー名でクエリ。キーは CLI から読み込む

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### IP でクエリ。すべての関連ターゲットを追跡。キーは CLI から読み込む


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### URL の内容を取得（CLI + ファイル）。見つかったすべてのメールをターゲットに


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```



-----

## :tangerine: 謝辞 & クレジット

* [Snusbase](https://snusbase.com/) — 開発者にフレンドリーな対応をしてくれたこと
* [kodykinzie](https://twitter.com/kodykinzie) — h8mail のインストールと使用方法に関する素晴らしい[紹介・ウォークスルー記事](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/)と[動画](https://www.youtube.com/watch?v=z8G_vBBHtfA)を作成してくれたこと
* [Leak-Lookup](https://leak-lookup.com/) — 開発者にフレンドリーな対応をしてくれたこと
* [Dehashed](https://dehashed.com/) — 開発者にフレンドリーな対応をしてくれたこと  
* h8mail の PyPI 統合は、audreyr の [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage) の成果に大きく基づいています
* ロゴは Shopify の Hatchful を使用して生成されました
* [Jake Creps](https://twitter.com/jakecreps) — による [h8mail v2 紹介記事](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) — scylla.so を公開利用可能にしてくれたこと。可能であればぜひ[サポート](https://www.buymeacoffee.com/Eiw47ImnT)を
* [IntelX](https://intelx.io) — 開発者にフレンドリーな対応をしてくれたこと
* [Breachdirectory.tk](https://breachdirectory.tk) — 開発者にフレンドリーな対応をしてくれたこと

:purple_heart: **h8mail は以下に収録されています:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)



-----

## :tangerine: メモ

* 統合を希望するサービスプロバイダーは、`k at khast3x dot club`（PGP 可）までメールをください
* h8mail は私の自由時間でメンテナンスされています。フィードバックや実戦での体験談を歓迎します
* ライセンスは BSD 3 条項です
* 私のコードは [Keybase](https://keybase.io/ktx) の PGP キーで[署名](https://help.github.com/en/articles/signing-commits)されています。以下のコマンドで取得できます:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*このプロジェクトの最新情報を追いたい方は:*



<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
