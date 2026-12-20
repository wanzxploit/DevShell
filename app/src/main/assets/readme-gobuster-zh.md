# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 简介

> 一款用 Go 编写的快速而灵活的暴力破解工具

**Gobuster** 是一款用 Go 编写的高性能目录/文件、DNS 和虚拟主机暴力破解工具。它专为安全专业人员和渗透测试人员设计，追求快速、可靠且易于使用。

## ✨ 特性

- 🚀 **高性能**：多线程扫描，并发数可配置
- 🔍 **多种模式**：目录、DNS、虚拟主机、S3、GCS、TFTP 和 fuzzing 模式
- 🛡️ **安全导向**：为渗透测试和安全评估而生
- 🐳 **Docker 支持**：可作为 Docker 容器使用
- 🔧 **可扩展**：支持基于模式的扫描和自定义字典

## 🎯 Gobuster 能做什么？

- **Web 目录/文件枚举**：发现 Web 服务器上隐藏的目录和文件
- **DNS 子域名发现**：借助通配符支持查找子域名
- **虚拟主机检测**：识别目标 Web 服务器上的虚拟主机
- **云存储枚举**：发现开放的 Amazon S3 和 Google Cloud Storage 存储桶
- **TFTP 文件发现**：在 TFTP 服务器上查找文件
- **自定义 Fuzzing**：参数可自定义的灵活 fuzzing

## 🚀 快速开始

```bash
# Install gobuster
go install github.com/OJ/gobuster/v3@latest

# Basic directory enumeration
gobuster dir -u https://example.com -w /path/to/wordlist.txt

# DNS subdomain enumeration
gobuster dns -do example.com -w /path/to/wordlist.txt

# Virtual host discovery
gobuster vhost -u https://example.com -w /path/to/wordlist.txt

# S3 bucket enumeration
gobuster s3 -w /path/to/bucket-names.txt
```

## 📦 安装

### 快速安装（推荐）

```bash
go install github.com/OJ/gobuster/v3@latest
```

**要求**：Go 1.24 或更高版本

### 其他安装方式

#### 使用二进制发行版

从[发布页面](https://github.com/OJ/gobuster/releases)下载预编译的二进制文件。

#### 使用 Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### 从源码构建

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### 安装故障排查

如果遇到问题：

- 确认已安装 Go 1.24+：`go version`
- 检查你的 `$GOPATH` 和 `$GOBIN` 环境变量
- 确认 `$GOPATH/bin` 已包含在你的 `$PATH` 中

## 🎯 用法

Gobuster 采用基于模式（mode）的方式。每种模式针对特定的枚举任务：

```bash
gobuster [mode] [options]
```

### 获取帮助

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 可用模式

#### 🌐 目录模式（`dir`）

枚举 Web 服务器上的目录和文件。

**基本用法：**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**高级选项：**

```bash
# With file extensions
gobuster dir -u https://example.com -w wordlist.txt -x php,html,js,txt

# With custom headers and cookies
gobuster dir -u https://example.com -w wordlist.txt -H "Authorization: Bearer token" -c "session=value"

# Show response length
gobuster dir -u https://example.com -w wordlist.txt -l

# Filter by status codes
gobuster dir -u https://example.com -w wordlist.txt -s 200,301,302
```

#### 🔍 DNS 模式（`dns`）

通过 DNS 解析发现子域名。

**基本用法：**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**高级选项：**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 虚拟主机模式（`vhost`）

发现 Web 服务器上的虚拟主机。

**基本用法：**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ S3 模式（`s3`）

枚举 Amazon S3 存储桶。

**基本用法：**

```bash
gobuster s3 -w bucket-names.txt
```

**带调试输出：**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ TFTP 模式（`tftp`）

枚举 TFTP 服务器上的文件。

**基本用法：**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ GCS 模式（`gcs`）

枚举 Google Cloud Storage 存储桶。

**基本用法：**

```bash
gobuster gcs -w bucket-names.txt
```

**带调试输出：**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Fuzz 模式（`fuzz`）

使用 `FUZZ` 关键字进行自定义 fuzzing。

**基本用法：**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**高级示例：**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 支持

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### 喜欢这个工具？支持我们吧！

如果你已经是我们的支持者，你太棒了。如果你还不是，也没关系！想要支持我们？[成为支持者](https://opencollective.com/gobuster#backer)！

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

所有捐赠给本项目的资金都将捐给慈善机构。慈善捐赠的完整记录会在处理完成后陆续发布在本仓库中。

## 💡 常见使用场景

### Web 应用安全测试

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### DNS 侦察

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### 云存储评估

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 故障排查

### 常见问题

#### “Permission Denied” 或 “Access Denied”

- 尝试通过 `-t` 标志降低线程数
- 使用 `--delay` 在请求之间加入延迟
- 使用 `-a` 标志换用不同的 User-Agent

#### “Connection Timeout”（连接超时）

- 使用 `--timeout` 标志增加超时时间
- 针对响应较慢的目标降低线程数
- 检查你的网络连接

#### “No Results Found”（未找到结果）

- 确认目标 URL 可以访问
- 尝试其他字典
- 检查 `-s` 标志的状态码过滤

### 性能问题

#### 扫描缓慢

- 使用 `-t` 标志增加线程数（但注意不要压垮目标）
- 使用更小、更有针对性的字典

## 🎯 最佳实践

### 安全测试准则

1. 在测试任何目标之前，**务必先取得正式授权**
2. **从较低的线程数开始**，避免压垮服务器
3. 针对目标技术栈**选用合适的字典**
4. **遵守速率限制**，必要时加入延迟
5. **监控你的网络流量**，避免被发现

### 字典选择

- **针对 Web 应用**：使用特定技术栈的字典（PHP、ASP.NET 等）
- **针对 API**：重点关注常见 API 端点和版本化路径模式
- **针对 DNS**：使用包含常见模式的子域名专用字典
- **针对云存储**：使用公司/品牌相关的模式

### 输出管理

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 其他资源

### 推荐字典

- **SecLists**：[https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**：[https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**：[https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**祝你爆破愉快！🚀**

_请记住：始终在取得正式授权的前提下负责任地进行测试。_

# 变更记录

<details>

<summary>3.8.2</summary>

## 3.8.2

- 修复 expanded 模式，再次完整显示 URL

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- 修复 expanded 模式下条目显示两次的问题

</details>

<details>

<summary>3.8</summary>

## 3.8

- 由 @0xyy66 添加 exclude-hostname-length 标志，用于动态调整 exclude-length
- 修复 Fuzzing 查询参数
- 在 `dir` 模式添加 `--force` 标志，以便在预检报错时继续执行

</details>

<details>

<summary>3.7</summary>

## 3.7

- 改用新的 CLI 库
- 得益于新的 CLI 库，新增了大量短选项
- 更友好的错误提示信息
- 清理了 DNS 模式
- 在 dns 模式中将 `show-cname` 重命名为 `check-cname`
- 移除了 `verbose` 标志，改为引入 `debug`
- version 命令现在还会显示一些构建变量以提供更多信息
- 切换到另一个 pkcs12 库，以支持使用 openssl3 生成、采用 SHA256 HMAC 的 p12 文件
- 字典中的注释（以 # 开头的行）不再被忽略
- 在 vhost 模式下，如果可能遗漏了 --append-domain 开关则给出警告
- 允许在 vhost 模式中排除状态码和长度
- 添加 automaxprocs，以便在带 CPU 限制的 docker 中使用
- 启用 debug 时记录 http 请求
- 允许在 fuzz 模式下对 Host 头进行 fuzzing
- 当输出被重定向时自动关闭进度输出
- 修复使用 `--no-progress` 运行时出现的多余特殊字符
- 在 vhost 模式下使用代理并配合基于 http 的 URL 时给出警告，因为这种组合可能无法按预期工作
- 添加 `interface` 和 `local-ip` 参数，用于指定 http 请求的出站接口
- 添加对 TLS 重协商的支持
- 由 @acammack 修复使用 patterns 时的进度显示
- 由 @acammack 修复备份文件发现功能
- 支持 DNS 服务器使用 tcp 协议
- 添加对 URL 查询参数的支持

</details>

<details>
<summary>3.6</summary>

## 3.6

- 新增字典偏移（offset）参数，可跳过字典的前 x 行
- 在 dir 模式构建 URL 时避免出现双斜杠
- `--exclude-length` 允许使用多个值和区间
- dns 暴力破解新增 `no-fqdn` 参数，可禁用系统搜索域名的使用。如果你配置了搜索域名，这应能加快运行速度。[https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- 状态码及状态码黑名单支持区间写法。示例：200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- 启用 TLS1.0 和 TLS1.1 支持
- 新增 TFTP 模式，用于搜索 TFTP 服务器上的文件

</details>

<details>
<summary>3.3</summary>

## 3.3

- 支持 TLS 客户端证书 / mtls
- 支持从文件加载扩展名
- 支持 fuzzing POST 请求体、HTTP 头和 basic auth
- 新增不规范化头部名称的选项

</details>

<details>
<summary>3.2</summary>

## 3.2

- 使用 go 1.19
- 以正确的方式使用 context
- 移除 wildcard 标志（DNS 模式除外）
- 彩色输出
- 超时后自动重试
- 新增 Google Cloud 存储桶枚举
- 修复空引用（nil）错误

</details>

<details>
<summary>3.1</summary>

## 3.1

- 枚举公开的 AWS S3 存储桶
- fuzzing 模式
- 可指定 HTTP 方法
- 新增对 patterns 的支持。你现在可以指定一个包含模式的文件，其中的模式会逐个应用到每个词条上。文件中每一处 `{GOBUSTER}` 都会被替换为当前字典词条。请谨慎使用，因为这可能大幅增加发出的请求数量。
- 原本分配给 proxy 的短选项 `p` 现在被 pattern 标志占用

</details>

<details>
<summary>3.0</summary>

## 3.0

- 全新的 CLI 选项，各模式严格分离（`-m` 已被移除！）
- 性能优化与更好的连接处理
- 支持枚举 vhost 名称
- 支持提供自定义 HTTP 头

</details>
