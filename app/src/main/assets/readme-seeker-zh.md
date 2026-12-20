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
  <b>提供以下语言版本</b>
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

Seeker 背后的理念很简单：就像我们通过托管钓鱼页面来获取凭据一样，为什么不托管一个像许多流行的基于位置的网站那样请求你的位置信息的虚假页面呢？更多内容请阅读 <a href="https://thewhiteh4t.github.io"> thewhiteh4t 的博客 </a>。Seeker 托管一个请求位置权限的虚假网站，如果目标允许了该权限，我们就可以获取：

* 经度
* 纬度
* 精确度
* 海拔 - 并非总是可用
* 方向 - 仅在用户移动时可用
* 速度 - 仅在用户移动时可用

除了位置信息之外，我们无需任何权限即可获取**设备信息**：

* 通过 Canvas 指纹识别获取的唯一 ID
* 设备型号 - 并非总是可用
* 操作系统
* 平台
* CPU 核心数 - 近似结果
* 内存容量 - 近似结果
* 屏幕分辨率
* GPU 信息
* 浏览器名称和版本
* 公网 IP 地址
* 本地 IP 地址
* 本地端口

在收到上述信息之后，还会执行**自动 IP 地址侦察**。

**本工具只是一个概念验证，仅用于教育目的。Seeker 展示了恶意网站能够收集关于你和你的设备的哪些数据，以及为什么你不应该随意点击链接并允许位置等关键权限。**

## 这与 IP 地理定位有何不同

* 其他工具和服务提供的是 IP 地理定位，这完全不准确，它给出的并不是目标的位置，而是 ISP 的大致位置。

* Seeker 使用 HTML API 获取位置权限，然后利用设备中的 GPS 硬件获取经度和纬度，因此 Seeker 在智能手机上效果最佳；如果设备没有 GPS 硬件（例如笔记本电脑），Seeker 会回退到 IP 地理定位，或者查找缓存的坐标。

* 通常，如果用户接受了位置权限，所获信息的精确度可达**约 30 米**

* 精确度取决于多种你可能无法控制的因素，例如：
  * 设备 - 在笔记本电脑或 GPS 损坏的手机上无法工作
  * 浏览器 - 某些浏览器会屏蔽 JavaScript
  * GPS 校准 - 如果 GPS 未校准，结果可能不准确，这种情况非常常见

## 模板

可用模板：

* NearYou
* Google Drive（由 @Akaal_no_one 建议）
* WhatsApp（由 @Dazmed707 建议）
* Telegram
* Zoom（由 @a7maadf 制作）
* Google reCAPTCHA（由 @MrEgyptian 制作）

创建你自己的模板吧！
本文 [how-to](./createTemplate.md) 说明了让你创建模板的步骤。

模板做好之后，**别忘了通过 PR（拉取请求）把它提交给社区**

## 已在以下平台测试：

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## 安装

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

若要以隧道模式运行，请在终端中运行以下命令安装 ngrok：
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## 用法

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

## 本地隧道
使用
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
作为 ngrok 的替代方案

## 演示

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
