# Binwalk v3

これは Binwalk ファームウェア解析ツールの更新版で、速度と精度のために Rust で書き直されました。

![binwalk v3](images/binwalk_animated.svg)

## 何ができるの?

Binwalk は、他のファイルの中に埋め込まれたファイルやデータを識別し、オプションでそれらを抽出できます。

主な用途はファームウェア解析ですが、[幅広い種類](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures)のファイルやデータタイプをサポートしています。

[エントロピー解析](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs)によって、未知の圧縮や暗号化を特定する助けにもなります!

Binwalk はカスタマイズして、自分の Rust プロジェクトに[組み込む](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library)こともできます。

## 入手方法

Binwalk とすべての依存関係をインストールする最も簡単な方法は、[Docker イメージをビルドする](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image)ことです。

Rust のパッケージマネージャー経由で Binwalk を[インストールする](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation)こともできます。

または、[ソースからコンパイルする](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)こともできます!

## 使い方は?

使い方は _**シンプル**_ で、解析は _**高速**_ 、結果は _**詳細**_ です:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

より高度なオプションについては `--help` を使うか、[Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) を参照してください!