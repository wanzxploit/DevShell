Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap は GPLv2 を基にした（ただし GPLv2 とは互換性のない）カスタムライセンスの下でリリースされています。Nmap ライセンスはエンドユーザーによる無料での利用を認めており、また、Nmap の技術を自社製品に同梱して再配布したい企業向けに商用ライセンスも提供しています。詳細については [Nmap の著作権とライセンス](https://nmap.org/book/man-legal.html) を参照してください。

本ソフトウェアの最新版、および Windows、macOS、Linux (RPM) 用のバイナリインストーラーは
[Nmap.org](https://nmap.org/download.html) から入手できます。

完全なドキュメントも
[Nmap.org のウェブサイト](https://nmap.org/docs.html)で公開されています。

質問や提案は
[Nmap-dev メーリングリスト](https://nmap.org/mailman/listinfo/dev)までお送りください。

インストール
----------
理想的には、次のように入力するだけで済むはずです:

    ./configure
    make
    make install

コンパイル、インストール、アンインストールについてさらに詳しい説明は、Nmap.org の
[Nmap インストールガイド](https://nmap.org/book/install.html)をお読みください。

Nmap の使い方
----------
Nmap には多くの機能がありますが、使い始めは `nmap
scanme.nmap.org` を実行するだけと簡単です。パラメータなしで `nmap` を実行すると、
最もよく使われるオプションの便利な一覧が表示されます。これらのオプションについては
[man ページ](https://nmap.org/book/man.html)で詳しく説明されています。グラフィカル
インターフェースを好むユーザーは、付属の [Zenmap フロントエンド](https://nmap.org/zenmap/)
を利用できます。

コントリビュート
----------
バグレポートの提出方法や Nmap プロジェクトへの貢献方法については、
[HACKING](HACKING) ファイルと [CONTRIBUTING.md](CONTRIBUTING.md) ファイルを
参照してください。