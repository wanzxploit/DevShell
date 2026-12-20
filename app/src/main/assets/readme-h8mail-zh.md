<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** 是一款电子邮件 OSINT 与数据泄露追查工具，它使用[多种数据泄露和侦察服务](#apis)，也可以使用本地泄露数据，例如 Troy Hunt 的 "Collection1" 以及臭名昭著的 "Breach Compilation" 种子文件。  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: 目录

- [目录](#book-Table-of-Content)
- [功能特性](#tangerine-Features)
    - [API](#APIs)
- [用法](#tangerine-Usage)
- [用法示例](#tangerine-Usage-examples)
- [致谢与贡献者](#tangerine-Thanks--Credits)
- [相关开源项目](#tangerine-Related-open-source-projects)


----


##  :tangerine: 功能特性

* :mag_right: 电子邮件模式匹配（正则表达式），便于读取其他工具的输出
* :earth_africa: 传入 URL，直接在网页中查找并定位电子邮件
* :dizzy: 用于本地搜索的宽松模式（"john.smith"、"evilcorp"）
* :package: 安装无痛。通过 `pip` 即可安装，仅依赖 `requests`
* :white_check_mark: 支持批量读取文件以定位目标
* :memo: 输出到 CSV 文件或 JSON
* :muscle: 兼容 "Breach Compilation" 种子自带的脚本
* :house: 使用多进程在本地搜索明文文件和压缩的 .gz 文件
  * :cyclone: 兼容 "Collection#1"
* :fire: 获取关联邮箱
* :dragon_face: 通过将关联邮箱加入当前搜索来持续追踪
* :crown: 为高级用户提供付费查询服务支持
* :factory: 自定义查询付费 API。支持用户名、哈希、IP、域名、密码等更多类型
* :books: 为所有目标和所有查询方式汇总泄露结果
* :eyes: 提供隐藏密码的选项，便于演示
* :rainbow: 悦目的配色

---

### :package: `pip3 install h8mail`

-----



####  API
| 服务 | 功能 | 状态 |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | 邮箱泄露次数 | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | 提及目标的文本文件的 URL | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - 公开版 | 关联邮箱数量 | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - 服务（免费版） | 关联邮箱明文、持续追踪 | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - 服务 | 明文密码、哈希与盐值、用户名、IP - 快速 :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - 公开版 | 可搜索的泄露结果数量 | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - 服务 | 明文密码、哈希与盐值、用户名、IP、域名 | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - 服务（免费） | 最近一次出现在泄露中的时间、社交媒体资料 | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - 服务（免费） | 明文密码、哈希与盐值、用户名、IP、域名 | :construction: |
| [Dehashed.com](https://dehashed.com/) - 服务 | 明文密码、哈希与盐值、用户名、IP、域名 | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - 服务（免费试用） | 明文密码、哈希与盐值、用户名、IP、域名、比特币钱包、IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - 服务（免费） | 明文密码、哈希与盐值、用户名、域名 | :construction: :key: |

*:key: - 需要 API 密钥*




-----

##  :tangerine: 用法

```bash
usage: h8mail [-h] [-t USER_TARGETS [USER_TARGETS ...]]
              [-u USER_URLS [USER_URLS ...]] [-q USER_QUERY] [--loose]
              [-c CONFIG_FILE [CONFIG_FILE ...]] [-o OUTPUT_FILE]
              [-j OUTPUT_JSON] [-bc BC_PATH] [-sk]
              [-k CLI_APIKEYS [CLI_APIKEYS ...]]
              [-lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]]
              [-gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]] [-sf]
              [-ch [CHASE_LIMIT]] [--power-chase] [--hide] [--debug]
              [--gen-config]

Email information and password lookup tool

optional arguments:
  -h, --help            show this help message and exit
  -t USER_TARGETS [USER_TARGETS ...], --targets USER_TARGETS [USER_TARGETS ...]
                        Either string inputs or files. Supports email pattern
                        matching from input or file, filepath globing and
                        multiple arguments
  -u USER_URLS [USER_URLS ...], --url USER_URLS [USER_URLS ...]
                        Either string inputs or files. Supports URL pattern
                        matching from input or file, filepath globing and
                        multiple arguments. Parse URLs page for emails.
                        Requires http:// or https:// in URL.
  -q USER_QUERY, --custom-query USER_QUERY
                        Perform a custom query. Supports username, password,
                        ip, hash, domain. Performs an implicit "loose" search
                        when searching locally
  --loose               Allow loose search by disabling email pattern
                        recognition. Use spaces as pattern seperators
  -c CONFIG_FILE [CONFIG_FILE ...], --config CONFIG_FILE [CONFIG_FILE ...]
                        Configuration file for API keys. Accepts keys from
                        Snusbase, WeLeakInfo, Leak-Lookup, HaveIBeenPwned,
                        Emailrep, Dehashed and hunterio
  -o OUTPUT_FILE, --output OUTPUT_FILE
                        File to write CSV output
  -j OUTPUT_JSON, --json OUTPUT_JSON
                        File to write JSON output
  -bc BC_PATH, --breachcomp BC_PATH
                        Path to the breachcompilation torrent folder. Uses the
                        query.sh script included in the torrent
  -sk, --skip-defaults  Skips Scylla and HunterIO check. Ideal for local scans
  -k CLI_APIKEYS [CLI_APIKEYS ...], --apikey CLI_APIKEYS [CLI_APIKEYS ...]
                        Pass config options. Supported format: "K=V,K=V"
  -lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...], --local-breach LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]
                        Local cleartext breaches to scan for targets. Uses
                        multiprocesses, one separate process per file, on
                        separate worker pool by arguments. Supports file or
                        folder as input, and filepath globing
  -gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...], --gzip LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]
                        Local tar.gz (gzip) compressed breaches to scans for
                        targets. Uses multiprocesses, one separate process per
                        file. Supports file or folder as input, and filepath
                        globing. Looks for 'gz' in filename
  -sf, --single-file    If breach contains big cleartext or tar.gz files, set
                        this flag to view the progress bar. Disables
                        concurrent file searching for stability
  -ch [CHASE_LIMIT], --chase [CHASE_LIMIT]
                        Add related emails from hunter.io to ongoing target
                        list. Define number of emails per target to chase.
                        Requires hunter.io private API key if used without
                        power-chase
  --power-chase         Add related emails from ALL API services to ongoing
                        target list. Use with --chase
  --hide                Only shows the first 4 characters of found passwords
                        to output. Ideal for demonstrations
  --debug               Print request debug information
  --gen-config, -g      Generates a configuration file template in the current
                        working directory & exits. Will overwrite existing
                        h8mail_config.ini file

```

-----

## :tangerine: 用法示例

###### 查询单个目标

```bash
$ h8mail -t target@example.com
```

###### 查询目标列表，指定存放 API 密钥的配置文件，输出到 `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### 使用本地 Breach Compilation 副本查询目标列表，并从命令行传入 [Snusbase](https://snusbase.com/) 的 API 密钥
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### 不进行任何 API 调用，仅使用本地 Breach Compilation 副本查询
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### 在本地搜索所有 .gz 文件以查找 targets.txt 中的目标，跳过默认检查

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### 在明文转储文件中检查目标，并将接下来 10 个关联邮箱加入待查目标。从命令行读取密钥

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### 按用户名查询。从命令行读取密钥

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### 按 IP 查询。追踪所有关联目标。从命令行读取密钥


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### 抓取 URL 内容（命令行 + 文件）。对所有找到的邮箱进行查询


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: 致谢与贡献者

* [Snusbase](https://snusbase.com/) 对开发者十分友好
* [kodykinzie](https://twitter.com/kodykinzie) 撰写了一篇关于安装和使用 h8mail 的精彩[介绍与实操文章](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/)以及[视频](https://www.youtube.com/watch?v=z8G_vBBHtfA)
* [Leak-Lookup](https://leak-lookup.com/) 对开发者十分友好
* [Dehashed](https://dehashed.com/) 对开发者十分友好  
* h8mail 的 PyPI 集成在很大程度上基于 audreyr 的 [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage) 的工作
* Logo 使用 Shopify 的 Hatchful 生成
* [Jake Creps](https://twitter.com/jakecreps) 撰写了 [h8mail v2 介绍](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) 让 scylla.so 得以可用。如果可以，请务必[支持](https://www.buymeacoffee.com/Eiw47ImnT)他
* [IntelX](https://intelx.io) 对开发者十分友好
* [Breachdirectory.tk](https://breachdirectory.tk) 对开发者十分友好

:purple_heart: **h8mail 已收录于：**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: 相关开源项目
* [WhatBreach](https://github.com/Ekultek/WhatBreach)，作者 Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster)，作者 s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery)，作者 g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker)，作者 woj-ciech
* [buster](https://github.com/sham00n/buster)，作者 sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger)，作者 ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb)，作者 davidtavarez


-----

## :tangerine: 备注

* 希望被集成的服务提供商可以通过 `k at khast3x dot club` 给我发邮件（支持 PGP）
* h8mail 由我在业余时间维护。欢迎反馈和使用心得。
* 许可证为 BSD 3 条款
* 我的代码使用我的 [Keybase](https://keybase.io/ktx) PGP 密钥[签名](https://help.github.com/en/articles/signing-commits)。你可以通过以下方式获取：  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*如果你想随时了解本项目的动态：*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
