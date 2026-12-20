<p align="center"><img src="https://i.imgur.com/DIpuNTI.jpg"></p>

<p align="center">
    <a href="https://twitter.com/thewhiteh4t">
      <img src="https://img.shields.io/badge/-TWITTER-black?logo=twitter&style=for-the-badge">
    </a>
    &nbsp;
    <a href="https://twc1rcle.com/">
      <img src="https://img.shields.io/badge/-THE WHITE CIRCLE-black?logo=&style=for-the-badge">
    </a>
    &nbsp;
    <a href="https://thewhiteh4t.github.io/">
      <img src="https://img.shields.io/badge/-BLOG-black?logo=dialogflow&style=for-the-badge">
    </a>
</p>

<p align="center">
  <br>
  <b>対応言語</b>
  <br>
  <img src="https://i.imgur.com/1wJVDV5.png">
</p>

<p>
  <a style="margin-right: 10px;" href="https://github.com/thewhiteh4t/seeker#installation">
    <img src="https://dabuttonfactory.com/button.png?t=INSTALL&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
  <a style="margin-right: 10px;" href="https://github.com/thewhiteh4t/seeker#usage">
    <img src="https://dabuttonfactory.com/button.png?t=USAGE&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
  <a href="https://github.com/thewhiteh4t/seeker#demo">
    <img src="https://dabuttonfactory.com/button.png?t=DEMO&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
</p>

Seeker の背後にあるコンセプトはシンプルです。フィッシングページをホストして認証情報を取得するのと同じように、多くの人気の位置情報ベースのサイトと同じように位置情報を要求する偽ページをホストしてはどうか、というものです。詳しくは <a href="https://thewhiteh4t.github.io"> thewhiteh4t のブログ </a> をご覧ください。Seeker は位置情報の許可を求める偽サイトをホストし、ターゲットが許可すれば、以下を取得できます:

* 経度
* 緯度
* 正確度（精度）
* 高度 - 常に取得できるとは限りません
* 方位 - ユーザーが移動している場合にのみ取得可能
* 速度 - ユーザーが移動している場合にのみ取得可能

位置情報に加えて、許可なしで **デバイス情報** も取得できます:

* Canvas フィンガープリントによる一意の ID
* デバイスの型番 - 常に取得できるとは限りません
* オペレーティングシステム
* プラットフォーム
* CPU コア数 - 概算値
* RAM 容量 - 概算値
* 画面解像度
* GPU 情報
* ブラウザーの名前とバージョン
* パブリック IP アドレス
* ローカル IP アドレス
* ローカルポート

上記の情報を受信した後、**IP アドレスの自動レコネッサンス** が実行されます。

**このツールは概念実証（Proof of Concept）であり、教育目的のみを意図しています。Seeker は、悪意のある Web サイトがあなたとあなたのデバイスについてどのようなデータを収集できるか、そしてなぜ見知らぬリンクをクリックして位置情報などの重要な許可を与えるべきではないかを示します。**

## IP 位置情報特定（IP GeoLocation）との違い

* 他のツールやサービスが提供する IP 位置情報特定はまったく正確ではなく、ターゲットの位置を示すものではなく、ISP のおおよその位置を示します。

* Seeker は HTML API を使用して位置情報の許可を取得し、デバイスに搭載されている GPS ハードウェアを使って経度と緯度を取得します。そのため Seeker はスマートフォンで最もよく機能します。ラップトップのように GPS ハードウェアが存在しない場合、Seeker は IP 位置情報特定にフォールバックするか、キャッシュされた座標を探します。

* 一般的に、ユーザーが位置情報の許可を承認した場合、受信した情報の正確度は **約 30 メートルの精度** です

* 正確度は、制御できるかどうかに関係なく複数の要因に依存します:
  * デバイス - GPS が壊れているラップトップやスマートフォンでは動作しません
  * ブラウザー - 一部のブラウザーは JavaScript をブロックします
  * GPS のキャリブレーション - GPS が調整されていないと不正確な結果になることがあり、これは非常に一般的です

## テンプレート

利用可能なテンプレート:

* NearYou
* Google Drive（@Akaal_no_one による提案）
* WhatsApp（@Dazmed707 による提案）
* Telegram
* Zoom（@a7maadf 作）
* Google reCAPTCHA（@MrEgyptian 作）

自分のテンプレートを作成しましょう！
テンプレートを作成する手順はこの [ハウツー](./createTemplate.md) に記載されています

テンプレートが完成したら、**PR（プルリクエスト）でぜひコミュニティに提案してください**

## 動作確認済み環境:

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## インストール

### Kali Linux / Arch Linux / Ubuntu / Fedora / Parrot OS / Termux

```bash
git clone https://github.com/thewhiteh4t/seeker.git
cd seeker/
chmod +x install.sh
./install.sh
```

### BlackArch Linux

```bash
sudo pacman -S seeker
```

### Docker

```bash
docker pull thewhiteh4t/seeker
```

### OSX
```bash
git clone https://github.com/thewhiteh4t/seeker.git
cd seeker/
python3 seeker.py
````

トンネルモードで実行するには、ターミナルでこのコマンドを実行して ngrok をインストールしてください:
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## 使い方

```bash
python3 seeker.py -h

usage: seeker.py [-h] [-k KML] [-p PORT] [-u] [-v] [-t TEMPLATE] [-d] [--telegram token:chatId] [--webhook WEBHOOK]

options:
  -h, --help                            show this help message and exit
  -k KML, --kml KML                     KML filename
  -p PORT, --port PORT                  Web server port [ Default : 8080 ]
  -u, --update                          Check for updates
  -v, --version                         Prints version
  -t TEMPLATE, --template TEMPLATE      Auto choose the template with the given index
  -d, --debugHTTP                       Disable auto http --> https redirection for testing purposes 
                                        (only works for the templates having index_temp.html file)
  --telegram                            Send info to a telegram bot, provide telegram token and chat to use
                                        format = token:chatId separated by a colon
  --webhook                             Send events to a webhook endpoint to be processed
                                        Note : endpoint must be unauthenticated and accept POST request

#########################
# Environment Variables #
#########################

Some of the options above can also be enabled via environment variables, to ease deployment.
Other parameters can be provided via environment variables to avoid interactive mode.

Variables:
  DEBUG_HTTP            Same as -d, --debugHTTP
  PORT                  Same as -p, --port
  TEMPLATE              Same as -t, --template
  TITLE                 Provide the group title or the page title
  REDIRECT              Provide the URL to redirect the user to, after the job is done
  IMAGE                 Provide the image to use, can either be remote (http or https) or local
                        Note : Remote image will be downloaded locally during the startup
  DESC                  Provide the description of the item (group or webpage depending on the template)
  SITENAME              Provide the name of the website
  DISPLAY_URL           Provide the URL to display on the page
  MEM_NUM               Provide the number of group membres (Telegram so far)
  ONLINE_NUM            Provide the number of the group online members (Telegram so far)
  TELEGRAM              Provide telegram token and chat to use to send info to a telegram bot
                        format = token:chatId separated by a colon
  WEBHOOK               Provide the webhook url to forward the events to 
                        Note : endpoint should be unauthenticated and accept POST method
                        

##################
# Usage Examples #
##################

# Step 1 : In first terminal
$ python3 seeker.py

# Step 2 : In second terminal start a tunnel service such as ngrok
$ ./ngrok http 8080

###########
# Options #
###########

# Ouput KML File for Google Earth
$ python3 seeker.py -k <filename>

# Use Custom Port
$ python3 seeker.py -p 1337
$ ./ngrok http 1337

# Pre-select a specific template
$ python3 seeker.py -t 1

################
# Docker Usage #
################

# Step 1
$ docker network create ngroknet

# Step 2
$ docker run --rm -it --net ngroknet --name seeker thewhiteh4t/seeker

# Step 3
$ docker run --rm -it --net ngroknet --name ngrok wernight/ngrok ngrok http seeker:8080
```

## ローカルトンネル
ngrok の代わりに、
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
を利用できます

## デモ

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
