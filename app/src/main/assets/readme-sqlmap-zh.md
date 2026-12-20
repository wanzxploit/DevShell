# sqlmap

[![.github/workflows/tests.yml](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml/badge.svg)](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml) [![Python 2.7|3.x](https://img.shields.io/badge/python-2.7|3.x-yellow.svg)](https://www.python.org/) [![License](https://img.shields.io/badge/license-GPLv2-red.svg)](https://raw.githubusercontent.com/sqlmapproject/sqlmap/master/LICENSE) [![x](https://img.shields.io/badge/x-@sqlmap-blue.svg)](https://x.com/sqlmap)

sqlmap 是一款开源渗透测试工具，可自动化检测和利用 SQL 注入漏洞并接管数据库服务器的全过程。它配备了强大的检测引擎，为顶级渗透测试人员提供了众多小众功能，并带有大量开关选项，涵盖数据库指纹识别、从数据库中提取数据、访问底层文件系统，以及通过带外连接在操作系统上执行命令等。

截图
----

![Screenshot](https://raw.github.com/wiki/sqlmapproject/sqlmap/images/sqlmap_screenshot.png)

您可以在 wiki 上访问[截图合集](https://github.com/sqlmapproject/sqlmap/wiki/Screenshots)，其中演示了部分功能。

安装
----

您可以点击[这里](https://github.com/sqlmapproject/sqlmap/tarball/master)下载最新的 tarball，或点击[这里](https://github.com/sqlmapproject/sqlmap/zipball/master)下载最新的 zipball。

更推荐的做法是克隆 [Git](https://github.com/sqlmapproject/sqlmap) 仓库来下载 sqlmap：

    git clone --depth 1 https://github.com/sqlmapproject/sqlmap.git sqlmap-dev

sqlmap 开箱即用，可在任何平台上运行于 **2.7** 和 **3.x** 版本的 [Python](https://www.python.org/download/)。

用法
----

要获取基本选项和开关的列表，请使用：

    python sqlmap.py -h

要获取全部选项和开关的列表，请使用：

    python sqlmap.py -hh

您可以[在这里](https://asciinema.org/a/46601)查看一个运行示例。
要了解 sqlmap 的能力概览、受支持的功能列表，以及所有选项和开关的说明（附示例），建议您查阅[用户手册](https://github.com/sqlmapproject/sqlmap/wiki/Usage)。

链接
----

* 主页：https://sqlmap.org
* 下载：[.tar.gz](https://github.com/sqlmapproject/sqlmap/tarball/master) 或 [.zip](https://github.com/sqlmapproject/sqlmap/zipball/master)
* 提交记录 RSS 订阅：https://github.com/sqlmapproject/sqlmap/commits/master.atom
* 问题追踪器：https://github.com/sqlmapproject/sqlmap/issues
* 用户手册：https://github.com/sqlmapproject/sqlmap/wiki
* 常见问题（FAQ）：https://github.com/sqlmapproject/sqlmap/wiki/FAQ
* X：[@sqlmap](https://x.com/sqlmap)
* 演示：[https://www.youtube.com/user/inquisb/videos](https://www.youtube.com/user/inquisb/videos)
* 练习场：https://sekumart.sekuripy.hr
* 研究：https://www.sekuripy.hr/labs/sqlmap/#research
* 截图：https://github.com/sqlmapproject/sqlmap/wiki/Screenshots

翻译版本
----

* [Arabic](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ar-AR.md)
* [Bengali](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bn-BD.md)
* [Bulgarian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bg-BG.md)
* [Chinese](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-zh-CN.md)
* [Croatian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-hr-HR.md)
* [Dutch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-nl-NL.md)
* [French](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fr-FR.md)
* [Georgian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ka-GE.md)
* [German](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-de-DE.md)
* [Greek](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-gr-GR.md)
* [Hindi](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-in-HI.md)
* [Indonesian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-id-ID.md)
* [Italian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-it-IT.md)
* [Japanese](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ja-JP.md)
* [Korean](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ko-KR.md)
* [Kurdish (Central)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ckb-KU.md)
* [Persian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fa-IR.md)
* [Polish](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pl-PL.md)
* [Portuguese](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pt-BR.md)
* [Russian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ru-RU.md)
* [Serbian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-rs-RS.md)
* [Slovak](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-sk-SK.md)
* [Spanish](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-es-MX.md)
* [Turkish](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-tr-TR.md)
* [Ukrainian](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-uk-UA.md)
* [Vietnamese](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-vi-VN.md)
