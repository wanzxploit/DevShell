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

<p align="center"><b>一款对新手友好、内置 30+ 模板的自动化钓鱼工具。</b></p>

##

<h3><p align="center">免责声明</p></h3>

<i>任何与 <b>Zphisher</b> 相关的行为或活动均由您本人自行负责。滥用本工具包可能导致相关人员被提起<b>刑事指控</b>。如果有人滥用本工具包实施违法行为而面临刑事指控，<b>本项目贡献者概不负责</b>。

<b>本工具包包含的内容可能对社交媒体具有潜在的危害性或危险性</b>。在访问、使用或以任何错误方式利用本工具之前，请先了解您所在省/国家的相关法律。

<b>本工具仅供教育目的而制作</b>。请勿尝试使用本工具包中的任何内容触犯法律。<b>如果您怀有这种意图，请立即离开</b>！

它仅用于演示"钓鱼攻击是如何运作的"。<b>请勿滥用这些信息去未经授权地访问他人的社交媒体</b>。不过，您可以自担风险进行尝试。</i>

##

### 功能特性

- 最新且持续更新的登录页面。
- 对新手友好
- 多种隧道选项
  - Localhost
  - Cloudflared
  - LocalXpose
- 支持 URL 伪装
- 支持 Docker

##

### 安装

- 只需克隆本仓库 -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- 然后进入克隆得到的目录并运行 `zphisher.sh` -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- 首次启动时会自动安装依赖项，到此 ***Zphisher*** 就安装完成了。

##

### 安装（Termux）
您可以通过 tur-repo 轻松地在 Termux 中安装 zphisher
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### 注意事项 ：
***Termux 不鼓励黑客行为*** .. 因此请勿在任何 Termux 讨论群中讨论与 *zphisher* 相关的任何内容。详情请查看：[wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### 通过 ".deb" 文件安装

- 从 [**Latest Release**](https://github.com/htr-tech/zphisher/releases/latest) 下载 `.deb` 文件
- 如果您使用的是 ***termux***，请下载 `*_termux.deb`

- 执行以下命令安装 `.deb` 文件
  ```
  apt install <your path to deb file>
  ```
  或者
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### 在 Docker 上运行

- Docker 镜像源：
  - **DockerHub** ：
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** ：
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- 使用包装脚本 [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- 临时容器

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - 请记得挂载 `auth` 目录。

##

<details>
  <summary><h3>依赖项</h3></summary>

<b>Zphisher</b> 需要以下程序才能正常运行 -
- `git`
- `curl`
- `php`

> 首次运行 **Zphisher** 时，所有依赖项都会自动安装。
</details>

<details>
  <summary><h3>已测试平台</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: 工作流程 ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### 在这里找我：
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *感谢所有贡献者*：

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
