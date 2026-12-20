一般信息
-------------------

Wireshark 是一款网络流量分析工具，即"嗅探器"，可用于 Linux、macOS、
\*BSD 及其他 Unix 和类 Unix 操作系统，也可用于 Windows。
它使用图形用户界面库 Qt，并使用 libpcap 和 npcap 作为
数据包捕获与过滤库。

Wireshark 发行版还附带 TShark，它是一款面向行的嗅探器（类似于
Sun 的 snoop 或 tcpdump），使用与 Wireshark 相同的协议解析、捕获文件
读写和数据包过滤代码；还附带 editcap，这是一款用于读取捕获文件并
将这些捕获文件中的数据包（可能以不同的捕获文件格式）写出的程序，
并且可以从捕获中剔除部分数据包。

Wireshark 的官方主页是 https://www.wireshark.org。

最新发行版可在子目录 https://www.wireshark.org/download 中找到


安装
------------

Wireshark 项目会定期在以下平台上进行构建和测试：

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Microsoft Windows 和 macOS 提供官方安装包。

对于许多流行的操作系统和 Linux 发行版（包括 Debian、Ubuntu、Fedora、
CentOS、RHEL、Arch、Gentoo、openSUSE、FreeBSD、DragonFly BSD、NetBSD 和
OpenBSD），它都可以作为标准软件包或附加软件包获取。

此外，它还可以通过许多第三方打包系统获取，
例如 pkgsrc、OpenCSW、Homebrew 和 MacPorts。

在其他类 Unix 系统上运行它应该不会遇到太大麻烦。

在某些情况下，当前版本的 Wireshark 可能不支持你的操作系统。
Windows XP 就是这种情况，它仅受 Wireshark 1.10 及更早版本支持。
在另一些情况下，Wireshark 的标准软件包可能已经过时。
Solaris 和 HP-UX 就是这种情况。

构建 Wireshark 需要 Python 3。构建文档（包括 man 手册页）
需要 AsciiDoctor。生成部分源代码需要 Perl 和 flex。

因此，在缺少这些组件的系统上，你必须安装 Python 3、AsciiDoctor 和 GNU
"flex"（原版 "lex" 无法使用）。你可能还需要安装 Perl。

完整的安装说明可参见 INSTALL 文件以及位于
https://www.wireshark.org/docs/wsdg_html_chunked/ 的开发者指南。

另请参阅相应的 README._OS_ 文件，以获取特定于操作系统的
安装说明。

用法
-----

要从网络中捕获数据包，你需要将 dumpcap 程序设置为 root 的
set-UID，或者（如果你的系统有此要求）你需要拥有对 `/dev` 下
相应条目的访问权限（源自 BSD 的系统，以及支持 DLPI 的
Solaris 和 HP-UX 等系统通常属于这一类）。虽然将 Wireshark 和 TShark
可执行文件设置为 setuid root 或以 root 身份运行它们看起来很诱人，
但请不要这样做。捕获过程已被隔离在 dumpcap 中；
这个简单的程序更不容易包含安全漏洞，因此以 root 身份运行
它更安全。

有关每个命令行选项和界面功能的说明，请查阅 man 手册页。


多种文件类型
-------------------

Wireshark 可以从多种不同的文件类型中读取数据包。支持的文件格式列表
请参见 Wireshark 的 man 手册页或 Wireshark 用户指南。

如果在编译 Wireshark 时所需的压缩库可用，Wireshark 可以透明地读取
上述任何文件的压缩版本。
目前支持的压缩格式有：

- GZIP
- LZ4
- ZSTD

GZIP 和 LZ4（在使用独立块时，这是默认方式）支持快速随机寻址，
这在处理大文件时能提供更好的 GUI 性能。
在编译时，可以通过向 cmake 传递相应选项来禁用上述任何压缩格式，
即 `cmake -DENABLE_ZLIB=OFF`、`cmake -DENABLE_LZ4=OFF` 或
`cmake -DENABLE_ZSTD=OFF`。

尽管 Wireshark 可以读取 AIX iptrace 文件，但关于 AIX 的 iptrace
数据包跟踪命令的文档却很少。`iptrace` 命令会启动一个守护进程，
你必须将其终止才能停止跟踪。通过实验发现，向该 iptrace
守护进程发送 HUP 信号会导致其正常关闭，并且完整的数据包会被
写入跟踪文件。如果在末尾保存了不完整的数据包，Wireshark 在读取
该文件时会发出警告，但你仍然可以读取所有其他数据包。如果出现
这种情况，请通过 wireshark-dev@wireshark.org 告知 Wireshark 开发者；
如果该跟踪文件很小且不包含敏感数据，请务必发送一份副本给我们。

对 Lucent/Ascend 产品的支持仅限于 MAX 和 Pipeline 系列产品生成的
调试跟踪输出。Wireshark 可以读取 `wandsession`、`wandisplay`、
`wannext` 和 `wdd` 命令的输出。

Wireshark 还可以读取东芝 "Compact Router" 系列 ISDN 路由器
（TR-600 和 TR-650）的转储跟踪输出。你可以 telnet 到路由器，
并使用 `snoop dump` 启动转储会话。

Wireshark 也可以读取 CoSine 的 L2 调试输出。要获取 L2
调试输出，请先进入 diags 模式，然后在 layer-2 类别下使用
`create-pkt-log-profile` 和 `apply-pkt-lozg-profile` 命令。有关如何使用这些命令的更多细节，
你应该通过 `layer-2 create ?` 或 `layer-2 apply ?` 检查 help 命令。

要在 Wireshark 中使用 Lucent/Ascend、东芝和 CoSine 跟踪输出，
你必须将跟踪输出捕获到磁盘上的文件中。跟踪是在
路由器内部进行的，路由器无法替你将跟踪保存到文件中。
在 Unix 下实现这一点的一种简单方法是运行 `telnet <ascend> | tee <outfile>`。
或者，如果你的系统安装了 "script" 命令，你可以将
一个 shell 会话（包括 telnet）保存到文件中。例如，要记录到一个
名为 tracefile.out 的文件：

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~


名称解析
---------------

在解码 IPv4 和 IPv6 数据包时，Wireshark 会尝试使用反向名称解析功能。

如果你在使用 Wireshark 时想关闭名称解析，请使用 `-n` 选项启动
Wireshark 以关闭所有名称解析（包括将 MAC 地址和 TCP/UDP/SMTP 端口号
解析为名称），或使用 `-N mt` 选项关闭
所有网络层地址（IPv4、IPv6、IPX）的名称解析。

你可以通过"编辑"菜单中的"首选项"项打开"首选项"对话框，
选择"名称解析"，关闭相应的名称解析选项，然后点击"确定"，
将其设为默认设置。


SNMP
----

Wireshark 可以对 SNMP 数据包进行一些基本的解码；它还可以使用
libsmi 库来实现更复杂的解码，即读取 MIB 文件并使用这些文件中的
信息，以更友好的方式显示 OID 和变量绑定值。CMake 会自动
检测你的系统上是否装有 libsmi 库。如果你的系统上装有 libsmi 库，但
你_不_希望 Wireshark 使用它，可以使用 `-DENABLE_SMI=OFF` 选项
运行 cmake。

如何报告 Bug
-------------------

Wireshark 处于持续开发之中，因此你在使用过程中可能会遇到 bug。请在
https://gitlab.com/wireshark/wireshark/-/issues 上报告 bug。
请务必在 bug 中填写：

1. 来自"帮助"菜单中"关于 Wireshark"项的完整构建信息，
   或 `wireshark -v` 的输出（针对 Wireshark 的 bug），
   或 `tshark -v` 的输出（针对 TShark 的 bug）；

2. 如果 bug 发生在 Linux 上，请说明你所使用的
   Linux 发行版及该发行版的版本；

3. 你调用 Wireshark 或 TShark 所使用的命令（如果你是从
   命令行运行 Wireshark 或 TShark），以及
   导致 bug 出现的操作序列。

如果 bug 是由某个特定的跟踪文件产生的，请务必随 bug 描述
一起附上该跟踪文件。如果跟踪文件包含敏感信息（例如密码），
请不要发送它。

如果 Wireshark 因出现"段错误"、"总线错误"、"中止"或其他
产生 UNIX core 转储文件的错误而崩溃，并且你安装了调试器，
那么你可以为开发者提供很大的帮助。通过使用你的调试器（本例中
为 'gdb'）、wireshark 二进制文件和生成的 core 文件，
可以获得堆栈跟踪。下面是使用 gdb 的 'backtrace' 命令
进行此操作的示例。

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

core 转储文件在某些平台上（例如 BSD 系统）可能被命名为
"wireshark.core" 而不是 "core"。如果你得到的 core 转储来自
TShark 而不是 Wireshark，请将 "tshark" 作为调试器的第一个参数；
core 转储文件可能被命名为 "tshark.core"。

许可证
-------

Wireshark 以 GNU GPLv2 发布。完整的许可证文本请参见 COPYING 文件。
如有疑问，以完整文本为准，它才是具有法律约束力的部分。这些说明
只是为了方便不熟悉 GPLv2 的人。

对其使用没有任何限制。但其以源代码或二进制形式进行的分发则受到限制。

Wireshark 的大部分内容受"GPL 第二版或更高版本"许可的约束。
部分文件受其他许可证约束，这些许可证与 GPLv2 兼容。

一个值得注意的例外是，随 Wireshark 源代码一起分发的某些实用程序
受其他许可证约束，而这些许可证本身并不直接与 GPLv2 兼容。
不过这没有问题，因为只有这些工具本身采用这种方式授权，这些工具的
输出不被视为衍生作品，因此可以放心地为 Wireshark 的使用而授权。
这些工具的一部分（不完整）列表包括：
 - pidl 实用程序（tools/pidl）以 GPLv3+ 授权。

Wireshark 的部分内容可以作为库进行构建和分发。这些部分
仍然受 GPL 约束，而_不是_受较宽松通用公共许可证（LGPL）或
任何其他许可证约束。

如果你将 Wireshark 的全部或部分内容集成到自己的应用程序中，并且
选择将其发布或公开，那么合并后的作品必须以 GPLv2 的条款发布。


免责声明
----------

本产品不附带任何明示或暗示的保证。请自行承担使用风险。


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>
