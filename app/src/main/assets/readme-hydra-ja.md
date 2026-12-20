
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       Many modules were written by David (dot) Maciejak @ gmail (dot) com
                 BFG code by Jan Dlabal <dlabaljan@gmail.com>

   		    Licensed under AGPLv3 (see LICENSE file)

           Please do not use in military or secret service organizations,
                           or for illegal purposes.
      （これは作者の希望であり、拘束力はありません。こうした組織で働く多くの人々は
       いずれにせよ法律や倫理を気にしていません。
       これを無視するなら、あなたは「良識ある」人間の一員ではありません。）

           NOTE: No, this is not meant to be a markdown doc! old school!


最新の GitHub 状態の Hydra は、Docker 経由で直接ダウンロードできます：
```
docker pull vanhauser/hydra
```


INTRODUCTION
------------
あらゆるパスワードセキュリティの調査が示すように、最も大きなセキュリティホールの一つはパスワードです。
このツールは、リモートからシステムへの不正アクセスがいかに容易に行えてしまうかを、研究者やセキュリティ
コンサルタントが実証できるようにするための PoC（概念実証）コードです。

このツールは合法的な目的のためだけに使用してください！

すでにいくつかのログインハッキングツールが存在しますが、そのどれもが複数のプロトコルへの
攻撃や並列化された接続をサポートしていません。

Linux、Windows/Cygwin、Solaris、FreeBSD/OpenBSD、QNX (Blackberry 10)、MacOS 上で
問題なくコンパイルできることを確認済みです。

現在、このツールは以下のプロトコルをサポートしています：
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 and v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC and XMPP.

しかし、新しいサービス向けのモジュールエンジンは非常に簡単に作れるので、それほど時間がかからずに
さらに多くのサービスがサポートされるでしょう。
モジュールの作成、改善、修正へのご協力は大歓迎です！！ :-)



WHERE TO GET
------------
Hydra の最新のリリース（安定版）は、プロジェクトページ
https://github.com/vanhauser-thc/thc-hydra/releases から常に入手できます。
現在の開発状況に興味がある方は、公開開発リポジトリが GitHub 上にあります：
  svn co https://github.com/vanhauser-thc/thc-hydra
 または
  git clone https://github.com/vanhauser-thc/thc-hydra
開発版は自己責任で使用してください。新しい機能と新しいバグが含まれています。
動作しない可能性もあります！

あるいは（より簡単に）、Docker コンテナとして pull することもできます：
```
docker pull vanhauser/hydra
```


HOW TO COMPILE
--------------
Hydra を設定、コンパイル、インストールするには、以下を実行するだけです：

```
./configure
make
make install
```

SSH モジュールを使いたい場合は、システムに libssh（libssh2 ではありません！）をセットアップする
必要があります。https://www.libssh.org から入手してください。ssh v1 サポートのためには、
cmake のコマンドラインに "-DWITH_SSH1=On" オプションを追加する必要もあります。
重要：macOS でコンパイルする場合は、必ずこれを行ってください。Homebrew 経由で libssh を
インストールしないでください。

Ubuntu/Debian をお使いの場合、以下のコマンドでいくつかのオプションモジュールに必要な補助ライブラリが
インストールされます（ディストリビューションによっては存在しないものがある点にご注意ください）：

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

これにより、Oracle、SAP R/3、NCP、Apple ファイリングプロトコルを除くすべてのオプションモジュールと
機能が有効になります。これらについては、ベンダーのウェブサイトからダウンロードしてインストールする
必要があります。

その他の Linux 系や BSD 系のシステムでは、システムのソフトウェアインストーラを使い、上記のコマンドの
ように似た名前のライブラリを探してください。それ以外の場合は、すべてのソースライブラリをダウンロードし、
手動でコンパイルする必要があります。



SUPPORTED PLATFORMS
-------------------
- すべての UNIX プラットフォーム (Linux, *BSD, Solaris など)
- MacOS（基本的には BSD のクローンです）
- Windows + Cygwin (IPv4 と IPv6 の両方)
- Linux、MacOS、QNX ベースのモバイルシステム (Android, iPhone, Blackberry 10, Zaurus, iPaq など)



HOW TO USE
----------
`hydra` とだけ入力すると、利用可能な重要なオプションの簡単な概要が表示されます。
利用可能なすべてのコマンドラインオプションを見るには、`./hydra -h` と入力してください。

なお、ログイン/パスワードのファイルは同梱されていません。各自で生成してください。
ただし、デフォルトのパスワードリストは存在します。"dpl4hydra.sh" を使ってリストを
生成してください。

Linux ユーザー向けには GTK GUI が用意されています。`./xhydra` を試してみてください。

コマンドラインでの使用方法は、以下の構文になります：
 1 つのターゲットまたはネットワークを攻撃する場合は、新しい "://" スタイルが使えます：
   hydra [some command line options] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 これらには旧式のモードも使えますが、さらにテキストファイルからターゲットを指定したい場合は、
 *必ず* 旧式を使う必要があります：

```
hydra [some command line options] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

コマンドラインオプションによって、どのログインを試すか、どのパスワードを試すか、SSL を使用するか、
攻撃にいくつの並列タスクを使うかなどを指定します。

PROTOCOL は攻撃に使用するプロトコルです。ftp、smtp、http-get など、他にも多くのプロトコルが利用可能です
TARGET は攻撃したいターゲットです
MODULE-OPTIONS は PROTOCOL モジュールごとに固有のオプション値です

FIRST - ターゲットを選択する
 攻撃したいターゲットの指定方法は 3 つあります：
 1. コマンドライン上の単一ターゲット：IP または DNS アドレスをそのまま記述します
 2. コマンドライン上のネットワーク範囲："192.168.0.0/24" のような CIDR 形式で指定します
 3. テキストファイル内のホストリスト：1 行に 1 エントリ（後述）

SECOND - プロトコルを選択する
 telnet は正しい/誤ったログイン試行の検出が信頼できないため、避けるようにしてください。
 ポートスキャナを使って、ターゲットでどのプロトコルが有効になっているかを確認しましょう。

THIRD - モジュールにオプションのパラメータがあるか確認する
  hydra -U PROTOCOL
  例：hydra -U smtp

FOURTH - 接続先ポート
 これはオプションです。ポートを指定しない場合、PROTOCOL のデフォルトの共通ポートが使用されます。
 SSL を使用することを指定した場合（"-S" オプション）、デフォルトで SSL の共通ポートが使用されます。


"://" 表記を使う場合、IPv6 アドレスや CIDR（"192.168.0.0/24"）形式で攻撃対象を指定したいときは、
"[ ]" ブラケットを使わなければなりません：
  hydra [some command line options] ftp://[192.168.0.0/24]/
  hydra [some command line options] -6 smtps://[2001:db8::1]/NTLM

注意：Hydra が行うすべての攻撃はデフォルトで IPv4 のみです！
IPv6 アドレスを攻撃したい場合は、"-6" コマンドラインオプションを追加する必要があります。
その場合、すべての攻撃は IPv6 のみになります！

ターゲットをテキストファイルで指定したい場合は "://" 表記は使えず、旧式のスタイルでプロトコル
（とモジュールオプション）だけを指定します：
  hydra [some command line options] -M targets.txt ftp
ファイル内のターゲットエントリの後に ":<port>" を追加することで、エントリごとにポートを指定することも
できます。例：

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

なお、IPv6 ターゲットを攻撃したい場合は、-6 オプションを指定し、かつファイル内で IPv6 アドレスを
ブラケットで囲む（！）必要があります。例：

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

LOGINS AND PASSWORDS
--------------------
ログインとパスワードを使った攻撃方法には多くの選択肢があります
-l でログイン、-p でパスワードを指定すると、Hydra に対してこれが唯一のログインおよび/または
パスワードであることを伝えます。
-L でログイン、-P でパスワードを指定すると、エントリを含むテキストファイルを渡します。
例：

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

さらに、"-e" オプションを使ってログインに基づいたパスワードを試すこともできます。
"-e" オプションには 3 つのパラメータがあります：

```
s - ログイン名をパスワードとして試す
n - 空のパスワードを試す
r - ログイン名を逆順にしてパスワードとして試す
```

たとえば「ログイン名をパスワードとして試す」と「空パスワードを試す」の両方を行いたい場合は、
コマンドラインで "-e sn" と指定します。

しかし、-p/-P 以外にも 2 つのパスワード試行モードがあります：
ログインとパスワードのペアがコロンで区切られたテキストファイルを使う方法です。例：

```
admin:password
test:test
foo:bar
```

これはよくあるデフォルトアカウント形式のリストで、Hydra に同梱されているデフォルトアカウント
ファイルジェネレータ dpl4hydra.sh によっても生成されます。
こうしたテキストファイルは -C オプションで使用します。なお、このモードでは
-l/-L/-p/-P オプションは使えません（ただし -e nsr は使えます）。
例：

```
hydra -C default_accounts.txt ftp://localhost/
```

そして最後に、-x オプションによるブルートフォースモードがあります（-p/-P/-C とは併用できません）：

```
-x 最小長:最大長:文字セット
```

文字セットの定義は、小文字なら `a`、大文字なら `A`、数字なら `1`、それ以外は実際の文字を
そのまま指定します。
例：

```
-x 1:3:a 長さ 1 から 3 のパスワードをすべて小文字で生成
-x 2:5:/ 長さ 2 から 5 のパスワードをスラッシュのみで生成
-x 5:8:A1 長さ 5 から 8 のパスワードを大文字と数字で生成
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v 95 文字すべてを使った長さ 3 のパスワードを生成し、詳細表示
```

例：

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

SPECIAL OPTIONS FOR MODULES
---------------------------
3 番目のコマンドラインパラメータ（TARGET SERVICE OPTIONAL）または -m コマンドライン
オプションを使って、モジュールに 1 つのオプションを渡すことができます。
多くのモジュールがこれを使い、いくつかのモジュールは必須です！

モジュールの特殊オプションを見るには、以下を実行します：

  hydra -U <module>

例：

  ./hydra -U http-post-form

特殊オプションは -m パラメータ、3 番目のコマンドラインオプション、または
service://target/option 形式で渡せます。

例（すべて等価です）：

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

RESTORING AN ABORTED/CRASHED SESSION
------------------------------------
Hydra が Control-C で中断されたり、kill されたり、クラッシュしたりすると、セッションを
復元するために必要なすべての情報を含む "hydra.restore" ファイルが残されます。
このセッションファイルは 5 分ごとに書き込まれます。
注意：hydra.restore ファイルは、異なるプラットフォーム（例：リトルエンディアンからビッグ
エンディアンへ、または Solaris から AIX へ）にコピーすることはできません

HOW TO SCAN/CRACK OVER A PROXY
------------------------------
環境変数 HYDRA_PROXY_HTTP は Web プロキシを定義します（これは HTTP サービスにのみ有効です！）。
以下の構文が有効です：

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

最後の例は、最大 64 個のプロキシを含むテキストファイルです（他の例と同じ書式定義です）。

その他のすべてのサービスでは、HYDRA_PROXY 変数を使ってスキャン/クラックします。
同じ構文を使います。例：

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

たとえば：

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

ADDITIONAL HINTS
----------------
* パスワードファイルを可能性が高い順に並べ替え、-u オプションを使うと、はるかに速く
  パスワードを見つけられます！
* 辞書ファイルから重複を除去しましょう！大幅な時間の節約になります :-)
    cat words.txt | sort | uniq > dictionary.txt
* ターゲットがパスワードポリシーを使用していると分かっている場合（ユーザーに最小 6 文字で、
  少なくとも 1 つの英字と 1 つの数字を含むパスワードの設定のみを許可するなど）、hydra パッケージに
  同梱されているツール pw-inspector を使ってパスワードリストを絞り込みましょう：
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


RESULTS OUTPUT
--------------

結果は他の情報とともに stdio に出力されます。-o コマンドラインオプションにより、結果を
ファイルに書き込むこともできます。-b を使うと出力形式を指定できます。現在サポートされているのは
以下の通りです：

* `text`   - プレーンテキスト形式
* `jsonv1` - スキーマのバージョン 1.x を使用した JSON データ（下記で定義）。
* `json`   - スキーマの最新バージョンを使用した JSON データ。現時点ではバージョン 1 のみです。

JSON 出力を使用する場合、Hydra の起動時に重大なエラーが発生すると、結果ファイルは有効な
JSON にならないことがあります。


JSON Schema
-----------
JSON 出力の例を以下に示します。一部のフィールドに関する説明：

* `errormessages` - Hydra の実行終了時に通常 stderr に出力される、0 個以上の文字列の配列。
   テキストは非常に自由形式です。
* `success` - Hydra がエラーなしで正しく実行できたかどうかを示します（パスワードが
   見つかったかどうかでは**ありません**）。このパラメータは、完了状況に応じて JSON 値の
   `true` または `false` になります。
* `quantityfound` - 見つかったユーザー名+パスワードの組み合わせの数。
* `jsonoutputversion` - スキーマのバージョン。1.00、1.01、1.11、2.00、2.03 など。
   Hydra はバージョンの 2 番目のタプルを常に 2 桁にします（v1.1 と v1.10 の混同を避けるため、
   下流の処理系の便宜のためです）。マイナーレベルのバージョンは追加型であり、1.02 は
   バージョン 1.00 より多くのフィールドを含み、後方互換性があります。バージョン 2.x は
   バージョン 1.x の出力からの互換性を破壊します。

バージョン 1.00 の例:
```
{
    "errormessages": [
        "[ERROR] Error Message of Something",
        "[ERROR] Another Message",
        "These are very free form"
    ],
    "generator": {
        "built": "2021-03-01 14:44:22",
        "commandline": "hydra -b jsonv1 -o results.json ... ...",
        "jsonoutputversion": "1.00",
        "server": "127.0.0.1",
        "service": "http-post-form",
        "software": "Hydra",
        "version": "v8.5"
    },
    "quantityfound": 2,
    "results": [
        {
            "host": "127.0.0.1",
            "login": "bill@example.com",
            "password": "bill",
            "port": 9999,
            "service": "http-post-form"
        },
        {
            "host": "127.0.0.1",
            "login": "joe@example.com",
            "password": "joe",
            "port": 9999,
            "service": "http-post-form"
        }
    ],
    "success": false
}
```


SPEED
-----
並列化機能により、このパスワードクラッキングツールは非常に高速になり得ます。ただし、それは
プロトコルに依存します。最も高速なのは一般的に POP3 と FTP です。
速度を上げるには、タスクオプション (-t) を試してみてください！数値が高いほど速くなります ;-)
（ただし高すぎると、サービスを無効化されてしまいます）



STATISTICS
----------
localhost 上の SuSE Linux 7.2 に対して、295 エントリ（294 件の無効なログイン試行、1 件の有効）を
含む "-C FILE" を使って実行しました。各テストは 3 回実行し（"1 task" の場合のみ 1 回）、
その平均を記録しています。

```
			P A R A L L E L    T A S K S
SERVICE	1	4	8	16	32	50	64	100	128
------- --------------------------------------------------------------------
telnet	23:20	5:58	2:58	1:34	1:05	0:33	0:45*	0:25*	0:55*
ftp	45:54	11:51	5:54	3:06	1:25	0:58	0:46	0:29	0:32
pop3	92:10	27:16	13:56	6:42	2:55	1:57	1:24	1:14	0:50
imap	31:05	7:41	3:51	1:58	1:01	0:39	0:32	0:25	0:21
```

(*)
注意：telnet の所要時間は、64〜128 タスクでは大きく異なることがあります！たとえば 128 タスクで
4 回実行したところ、28 秒から 97 秒の間でばらつきました！
この理由は不明です...

タスクあたりの試行数（切り上げ）：

  295	74	38	19	10	6	5	3	3

1 接続あたりの可能な試行数（サーバーソフトウェアと設定に依存）：

  telnet	4
	ftp	6
	pop3	1
	imap	3



BUGS & FEATURES
---------------
Hydra:
バグを見つけた場合や新しいモジュールを書いた場合は、私または David までメールしてください。
vh@thc.org（件名に "antispam" と入れてください）


vh@thc.org 宛のメールは PGP で暗号化してください：

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
