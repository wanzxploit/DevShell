# hound 🐶
Hound 是一款简单轻量的信息收集工具，可捕获精确的 GPS 坐标
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# 什么是 Hound？
<p>Hound 是一款可以利用 PHP 服务器远程捕获目标设备精确 GPS 坐标的工具，还能获取系统和 ISP 的基本信息。这款工具在信息收集方面非常有用。您可以获取目标设备的以下信息</p>
<ul>
  <li>经度</li>
  <li>纬度</li>
  <li>设备型号</li>
  <li>操作系统</li>
  <li>CPU 核心数</li>
  <li>屏幕分辨率</li>
  <li>User agent</li>
  <li>公网 IP 地址</li>
  <li>浏览器名称</li>
  <li>ISP 信息</li>
</ul>

## 功能特性
  <p>该工具提供了丰富的特性和功能，包括：</p>
    <ul>
  <li>捕获精确的 GPS 位置</li>
  <li>自动化数据收集</li>
   <li>用户友好的界面</li>
</ul>

## 本工具已在以下平台测试：
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## 安装与依赖要求
<p>本工具需要 PHP 来运行 Web 服务器，需要 wget 和 unzip 来下载并解压 cloudflare。请先在终端运行以下命令</p>

```
apt-get -y install php unzip git wget
```

## 安装（Kali Linux/Termux）：

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## 更新日志：
版本 0.2：移除 Ngrok 并更新 cloudflared 隧道

### 视频演示
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### 观看更多视频请订阅 <a href="http://youtube.com/techchipnet">TechChip YouTube 频道</a>
<p>Hound 的创建目的是辅助渗透测试，对于任何滥用或非法用途概不负责。</p>
致谢 - 聊天机器人模板：Masud Rana
