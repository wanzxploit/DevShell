[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

这是 John the Ripper 的社区增强版，即 "jumbo" 版本。
它包含大量由 jumbo 开发者和用户社区贡献的代码、
文档和数据。向 jumbo 添加新代码很容易，质量要求也不高，
不过最近我们已开始对所有贡献进行相当多的自动化测试。
这意味着你会获得大量未必"成熟"的功能，这也意味着
这些代码中的 bug 在所难免。

John the Ripper 主页为：

https://www.openwall.com/john/

如果你对本版本或 JtR 有任何意见，请加入 john-users 邮件列表并在其中发帖：

https://www.openwall.com/lists/john-users/

如需为 John the Ripper jumbo 做出贡献，请使用 GitHub 上的拉取请求：

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

以下收录了 John the Ripper 核心的基础文档。

---

##	John the Ripper 密码破解器。

John the Ripper 是一款快速的密码破解工具，目前可用于
多种 Unix 变体、macOS、Windows、DOS、BeOS 和 OpenVMS（后者
需要应用社区贡献的补丁）。它的主要用途是检测弱
Unix 密码。除了各种 Unix 变体中最常见的几种 crypt(3) 密码哈希类型外，
开箱即用还支持
Kerberos/AFS 和 Windows LM 哈希，以及基于 DES 的 tripcodes，此外
"-jumbo" 版本还支持数百种其他哈希和加密算法。


##	如何安装。

有关在你的系统上安装 John 的信息，请参见 [INSTALL](doc/INSTALL)。


##	如何使用。

要运行 John，你需要向它提供一些密码文件，
并可以选择指定一种破解模式，如下所示（使用模式的默认顺序，
并假设 "passwd" 是你的密码文件的一份副本）：

	john passwd

或者，将其限制为仅使用字典模式，但允许使用
单词变形规则：

	john --wordlist=password.lst --rules passwd

破解出的密码会打印到终端，并保存到
名为 $JOHN/john.pot 的文件中（在文档和
John 的配置文件中，"$JOHN" 指的是 John 的"主目录"；
它实际是哪个目录取决于你安装 John 的方式）。$JOHN/john.pot 文件
还用于在你下次运行 John 时不加载你已经破解过的密码哈希。

要查看已破解的密码，请运行：

	john --show passwd

破解过程中，你可以按任意键查看状态，或按 'q' 或 Ctrl-C 中止会话，
并将状态保存到文件（默认为 $JOHN/john.rec）。
如果 John 还没来得及处理你的第一次 Ctrl-C，你又按了
第二次 Ctrl-C，John 会立即中止而不保存状态。
默认情况下，状态也会每 10 分钟保存一次，以便在崩溃后
可以恢复。

要继续被中断的会话，请运行：

	john --restore

这些只是使用 John 能做的最基本的事情。完整的命令行选项列表
和更复杂的用法示例，请分别参阅 OPTIONS 和 EXAMPLES。

请注意，John 的"二进制"（预编译）发行版可能包含
除 "john" 之外的替代可执行文件。你可能需要选择
最适合你系统的可执行文件，例如 "john-omp" 可以
利用多个 CPU 和/或 CPU 核心。


##	特性。

John the Ripper 的设计目标是功能丰富且速度快。它
将多种破解模式组合在一个程序中，并且完全
可以根据你的特定需求进行配置（你甚至可以使用内置的、支持 C 语言子集的
编译器定义自定义破解模式）。
此外，John 可用于多种不同的平台，这使
你可以在任何地方使用同一个破解器（你甚至可以继续
在另一个平台上启动的破解会话）。

开箱即用，John 支持（并自动检测）以下 Unix
crypt(3) 哈希类型：传统的基于 DES 的类型、"bigcrypt"、
基于 BSDI 扩展 DES 的类型、FreeBSD 基于 MD5 的类型（Linux 和 Cisco IOS 中也有使用），以及
OpenBSD 基于 Blowfish 的类型（如今一些 Linux 发行版也在使用，
且最新版本的 Solaris 也支持它）。此外，开箱即用还
支持 Kerberos/AFS 和 Windows LM（基于 DES）哈希，以及基于 DES 的
tripcodes。

在带有 glibc 2.7+ 的 Linux 发行版上运行时，John 1.7.6+
还额外支持（并自动检测）SHA-crypt 哈希（最新版本的 Fedora 和 Ubuntu 实际上就在使用它），并支持可选的
OpenMP 并行化（需要 GCC 4.2+，需在编译时
通过取消注释 Makefile 开头附近的相应 OMPFLAGS 行来显式启用）。

类似地，在最新版本的 Solaris 上运行时，John 1.7.6+
支持并自动检测 SHA-crypt 和 SunMD5 哈希，同样支持可选的
OpenMP 并行化（需要 GCC 4.2+ 或最新版的 Sun Studio，
需在编译时通过取消注释 Makefile 开头附近的相应 OMPFLAGS 行
来显式启用，并在运行时将 OMP_NUM_THREADS 环境变量
设置为所需的线程数）。

"-jumbo" 版本增加了对数百种其他哈希和加密
类型（包括 SHA-crypt 和 SunMD5 的快速内置实现）、Windows NTLM（基于 MD4）密码哈希、各种 macOS 和 Mac OS X
用户密码哈希、raw MD5、SHA-1、SHA-256 和
SHA-512 等快速哈希（许多"Web 应用"历来将其误用于存储密码）、各种其他"Web 应用"密码哈希、各种 SQL
和 LDAP 服务器密码哈希以及许多其他哈希类型的支持，
还包括许多非哈希类型，例如 SSH 私钥、S/Key skeykeys 文件、
Kerberos TGT、加密文件系统（如 macOS .dmg 文件和
"sparse bundles"）、加密归档文件（如 ZIP（经典 PKZIP 和
WinZip/AES）、RAR 和 7z）、加密文档文件（如 PDF 和
Microsoft Office 文件）——这些仅是部分示例。要加载其中某些
较大的文件进行破解，应先使用相应的捆绑 *2john 程序，
然后将其输出送入 JtR -jumbo。


##	图形用户界面 (GUI)。

John the Ripper 有一个官方 GUI：Johnny。

尽管 Johnny 面向的是 JtR 核心，但所有基本
功能在所有版本（包括 jumbo）中都应该可以正常使用。

Johnny 是一个独立的程序，因此你需要先安装 John the Ripper
才能使用它。

关于 Johnny 及其发布的更多信息，请参见 wiki：

https://openwall.info/wiki/john/johnny


##	文档。

其余文档位于单独的文件中，下面按推荐的
阅读顺序列出：

* [INSTALL](doc/INSTALL) - 安装说明
* [OPTIONS](doc/OPTIONS) - 命令行选项和附加实用程序
* [MODES](doc/MODES) - 破解模式：它们是什么
* [CONFIG](doc/CONFIG) (*) - 如何进行自定义
* [RULES](doc/RULES) (*) - 字典规则语法
* [EXTERNAL](doc/EXTERNAL) (*) - 定义外部模式
* [EXAMPLES](doc/EXAMPLES) - 用法示例 - 强烈推荐
* [FAQ](doc/FAQ) - 猜猜看
* [CHANGES](doc/CHANGES) (*) - 变更历史
* [CONTACT](doc/CONTACT) (*) - 如何联系作者或以其他方式获得支持
* [CREDITS](doc/CREDITS) (*) - 致谢
* [LICENSE](doc/LICENSE) - 版权和许可条款
* [COPYING](doc/COPYING) - GNU GPL 第 2 版，即上文 LICENSE 中所引用的许可证

(*) 大多数用户可以放心跳过这些。

jumbo 的 "doc" 目录中还有许多其他文档文件，
也值得你去探索。

祝阅读愉快！
