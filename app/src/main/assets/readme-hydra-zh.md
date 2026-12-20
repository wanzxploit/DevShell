
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       许多模块由 David (dot) Maciejak @ gmail (dot) com 编写
                 BFG 代码由 Jan Dlabal <dlabaljan@gmail.com> 编写

  		    基于 AGPLv3 许可发布（详见 LICENSE 文件）

           请勿在军队、特务机构中使用本工具，
                          或将其用于非法目的。
      （这是作者的意愿，但并不具约束力。反正这些机构里的许多人都
       不在乎法律与道德。
            如果你无视这一点，你就不是“好人”之一。）

           注意：不，这不是一份 Markdown 文档！老派风格！


最新 GitHub 状态的 Hydra 可以直接通过 Docker 下载：
```
docker pull vanhauser/hydra
```


简介
------------
正如每一份密码安全研究所显示的，最大的安全隐患之首就是密码。
本工具是一套概念验证代码，让研究人员和安全顾问能够展示：
从远程获取系统未授权访问是多么容易的一件事。

本工具仅用于合法用途！

目前已经有多款登录破解工具，然而其中没有任何一款
支持多种攻击协议，或支持并行化连接。

本工具已在 Linux、Windows/Cygwin、Solaris、
FreeBSD/OpenBSD、QNX（Blackberry 10）和 MacOS 上测试，均可顺利编译。

目前，本工具支持以下协议：
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 和 v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC 以及 XMPP。

不过，新服务的模块引擎非常简单易用，因此很快就会有更多服务获得支持。
非常欢迎你帮忙编写、增强或修复模块！！ :-)



获取途径
------------
你始终可以在 Hydra 的项目页面获取最新的正式发布版本：
https://github.com/vanhauser-thc/thc-hydra/releases
如果你对当前的开发状态感兴趣，公开的开发仓库位于 GitHub：
  svn co https://github.com/vanhauser-thc/thc-hydra
 或
  git clone https://github.com/vanhauser-thc/thc-hydra
使用开发版本风险自负。它包含新功能和新 bug。功能可能无法正常工作！

另外（也更简单），你可以通过 Docker 容器拉取它：
```
docker pull vanhauser/hydra
```


如何编译
--------------
要配置、编译并安装 Hydra，只需输入：

```
./configure
make
make install
```

如果你需要 SSH 模块，必须在系统上安装 libssh（注意不是 libssh2！），
可从 https://www.libssh.org 获取；如果需要 ssh v1 支持，
还需要在 cmake 命令行中加入 "-DWITH_SSH1=On" 选项。
重要：如果你在 macOS 上编译，必须这样做——不要通过 Homebrew 安装 libssh。

如果你使用 Ubuntu/Debian，以下命令会安装部分可选模块所需的辅助库
（注意某些库在你的发行版上可能不可用）：

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

这将启用除 Oracle、SAP R/3、NCP 和 Apple 文件协议之外的所有可选模块和功能
——这些需要你自行从厂商网站下载并安装。

对于其他所有 Linux 衍生版本和基于 BSD 的系统，请使用系统软件安装器
查找与上述命令中名称类似的库。在其他所有情况下，
你必须手动下载全部源码库并自行编译。



支持的平台
-------------------
- 所有 UNIX 平台（Linux、*BSD、Solaris 等）
- MacOS（基本上是 BSD 的克隆）
- 带 Cygwin 的 Windows（同时支持 IPv4 和 IPv6）
- 基于 Linux、MacOS 或 QNX 的移动系统（如 Android、iPhone、Blackberry 10、Zaurus、iPaq）



如何使用
----------
如果只输入 `hydra`，你将看到重要可用选项的简短摘要。
输入 `./hydra -h` 可查看所有可用的命令行选项。

注意：本工具不附带任何登录名/密码文件，请自行生成。
不过系统自带一个默认密码列表生成器，可使用 "dpl4hydra.sh" 来生成列表。

Linux 用户可以使用 GTK 图形界面，试试 `./xhydra`

命令行用法如下：
 攻击单个目标或网络时，可以使用新的 "://" 风格：
  hydra [若干命令行选项] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 旧模式同样可用于这些情况，此外，如果你希望通过文本文件指定目标，
 你*必须*使用旧模式：

```
hydra [若干命令行选项] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

通过命令行选项，你可以指定尝试哪些登录名、哪些密码、是否使用 SSL、
攻击时使用多少并行任务，等等。

PROTOCOL 是你想用来攻击的协议，例如 ftp、SMTP、http-get 等，可选协议很多
TARGET 是你要攻击的目标
MODULE-OPTIONS 是可选值，因 PROTOCOL 模块而异

第一步 —— 选择你的目标
 指定要攻击的目标有三种方式：
 1. 在命令行上指定单个目标：直接填入 IP 或 DNS 地址
 2. 在命令行上指定网络范围：CIDR 表示法，如 "192.168.0.0/24"
 3. 在文本文件中列出主机清单：每行一个条目（见下文）

第二步 —— 选择你的协议
 尽量避免使用 telnet，因为它在判断登录尝试正误时并不可靠。
 请先用端口扫描器查看目标上启用了哪些协议。

第三步 —— 检查模块是否有可选参数
  hydra -U PROTOCOL
  例如 hydra -U smtp

第四步 —— 目标端口
 这一步是可选的；如果未指定端口，则使用 PROTOCOL 的默认常用端口。
 如果你指定了使用 SSL（"-S" 选项），则默认使用 SSL 的常用端口。


如果使用 "://" 表示法，当你想提供 IPv6 地址或 CIDR（"192.168.0.0/24"）
表示法作为攻击目标时，必须使用 "[" "]" 方括号：
  hydra [若干命令行选项] ftp://[192.168.0.0/24]/
  hydra [若干命令行选项] -6 smtps://[2001:db8::1]/NTLM

注意：Hydra 所做的一切默认只支持 IPv4！
如果你想攻击 IPv6 地址，必须加上 "-6" 命令行选项。
此后所有攻击都只支持 IPv6！

如果你想通过文本文件提供目标，则不能使用 :// 表示法，
而要使用旧风格，只需提供协议（和模块选项）：
  hydra [若干命令行选项] -M targets.txt ftp
你也可以在文件中的目标条目后面加上 ":<端口>" 来为每个目标指定端口，
例如：

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

注意：如果你想攻击 IPv6 目标，必须提供 -6 选项，
并且*必须*在文件中把 IPv6 地址放在方括号里（！），如下所示：

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

登录名与密码
--------------------
在如何使用登录名和密码进行攻击方面，你有很多选择。
使用 -l 指定登录名、-p 指定密码时，你告诉 Hydra 这是要尝试的唯一
登录名和/或密码。
使用 -L 指定登录名列表、-P 指定密码列表时，你提供的是包含条目的文本文件。
例如：

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

此外，你还可以通过 "-e" 选项根据登录名尝试密码。
"-e" 选项有三个参数：

```
s - 用登录名作为密码尝试
n - 尝试空密码
r - 反转登录名并作为密码尝试
```

如果你想同时尝试“登录名作为密码”和“空密码”，
就在命令行中指定 "-e sn"。

除了 -p/-P 之外，还有另外两种尝试密码的模式：
你可以使用一个文本文件，其中登录名和密码对以冒号分隔，
例如：

```
admin:password
test:test
foo:bar
```

这是一种常见的默认账号风格列表，Hydra 自带的默认账号文件生成器
dpl4hydra.sh 也会生成这种格式。
你使用 -C 选项加载这样的文本文件——注意在此模式下
你不能使用 -l/-L/-p/-P 选项（不过 -e nsr 仍可使用）。
示例：

```
hydra -C default_accounts.txt ftp://localhost/
```

最后，还有一个使用 -x 选项的暴力破解模式（该选项不能与 -p/-P/-C
同时使用）：

```
-x 最小长度:最大长度:字符集
```

字符集定义中，`a` 表示小写字母，`A` 表示大写字母，
`1` 表示数字，其他任何字符均按其实际字面表示。
示例：

```
-x 1:3:a 生成长度 1 到 3、由全部小写字母组成的密码
-x 2:5:/ 生成长度 2 到 5、仅包含斜杠的密码
-x 5:8:A1 生成长度 5 到 8、由大写字母和数字组成的密码
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v 生成长度 3、包含全部 95 个字符的密码，并显示详细输出。
```

示例：

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

模块专用选项
---------------------------
通过第三个命令行参数（TARGET SERVICE OPTIONAL）或 -m
命令行选项，你可以向模块传递一个选项。
许多模块会用到它；少数模块必须提供！

查看某个模块的专用选项，请输入：

  hydra -U <module>

例如：

  ./hydra -U http-post-form

专用选项可以通过 -m 参数、第三个命令行参数或
service://target/option 格式传递。

示例（以下写法完全等价）：

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

恢复被中止/崩溃的会话
------------------------------------
当 Hydra 被 Control-C 中止、被 kill 或崩溃时，它会留下一个
"hydra.restore" 文件，其中包含恢复会话所需的全部信息。
该会话文件每 5 分钟写入一次。
注意：hydra.restore 文件不能复制到不同的平台
（例如从小端序到大端序，或从 Solaris 到 AIX）。

如何通过代理进行扫描/破解
------------------------------
环境变量 HYDRA_PROXY_HTTP 定义了 Web 代理（仅对 HTTP 服务有效！）。
以下语法均有效：

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

最后一个例子是一个文本文件，最多可包含 64 个代理
（格式定义与其他示例相同）。

对于其他所有服务，请使用 HYDRA_PROXY 变量进行扫描/破解。
它使用相同的语法，例如：

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

举例：

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

额外提示
----------------
* 将你的密码文件按命中可能性排序，并使用 -u 选项，可以更快找到密码！
* 对你的字典文件做去重！这能为你节省大量时间 :-)
    cat words.txt | sort | uniq > dictionary.txt
* 如果你知道目标启用了密码策略（比如只允许用户选择最短长度为 6、
  且至少包含一个字母和一个数字的密码等），可以使用随 hydra 包
  附带的工具 pw-inspector 来精简密码列表：
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


结果输出
--------------

结果会与其他信息一同输出到 stdio。通过 -o 命令行选项，
结果也可以写入文件。使用 -b 可以指定输出格式。
目前支持以下格式：

* `text`   - 纯文本格式
* `jsonv1` - 使用 schema 1.x 版本的 JSON 数据（定义见下文）。
* `json`   - 使用 schema 最新版本的 JSON 数据；目前
             只有版本 1。

如果使用 JSON 输出，一旦 Hydra 在启动时出现严重错误，
结果文件可能不是合法的 JSON。


JSON Schema
-----------
以下是一个 JSON 输出示例。关于部分字段的说明：

* `errormessages` - 由零个或多个字符串组成的数组，通常在 Hydra
   运行结束时打印到 stderr。文本格式非常自由。
* `success` - 表示 Hydra 是否正确无误地运行完毕（**不代表**
   是否发现了密码）。该参数根据完成情况取 JSON 值 `true`
   或 `false`。
* `quantityfound` - 发现了多少组用户名+密码组合。
* `jsonoutputversion` - schema 的版本号，如 1.00、1.01、1.11、2.00、
   2.03 等。Hydra 会将版本号的第二个元组固定为两位数，
   以方便下游处理程序（区别于 v1.1 与 v1.10 之类）。
   次级版本采用累加式设计，因此 1.02 比 1.00 包含更多字段，
   且向后兼容。版本 2.x 则会破坏 1.x 输出中的部分内容。

版本 1.00 示例：
```
{
    "errormessages": [
        "[ERROR] Error Message of Something",
        "[ERROR] Another Message",
        "These are very free form"
    ],
    "generator": {
        "built": "2021-03-01 14:44:22",
        "commandline": "hydra -b jsonv1 -o results.json ... ...",
        "jsonoutputversion": "1.00",
        "server": "127.0.0.1",
        "service": "http-post-form",
        "software": "Hydra",
        "version": "v8.5"
    },
    "quantityfound": 2,
    "results": [
        {
            "host": "127.0.0.1",
            "login": "bill@example.com",
            "password": "bill",
            "port": 9999,
            "service": "http-post-form"
        },
        {
            "host": "127.0.0.1",
            "login": "joe@example.com",
            "password": "joe",
            "port": 9999,
            "service": "http-post-form"
        }
    ],
    "success": false
}
```


速度
-----
得益于并行化特性，这款密码破解工具可以非常快；不过具体速度取决于协议。
最快的通常是 POP3 和 FTP。
请通过任务选项（-t）进行实验来提升速度！数值越高越快 ;-)
（但过高会令服务失效）



统计数据
----------
对 localhost 上的一台 SuSE Linux 7.2 进行测试，使用包含 295 个条目
的 "-C FILE"（294 个无效登录尝试，1 个有效）。每项测试运行三次
（"1 个任务" 的情形只运行一次），并记录平均值。

```
			P A R A L L E L    T A S K S
SERVICE	1	4	8	16	32	50	64	100	128
------- --------------------------------------------------------------------
telnet	23:20	5:58	2:58	1:34	1:05	0:33	0:45*	0:25*	0:55*
ftp	45:54	11:51	5:54	3:06	1:25	0:58	0:46	0:29	0:32
pop3	92:10	27:16	13:56	6:42	2:55	1:57	1:24	1:14	0:50
imap	31:05	7:41	3:51	1:58	1:01	0:39	0:32	0:25	0:21
```

(*)
注意：当任务数为 64 到 128 时，telnet 的耗时可能差异极大！例如
128 个任务运行四次，耗时在 28 秒到 97 秒之间！
原因不明……

每个任务的猜测次数（向上取整）：

  295	74	38	19	10	6	5	3	3

每次连接允许的猜测次数（取决于服务器软件及其配置）：

  telnet	4
	ftp	6
	pop3	1
	imap	3



缺陷与功能
---------------
Hydra：
如果你发现缺陷或编写了新模块，请发邮件给我或 David。
vh@thc.org（并在邮件主题中写上 "antispam"）


发往 vh@thc.org 的邮件应使用 PGP 加密：

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
