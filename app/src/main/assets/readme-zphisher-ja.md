<!-- Zphisher -->

<p align="center">
  <img src=".github/misc/logo.png">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-2.3.5-green?style=for-the-badge">
  <img src="https://img.shields.io/github/license/htr-tech/zphisher?style=for-the-badge">
  <img src="https://img.shields.io/github/stars/htr-tech/zphisher?style=for-the-badge">
  <img src="https://img.shields.io/github/issues/htr-tech/zphisher?color=red&style=for-the-badge">
  <img src="https://img.shields.io/github/forks/htr-tech/zphisher?color=teal&style=for-the-badge">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Author-htr--tech-blue?style=flat-square">
  <img src="https://img.shields.io/badge/Open%20Source-Yes-darkgreen?style=flat-square">
  <img src="https://img.shields.io/badge/Maintained%3F-Yes-lightblue?style=flat-square">
  <img src="https://img.shields.io/badge/Written%20In-Bash-darkcyan?style=flat-square">
  <img src="https://hits.seeyoufarm.com/api/count/incr/badge.svg?url=https%3A%2F%2Fgithub.com%2Fhtr-tech%2Fzphisher&title=Visitors&edge_flat=false"/></a>
</p>

<p align="center"><b>初心者にも優しい、30以上のテンプレートを備えた自動フィッシングツール。</b></p>

##

<h3><p align="center">免責事項</p></h3>

<i><b>Zphisher</b> に関連するいかなる行為や活動も、すべて利用者自身の責任となります。このツールキットの悪用は、該当者に対して<b>刑事告訴</b>が行われる原因となり得ます。このツールキットを悪用して法律を破った個人に刑事告訴が行われた場合であっても、<b>本プロジェクトの貢献者は一切の責任を負いません</b>。

<b>このツールキットには、ソーシャルメディアにとって潜在的に有害または危険となり得る素材が含まれています</b>。アクセス、使用、その他誤った形で利用する前に、お住まいの州/国の法律を確認してください。

<b>このツールは教育目的のみを意図して作成されています</b>。ここに含まれる内容で法律に違反する行為を試みてはいけません。<b>もしそういう意図なら、今すぐここから立ち去ってください</b>!

このツールが示すのは「フィッシングがどう機能するか」だけです。<b>誰かのソーシャルメディアへの不正アクセスを得るためにこの情報を悪用してはいけません</b>。ただし、自己責任において試すことは可能です。</i>

##

### 特徴

- 最新かつ更新済みのログインページ。
- 初心者にも優しい設計
- 複数のトンネリングオプション
  - Localhost
  - Cloudflared
  - LocalXpose
- URLマスキング対応
- Docker対応

##

### インストール

- このリポジトリをクローンするだけ -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- クローンしたディレクトリに移動し、`zphisher.sh` を実行します -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- 初回起動時に依存関係が自動的にインストールされ、これだけで ***Zphisher*** のインストールは完了です。

##

### インストール (Termux)
tur-repo を使えば、Termux に zphisher を簡単にインストールできます
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### 注意 :
***Termux はハッキングを推奨していません*** 。そのため、*zphisher* に関連する話題を Termux のディスカッショングループで議論しないでください。詳細はこちら : [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### ".deb" ファイルによるインストール

- [**最新リリース**](https://github.com/htr-tech/zphisher/releases/latest) から `.deb` ファイルをダウンロードします
- ***termux*** を使用している場合は `*_termux.deb` をダウンロードしてください

- 次のコマンドで `.deb` ファイルをインストールします
  ```
  apt install <your path to deb file>
  ```
  または
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### Docker で実行

- Docker イメージミラー:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- ラッパースクリプト [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh) を使う方法

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- 一時的なコンテナ

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - `auth` ディレクトリをマウントすることを忘れないでください。

##

<details>
  <summary><h3>依存関係</h3></summary>

<b>Zphisher</b> が正しく動作するには、次のプログラムが必要です -
- `git`
- `curl`
- `php`

> すべての依存関係は、**Zphisher** を初めて実行したときに自動的にインストールされます。
</details>

<details>
  <summary><h3>動作確認済み環境</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: 動作の流れ ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### 開発者を見つけるには:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *すべての貢献者の皆様に感謝します*:

<table>
  <tr align="center">
    <td><a href="https://github.com/1RaY-1"><img src="https://avatars.githubusercontent.com/u/78962948?s=100" /><br /><sub><b>1RaY-1</b></sub></a></td>
    <td><a href="https://github.com/adi1090x"><img src="https://avatars.githubusercontent.com/u/26059688?s=100" /><br /><sub><b>Aditya Shakya</b></sub></a></td>
    <td><a href="https://github.com/AliMilani"><img src="https://avatars.githubusercontent.com/u/59066012?s=100" /><br /><sub><b>Ali Milani</b></sub></a></td>
    <td><a href="https://github.com/Meht-evaS"><img src="https://avatars.githubusercontent.com/u/57435273?s=100" /><br /><sub><b>AmnesiA</b></sub></a></td>
    <td><a href="https://github.com/KasRoudra"><img src="https://avatars.githubusercontent.com/u/78908440?s=100" /><br /><sub><b>KasRoudra</b></sub></a></td>
   <td><a href="https://github.com/MoisesTapia"><img src="https://avatars.githubusercontent.com/u/28166400?s=100" /><br /><sub><b>Moises Tapia</b></sub></a></td>
  </tr>
  <tr align="center">
   <td><a href="https://github.com/E343IO"><img src="https://avatars.githubusercontent.com/u/74646789?s=100" /><br /><sub><b>Mr.Derek</b></sub></a></td>
    <td><a href="https://github.com/BDhackers009"><img src="https://avatars.githubusercontent.com/u/67186139?s=100" /><br /><sub><b>Mustakim Ahmed</b></sub></a></td>
    <td><a href="https://github.com/sepp0"><img src="https://avatars.githubusercontent.com/u/36642137?s=100" /><br /><sub><b>sepp0</b></sub></a></td>
    <td><a href="https://github.com/TripleHat"><img src="https://avatars.githubusercontent.com/u/68332137?s=100" /><br /><sub><b>TripleHat</b></sub></a></td>
    <td><a href="https://github.com/Yisus7u7"><img src="https://avatars.githubusercontent.com/u/64093255?s=100" /><br /><sub><b>Yisus7u7</b></sub></a></td>
  </tr>
<table>

<!-- // -->