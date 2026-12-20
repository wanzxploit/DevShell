一般情報
-------------------

Wireshark は、Linux、macOS、\*BSD およびその他の Unix / Unix 系オペレーティングシステム、そして Windows 向けのネットワークトラフィック解析ツール（いわゆる「スニファー」）です。
Qt（グラフィカルユーザーインターフェースライブラリ）を使用し、パケットキャプチャとフィルタリングのライブラリとして libpcap と npcap を利用します。

Wireshark のディストリビューションには、TShark も同梱されています。TShark は
（Sun の snoop や tcpdump に似た）行指向のスニファーで、Wireshark と同じ
解析、キャプチャファイルの読み書き、パケットフィルタリングのコードを使用します。さらに、editcap も同梱されています。editcap はキャプチャファイルを読み込み、そのキャプチャファイルからパケットを書き出す（場合によっては別のキャプチャファイル形式で、また一部のパケットを取り除いて書き出すこともできる）プログラムです。

Wireshark の公式ホームページは https://www.wireshark.org です。

最新のディストリビューションはサブディレクトリ https://www.wireshark.org/download にあります。



インストール
------------

Wireshark プロジェクトは、次のプラットフォーム上で定期的にビルドとテストを行っています:

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Microsoft Windows と macOS 向けには、公式のインストールパッケージが用意されています。

また、Debian、Ubuntu、Fedora、CentOS、RHEL、Arch、Gentoo、openSUSE、FreeBSD、DragonFly BSD、NetBSD、OpenBSD をはじめとする、多くの人気オペレーティングシステムや Linux ディストリビューション向けに、標準パッケージまたは追加パッケージとして提供されています。

さらに、pkgsrc、OpenCSW、Homebrew、MacPorts など、多くのサードパーティのパッケージングシステム経由でも入手できます。

その他の Unix 系システムでも、大きな問題なく動作するはずです。

場合によっては、現行バージョンの Wireshark がお使いのオペレーティングシステムをサポートしていないことがあります。Windows XP がその例で、Wireshark 1.10 以前でのみサポートされています。また別の場合として、Wireshark の標準パッケージが単純に古いことがあります。Solaris と HP-UX がその例です。

Wireshark のビルドには Python 3 が必要です。マニュアルページを含むドキュメントのビルドには AsciiDoctor が必要です。ソースコードの一部を生成するには Perl と flex が必要です。

したがって、これらが存在しないシステムでは、Python 3、AsciiDoctor、GNU "flex"（素の "lex" では動作しません）をインストールする必要があります。Perl のインストールも必要になる場合があります。

完全なインストール手順は、INSTALL ファイルおよび https://www.wireshark.org/docs/wsdg_html_chunked/ の開発者ガイドに記載されています。

OS 固有のインストール手順については、対応する README._OS_ ファイルも参照してください。

使い方
-----

ネットワークからパケットをキャプチャするには、dumpcap プログラムを set-UID で root にするか、システムによっては `/dev` 以下の該当するエントリへのアクセス権を持つ必要があります（BSD 系システム、および DLPI をサポートする Solaris や HP-UX などのシステムは通常この区分に該当します）。Wireshark や TShark の実行ファイルを setuid root にしたり、それらを root として実行したくなるかもしれませんが、どうかやめてください。キャプチャ処理は dumpcap に分離されています。このシンプルなプログラムの方がセキュリティホールを含む可能性が低く、したがって root として実行するならより安全です。

各コマンドラインオプションおよびインターフェース機能の説明については、マニュアルページを参照してください。


複数のファイルタイプ
-------------------

Wireshark は、さまざまな異なるファイルタイプからパケットを読み込むことができます。対応ファイル形式の一覧については、Wireshark のマニュアルページまたは Wireshark ユーザーズガイドを参照してください。

Wireshark のコンパイル時に必要な圧縮ライブラリが利用可能であった場合は、これらのファイルの圧縮版を透過的に読み込むことができます。現在サポートされている圧縮形式は次のとおりです:

- GZIP
- LZ4
- ZSTD

GZIP と LZ4（独立ブロックを使用する場合。これがデフォルトです）は高速なランダムシークに対応しており、大きなファイルでの GUI パフォーマンスが大幅に向上します。これらの圧縮形式は、コンパイル時に対応するオプションを cmake に渡すことで無効化できます。つまり、`cmake -DENABLE_ZLIB=OFF`、`cmake -DENABLE_LZ4=OFF`、または `cmake -DENABLE_ZSTD=OFF` です。

Wireshark は AIX の iptrace ファイルを読み込めますが、AIX の iptrace パケットトレースコマンドに関するドキュメントは乏しいものです。`iptrace` コマンドはデーモンを起動し、トレースを停止するにはそのデーモンを kill する必要があります。実験してみたところ、その iptrace デーモンに HUP シグナルを送ると、正常にシャットダウンして完全なパケットがトレースファイルに書き込まれるようです。末尾に部分的なパケットが保存された場合、Wireshark はそのファイルを読み込む際に警告を表示しますが、その他のすべてのパケットを読むことはできます。これが発生した場合は、wireshark-dev@wireshark.org まで Wireshark 開発者に知らせてください。そのトレースファイルが小さく、非センシティブなデータしか含まない場合は、忘れずにコピーをお送りください。

Lucent/Ascend 製品のサポートは、MAX および Pipeline シリーズの製品が出力するデバッグトレースに限られます。Wireshark は `wandsession`、`wandisplay`、`wannext`、`wdd` コマンドの出力を読み込めます。

Wireshark は、東芝の ISDN ルーター「Compact Router」シリーズ（TR-600 と TR-650）のダンプトレース出力も読み込めます。ルーターに telnet で接続し、`snoop dump` でダンプセッションを開始できます。

CoSine の L2 デバッグ出力も Wireshark で読み込めます。L2 デバッグ出力を取得するには、まず diags モードに入り、次に layer-2 カテゴリの下で `create-pkt-log-profile` と `apply-pkt-lozg-profile` コマンドを使用します。これらのコマンドの使い方の詳細は、`layer-2 create ?` または `layer-2 apply ?` で help コマンドを確認してください。

Lucent/Ascend、東芝、CoSine のトレースを Wireshark で使用するには、トレース出力をディスク上のファイルにキャプチャする必要があります。トレースはルーター内部で発生しており、ルーターはトレースをファイルに保存する手段を持っていません。Unix でこれを行う簡単な方法は、`telnet <ascend> | tee <outfile>` を実行することです。あるいは、システムに "script" コマンドがインストールされている場合は、telnet を含むシェルセッションをファイルに保存できます。たとえば、tracefile.out という名前のファイルにログを取るには:

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~



名前解決
---------------

Wireshark は、IPv4 および IPv6 パケットのデコード時に逆引きの名前解決を試みます。

Wireshark の使用中に名前解決を無効にしたい場合は、すべての名前解決を無効にするには `-n` オプションを付けて Wireshark を起動するか（MAC アドレスや TCP/UDP/SMTP ポート番号から名前への解決を含みます）、すべてのネットワーク層アドレス（IPv4、IPv6、IPX）の名前解決を無効にするには `-N mt` オプションを付けて起動します。

これをデフォルト設定にするには、Edit メニューの Preferences 項目で設定ダイアログを開き、「Name resolution」を選択して、該当する名前解決オプションをオフにし、「OK」をクリックします。



SNMP
----

Wireshark は SNMP パケットの基本的なデコードができます。さらに libsmi ライブラリを使って MIB ファイルを読み込み、そのファイル内の情報を利用して OID や変数バインディングの値をより分かりやすい形で表示する、より高度なデコードも可能です。CMake は、お使いのシステムに libsmi ライブラリがあるかどうかを自動的に判定します。libsmi ライブラリがあっても Wireshark に使用させたくない場合は、`-DENABLE_SMI=OFF` オプションを付けて cmake を実行してください。

バグの報告方法
-------------------

Wireshark は絶えず開発が続けられているため、使用中にバグに遭遇する可能性があります。バグは https://gitlab.com/wireshark/wireshark/-/issues で報告してください。
バグ報告には必ず以下を記入してください:

1. Wireshark のバグなら Help メニューの「About Wireshark」項目からの完全なビルド情報、または `wireshark -v` の出力、TShark のバグなら `tshark -v` の出力;

2. Linux でバグが発生した場合、使用していた Linux ディストリビューションとそのバージョン;

3. コマンドラインから Wireshark を実行した場合はその Wireshark の起動コマンド、TShark を実行した場合はその TShark の起動コマンド、およびバグが発生するまでに行った一連の操作。

バグが特定のトレースファイルによって引き起こされる場合は、バグの説明とともに必ずトレースファイルを添付してください。トレースファイルにセンシティブな情報（パスワードなど）が含まれる場合は、送信しないでください。

Wireshark が「segmentation violation」「bus error」「abort」などのエラーで異常終了し、UNIX のコアダンプファイルが生成された場合は、デバッガがインストールされていれば開発者を大いに助けることができます。スタックトレースは、お使いのデバッガ（この例では 'gdb'）、wireshark バイナリ、そして生成されたコアファイルを使って取得できます。gdb の 'backtrace' コマンドを使ってそれを行う例を以下に示します。

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

コアダンプファイルは、プラットフォームによっては（たとえば BSD 系システムでは）"core" ではなく "wireshark.core" という名前になることがあります。Wireshark ではなく TShark でコアダンプが得られた場合は、デバッガの最初の引数に "tshark" を使用してください。コアダンプは "tshark.core" という名前になることがあります。

ライセンス
-------

Wireshark は GNU GPLv2 の下で配布されています。ライセンスの全文については COPYING ファイルを参照してください。疑義が生じた場合、法的に拘束力を持つのは全文の方です。この説明は、GPLv2 に馴染みのない方のための便宜上のものにすぎません。

使用には制限がありません。ソースまたはバイナリ形式での配布に制限があります。

Wireshark の大部分は「GPL バージョン 2 以降」のライセンスで保護されています。一部のファイルは、GPLv2 と互換性のある異なるライセンスで保護されています。

顕著な例外として、Wireshark のソースとともに配布される一部のユーティリティは、それ自体では GPLv2 と直接互換性のない他のライセンスで保護されています。これは問題ありません。この方法でライセンスされているのはツールそのものだけであり、ツールの出力は派生物とはみなされないため、Wireshark による使用のために安全にライセンスできるからです。これらのツールの不完全な例としては:
 - pidl ユーティリティ（tools/pidl）は GPLv3+ の下でライセンスされています。

Wireshark の一部はライブラリとしてビルド・配布できます。これらの部分も引き続き GPL で保護されており、Lesser General Public License やその他のライセンスでは保護されていません。

Wireshark の全部または一部を独自のアプリケーションに統合し、それを公開またはリリースする場合、結合物は GPLv2 の条件の下でリリースしなければなりません。


免責事項
----------

この製品には、明示的か否かを問わず、いかなる保証もありません。
使用は自己責任で行ってください。


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>
