Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap 依据一份自定义许可证发布，该许可证基于 GPLv2（但与其不兼容）。
Nmap 许可证允许最终用户免费使用，我们也为希望在其产品中重新分发
Nmap 技术的公司提供商业许可证。完整细节请参阅
[Nmap 版权与许可说明](https://nmap.org/book/man-legal.html)。

本软件的最新版本以及适用于 Windows、macOS 和 Linux（RPM）的
二进制安装程序可从
[Nmap.org](https://nmap.org/download.html) 获取。

完整的文档也可以
[在 Nmap.org 网站上](https://nmap.org/docs.html)找到。

问题和建议可以发送至
[Nmap-dev 邮件列表](https://nmap.org/mailman/listinfo/dev)。

安装
----------
理想情况下，您应该只需输入：

    ./configure
    make
    make install

有关编译、安装和卸载的更深入说明，请阅读 Nmap.org 上的
[Nmap 安装指南](https://nmap.org/book/install.html)。

使用 Nmap
----------
Nmap 功能众多，但上手非常简单，只需运行 `nmap
scanme.nmap.org` 即可。不带任何参数运行 `nmap` 会给出一份
最常用选项的有用列表，这些选项在[手册页](https://nmap.org/book/man.html)中有深入讨论。偏好图形界面的
用户可以使用随附的 [Zenmap 前端](https://nmap.org/zenmap/)。

参与贡献
------------
有关提交错误报告以及为 Nmap 项目做贡献的信息，请参阅
[HACKING](HACKING) 和 [CONTRIBUTING.md](CONTRIBUTING.md)
文件。
