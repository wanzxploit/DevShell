[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

これは John the Ripper のコミュニティ拡張版、いわゆる "jumbo" バージョンです。
jumbo 開発者やユーザーコミュニティから大量のコード、ドキュメント、データが寄稿されています。jumbo には新しいコードが簡単に追加でき、品質要件も低いのですが、最近ではすべてのコントリビューションに相当程度の自動テストを課すようにしています。つまり、必ずしも「成熟」していない多くの機能を得られる代わりに、そのコードにはバグがあることを想定しておく必要があります。

John the Ripper のホームページは:

https://www.openwall.com/john/

このリリースや JtR 全般について何かコメントがある場合は、john-users メーリングリストに参加して投稿してください:

https://www.openwall.com/lists/john-users/

John the Ripper jumbo へのコントリビューションは、GitHub のプルリクエストを利用してください:

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

以下に John the Ripper コアの基本ドキュメントを示します。

---

##	John the Ripper パスワードクラッカー。

John the Ripper は高速なパスワードクラッカーで、現在は多くの種類の Unix、macOS、Windows、DOS、BeOS、OpenVMS（最後のものは寄稿パッチが必要）向けに提供されています。その主目的は、弱い Unix パスワードの検出です。さまざまな Unix 系システムで最もよく見られる複数の crypt(3) パスワードハッシュタイプに加え、Kerberos/AFS や Windows LM ハッシュ、さらに DES ベースの tripcodes が標準でサポートされており、"-jumbo" バージョンでは数百種類の追加ハッシュと暗号がサポートされています。


##	インストール方法。

システムに John をインストールする方法については [INSTALL](doc/INSTALL) を参照してください。


##	使い方。

John を実行するには、パスワードファイルを渡し、オプションでクラッキングモードを指定します。デフォルトのモード順序を使用し、"passwd" があなたのパスワードファイルのコピーであるとして、次のように実行します:

	john passwd

または、ワードリストモードのみに限定し、単語の変形ルールの使用を許可するには:

	john --wordlist=password.lst --rules passwd

クラックされたパスワードはターミナルに出力され、$JOHN/john.pot というファイルに保存されます（ドキュメントおよび John の設定ファイルにおいて、"$JOHN" は John の「ホームディレクトリ」を指します。実際にどのディレクトリになるかは John のインストール方法に依存します）。$JOHN/john.pot ファイルは、次回 John を実行する際に、すでにクラック済みのパスワードハッシュを読み込まないためにも使用されます。

クラック済みのパスワードを取得するには、次を実行します:

	john --show passwd

クラック中に、ステータス表示のため任意のキーを押すか、セッションを中断してその状態をファイルに保存する（デフォルトでは $JOHN/john.rec）ために 'q' または Ctrl-C を押すことができます。John が最初の Ctrl-C を処理し終わる前に再度 Ctrl-C を押すと、John は保存せずに直ちに中断します。デフォルトでは、状態は 10 分ごとにも保存されるため、クラッシュした場合でも復旧できます。

中断されたセッションを再開するには、次を実行します:

	john --restore

これらは John でできることの最も基本的な部分にすぎません。コマンドラインオプションの完全な一覧や、より複雑な使用例については、それぞれ OPTIONS と EXAMPLES を参照してください。

なお、John の「バイナリ」（プリコンパイル済み）ディストリビューションには、"john" だけでなく代替の実行ファイルが含まれている場合があります。複数の CPU や CPU コアを活用するための "john-omp" など、システムに最も適した実行ファイルを選ぶ必要があるかもしれません。


##	機能。

John the Ripper は、機能の豊富さと速度の両方を実現するよう設計されています。複数のクラッキングモードを 1 つのプログラムに組み合わせており、特定のニーズに合わせて完全に設定可能です（C 言語のサブセットをサポートする内蔵コンパイラを使って、独自のクラッキングモードを定義することさえできます）。また、John は複数の異なるプラットフォーム向けに提供されているため、どこでも同じクラッカーを使用できます（他のプラットフォームで開始したクラッキングセッションを続行することさえ可能です）。

標準設定で、John は以下の Unix crypt(3) ハッシュタイプをサポートし（かつ自動検出し）ます: 伝統的な DES ベース、"bigcrypt"、BSDI 拡張 DES ベース、FreeBSD の MD5 ベース（Linux および Cisco IOS でも使用されています）、OpenBSD の Blowfish ベース（現在は一部の Linux ディストリビューションでも使用され、最近のバージョンの Solaris でもサポートされています）。標準でサポートされているものには、Kerberos/AFS と Windows LM（DES ベース）ハッシュ、および DES ベースの tripcodes も含まれます。

glibc 2.7+ を備えた Linux ディストリビューションで実行する場合、John 1.7.6+ はさらに SHA-crypt ハッシュをサポートし（自動検出もします。これは実際に最近のバージョンの Fedora と Ubuntu で使用されています）、オプションで OpenMP 並列化に対応しています（GCC 4.2+ が必要で、Makefile の冒頭付近にある適切な OMPFLAGS 行のコメントを外して、コンパイル時に明示的に有効化する必要があります）。

同様に、最近のバージョンの Solaris 上で実行する場合、John 1.7.6+ は SHA-crypt と SunMD5 ハッシュをサポートし、自動検出します。これにもオプションの OpenMP 並列化があります（GCC 4.2+ または最近の Sun Studio が必要で、Makefile の冒頭付近にある適切な OMPFLAGS 行のコメントを外してコンパイル時に明示的に有効化し、さらに実行時に OMP_NUM_THREADS 環境変数を希望のスレッド数に設定する必要があります）。

"-jumbo" バージョンは、数百種類の追加のハッシュおよび暗号タイプのサポートを追加します。これには、SHA-crypt と SunMD5 の高速な内蔵実装、Windows NTLM（MD4 ベース）パスワードハッシュ、さまざまな macOS / Mac OS X ユーザーパスワードハッシュ、raw MD5、SHA-1、SHA-256、SHA-512 などの高速ハッシュ（これらは歴史的に多くの「Web アプリケーション」がパスワードに誤って使用してきたものです）、さまざまなその他の「Web アプリケーション」パスワードハッシュ、さまざまな SQL および LDAP サーバーのパスワードハッシュ、その他多数のハッシュタイプに加え、SSH 秘密鍵、S/Key の skeykeys ファイル、Kerberos TGT、macOS の .dmg ファイルや「スパースバンドル」のような暗号化ファイルシステム、ZIP（古典的な PKZIP および WinZip/AES）、RAR、7z などの暗号化アーカイブ、PDF や Microsoft Office のような暗号化文書ファイルなど、ハッシュ以外の多くのものが含まれます。そしてこれらはほんの一例です。これらの比較的大きなファイルをクラックのために読み込むには、まず対応する同梱の *2john プログラムを使用し、その出力を JtR -jumbo に渡す必要があります。


##	グラフィカルユーザーインターフェース (GUI)。

John the Ripper には公式 GUI である Johnny があります。

Johnny は JtR コアを中心に設計されていますが、すべての基本機能は jumbo を含むすべてのバージョンで動作するはずです。

Johnny は独立したプログラムであるため、使用するには John the Ripper がインストールされている必要があります。

Johnny とそのリリースの詳細情報は wiki を参照してください:

https://openwall.info/wiki/john/johnny


##	ドキュメント。

残りのドキュメントは個別のファイルにあります。推奨の読む順序で以下に示します:

* [INSTALL](doc/INSTALL) - インストール手順
* [OPTIONS](doc/OPTIONS) - コマンドラインオプションと追加ユーティリティ
* [MODES](doc/MODES) - クラッキングモード: その概要
* [CONFIG](doc/CONFIG) (*) - カスタマイズ方法
* [RULES](doc/RULES) (*) - ワードリストルールの構文
* [EXTERNAL](doc/EXTERNAL) (*) - 外部モードの定義
* [EXAMPLES](doc/EXAMPLES) - 使用例 - 強く推奨
* [FAQ](doc/FAQ) - ご想像のとおり FAQ
* [CHANGES](doc/CHANGES) (*) - 変更履歴
* [CONTACT](doc/CONTACT) (*) - 作者への連絡方法やその他のサポートの入手方法
* [CREDITS](doc/CREDITS) (*) - クレジット
* [LICENSE](doc/LICENSE) - 著作権とライセンス条項
* [COPYING](doc/COPYING) - 上記 LICENSE で参照されている GNU GPL バージョン 2

(*) ほとんどのユーザーはこれらを読み飛ばしても問題ありません。

jumbo の "doc" ディレクトリには追加のドキュメントファイルが多数あるので、そちらもぜひ一読してください。

それでは、よい読書を！
