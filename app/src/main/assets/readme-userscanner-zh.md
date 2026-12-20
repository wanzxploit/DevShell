# User Scanner

<p align="center">
  <img src="https://github.com/user-attachments/assets/49ec8d24-665b-4115-8525-01a8d0ca2ef4" alt="User Scanner Logo" width="600" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1.5.2.5-blueviolet?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/pepy/dt/user-scanner?style=for-the-badge" />
  <a href="https://discord.gg/tVNrKVXb49" target="_blank">
     <img src="https://img.shields.io/badge/Discord-Join%20Chat-7289da?style=for-the-badge&logo=discord&logoColor=white" alt="Discord" />
  </a>
  <a href="https://user-scanner.app?utm_source=github&utm_medium=readme&utm_campaign=repo-badge" target="_blank">
     <img src="https://img.shields.io/badge/Web%20App-user--scanner.app-000000?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Web App" />
  </a>
</p>


<p align="center">
  <a href="https://trendshift.io/repositories/16556" target="_blank">
    <img src="https://trendshift.io/api/badge/repositories/16556" alt="kaifcodec%2Fuser-scanner | Trendshift" width="250" height="55"/>
  </a>
</p>

---

一套强大的**二合一 OSINT 套件**，专为深度的**电子邮箱与用户名情报**而打造。

凭借 **2720+ 个扫描向量**——包括 **210+ 个邮箱集成站点**和 **2510+ 个用户名平台**——你可以在数秒内绘制数字足迹、分析目标行为、挖掘兴趣点、获取用户名的完整元数据，并验证账号注册情况。

---

## 💖 赞助商

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>超越单纯的账号枚举。</strong>WebVetted 将一个邮箱或用户名转化为完整的身份调查：深度 OSINT 增强、泄露情报、AI 分析，以及交互式身份图谱。</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>开始调查 →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>面向专业调查人员和分析人员的综合 OSINT 平台。</strong>反向查询邮箱、电话号码和用户名，覆盖 250+ 个模块。使用我们强大的工具自动化你的情报收集工作。</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>立即开始 →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>为网页抓取和自动化获取可靠代理。使用优惠码 <em>KAIF15</em> 可享 85 折（15% OFF）！</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>以 85 折立即开始 →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>正在寻找电话号码 OSINT 工具？</strong>看看我们的另一个项目 <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a>，可以在零短信提醒的情况下挖掘账号、掩码邮箱和头像照片。
  <a href="https://github.com/kaifcodec/phonsint"><strong>探索 phonsint →</strong></a>
</p>

## ✨ 核心特性

- 🔎 **深度邮箱与用户名 OSINT：**查询邮箱注册情况，并对 2710+ 个平台执行高级用户名画像分析。
- 👤 **丰富的元数据抓取：**抓取头像、简介描述、粉丝数、UID 编号、卖家状态和账号属性。
- 🔀 **交叉扫描与跳转引擎：**从初始扫描中挖掘句柄、个人资料链接和暴露的邮箱地址，并在二级目标向量之间自动跳转。
- 🤖 **模型上下文协议（MCP）服务器：**为 Claude Desktop、Cursor、Antigravity 和各类 LLM 提供原生 AI 代理集成，以运行自主 OSINT 扫描和递归跳转。
- 🛡️ **Hudson Rock 信息窃取型恶意软件泄露情报：**使用 `--hudson` 标志查询信息窃取型恶意软件泄露日志，用于高优先级目标关联。
- ⚡ **高吞吐并行引擎：**由 `httpx` 和 `curl_cffi` 驱动，实现最大并发，并自动进行 TLS 指纹模拟。
- 🔀 **排列组合与别名生成器：**基于通配符的用户名变体生成，用于捕捉误植域名式抢注（typosquatting）或备用别名。
- 📂 **多格式报告：**自动导出为 **PDF**（含头像照片）、**JSON** 和 **CSV**，便于接入流水线。
- 🌐 **高级代理跳转：**内置代理轮换，支持协议自动检测（`http`、`socks5`）以及扫描前的可达性检查（`--validate-proxies`）。
- 🎨 **自适应终端 UI：**动态进度跟踪、自适应分类网格（`-lu`/`-le`）以及清晰的状态报告。

---

## 🚀 安装

### 🐍 通过 PyPI（推荐）

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 虚拟环境配置

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ 通过 Nix（Linux 和 macOS）

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 使用指南

### 1. 基础用户名与邮箱扫描

在所有可用的平台模块中扫描单个用户名或邮箱地址：

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. 交叉扫描与跳转情报

邮箱扫描能够证明某个账号存在，但很少能揭示句柄。`--cross-scan` 会从目标资料中挖掘暴露的句柄、个人资料链接和次级邮箱地址，并跳转到对所有匹配平台的多轮侦察：

| 跳转方向 | 挖掘内容 |
| :--- | :--- |
| `-e` → **用户名** | 在该邮箱注册的资料上暴露的句柄或社交链接 |
| `-u` → **用户名** | 在目标社交资料中公开的次级别名 |
| `-u` → **邮箱** | 在目标资料页面上公开发布的邮箱地址 |
| `-e` → **邮箱** | 由初始邮箱资料暴露的次级地址 |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *有关置信度评分、链接分类规则和成本模型，请参阅 **[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)**。*

### 3. Hudson Rock 恶意软件泄露情报

检查目标用户名或邮箱地址是否出现在**信息窃取型恶意软件感染日志**中：

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *要查看输出终端截图和可视化预览，请参阅 **[docs/EXAMPLES.md](docs/EXAMPLES.md)**。*

### 4. 定向分类与模块扫描

扫描特定分类或单个模块，或以自适应网格形式列出可用模块：

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. 批量文件扫描

从输入文件批量扫描多个目标（每行一个目标）：

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. 报告导出、选项与代理

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. AI 与 LLM 代理集成（MCP 服务器）

通过**模型上下文协议（MCP）**将 `user-scanner` 直接连接到 AI 编程助手和 LLM 平台。这使 AI 代理（Claude Desktop、Cursor、Antigravity、Open-WebUI）能够自主调查句柄和邮箱、基于暴露的资料进行跳转，并分析数字足迹。

#### 启动服务器

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### MCP 客户端配置

将 `user-scanner` 添加到你的客户端配置文件（例如 `claude_desktop_config.json` 或 `mcp_config.json`）：

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### 暴露的 AI 工具

| 工具 | 描述 | 能力 |
| :--- | :--- | :--- |
| `scan_username` | 跨平台的深度用户名 OSINT 与资料增强 | 定向扫描（`category`、`module`）、递归 `cross_scan`、代理注入、详细程度开关 |
| `scan_email` | 跨平台的深度邮箱验证与账号发现 | 目标范围限定、自动链接跳转（`cross_scan`）、自定义代理、详细程度开关 |
| `list_available_modules` | 动态目录与模块发现 | 允许 AI 代理动态查询所有支持的平台和分类 |

未知的 `category` 或 `module` 名称会被拒绝并返回一个错误，该错误会提示最接近的有效名称，因此拼写错误永远不会变成一次空结果的扫描。使用 `list_available_modules` 可查看完整目录。

---

## 📚 文档中心

在 [`docs/`](docs/) 目录中浏览详细的文档指南：

- 📋 **[CLI 标志参考](docs/FLAGS.md)** — 每个 CLI 标志和选项的完整说明。
- 🔀 **[交叉扫描与跳转指南](docs/CROSS_SCAN.md)** — 多轮交叉扫描侦察的深入指南。
- 🔀 **[模式语法指南](docs/PATTERNS.md)** — 用于用户名生成的通配符与排列模式。
- 🐍 **[库模式指南](docs/USAGE.md)** — 从你自己的脚本中以编程方式调用 Python 引擎。
- 🌐 **[代理与网络指南](docs/PROXIES.md)** — 代理轮换格式、健康检查以及区域性 VPN 故障排查。
- 🖼️ **[媒体与输出展示](docs/EXAMPLES.md)** — 视频演示、终端录制和截图预览。

---

## 🐍 Python 库模式

将 User Scanner 引擎直接集成到你的 Python 脚本中：

```python
import asyncio
from user_scanner.core import engine
from user_scanner.email_scan.shopping import etsy

async def main():
    # Engine validates target against module and returns Result object
    result = await engine.check(etsy, "test@gmail.com")
    print(result.to_json())

asyncio.run(main())
```

> 💡 *有关完整的 Python API 文档和批量分类检查示例，请参阅 **[docs/USAGE.md](docs/USAGE.md)**。*

---

## 💖 支持本项目

Web 平台的认证流程在不断更新。维护超过 2710+ 个扫描模块需要全天候的投入，才能让这套套件持续为网络安全社区保持可靠和免费。

如果 `user-scanner` 为你节省了大量手动跳转排查的时间，或为你的调查提供了帮助，请考虑支持本项目：

👉 **[在 GitHub 上赞助](https://github.com/sponsors/kaifcodec)**

### 项目赞助者

非常感谢支持 `user-scanner` 持续开发的各位出色赞助者！

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/soxoj">
        <img src="https://github.com/soxoj.png?size=100" width="50px;" alt="soxoj"/>
        <br />
        <sub><b>@soxoj</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/hienyimba">
        <img src="https://github.com/hienyimba.png?size=100" width="50px;" alt="hienyimba"/>
        <br />
        <sub><b>@hienyimba</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/InDieTasten">
        <img src="https://github.com/InDieTasten.png?size=100" width="50px;" alt="InDieTasten"/>
        <br />
        <sub><b>@InDieTasten</b></sub>
      </a>
    </td>
  </tr>
</table>

---

## 📜 参与贡献

我们欢迎社区贡献！在提交 PR 或上传新的扫描模块之前，请先阅读我们的**[贡献指南](CONTRIBUTING.md)**。

---

## ⚠️ 免责声明

本工具严格用于**教育目的**、**经授权的安全研究**以及**防御性 OSINT 调查**。开发者对因部署本软件而导致的任何滥用、意外后果或法律行为不承担任何责任。
