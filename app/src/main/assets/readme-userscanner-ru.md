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

Мощный **2-в-1 OSINT-набор**, созданный для глубокой **разведки по email и именам пользователей**.

С **2720+ векторами сканирования в общей сложности** — включая **210+ сайтов, интегрированных с email**, и **2510+ платформ по именам пользователей** — вы можете за секунды картировать цифровые следы, анализировать поведение цели, раскрывать интересы, получать полные метаданные имён пользователей и проверять регистрацию аккаунтов.

---

## 💖 При поддержке спонсоров

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>Выйдите за рамки простого перебора аккаунтов.</strong> WebVetted превращает email или имя пользователя в полноценное расследование личности с глубокой OSINT-обогащённостью, данными об утечках, ИИ-анализом и интерактивным графом личности.</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>Начать расследование →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>Комплексная OSINT-платформа для профессиональных исследователей и аналитиков.</strong> Обратный поиск по email, номерам телефонов и именам пользователей с более чем 250 модулями. Автоматизируйте сбор разведданных с помощью наших мощных инструментов.</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>Начать работу →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>Надёжные прокси для веб-скрейпинга и автоматизации. Используйте промокод <em>KAIF15</em> для скидки 15%!</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>Начать со скидкой 15% →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>Ищете OSINT по номерам телефонов?</strong> Обратите внимание на наш другой проект <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a> — он раскрывает аккаунты, замаскированные email и фото профилей без единого SMS-уведомления.
  <a href="https://github.com/kaifcodec/phonsint"><strong>Изучить phonsint →</strong></a>
</p>

## ✨ Ключевые возможности

- 🔎 **Глубокая OSINT по email и именам пользователей:** поиск регистраций по email и расширенный анализ профилей по именам пользователей на более чем 2710 платформах.
- 👤 **Богатый сбор метаданных:** собирает аватары, описания в био, количество подписчиков, UID-номера, статусы продавцов и атрибуты аккаунтов.
- 🔀 **Движок кросс-сканирования и пивотов:** извлекает хэндлы, ссылки на профили и раскрытые email-адреса из первичных сканов, автоматически переходя по вторичным целевым векторам.
- 🤖 **Сервер Model Context Protocol (MCP):** нативная интеграция с ИИ-агентами для Claude Desktop, Cursor, Antigravity и LLM, позволяющая запускать автономные OSINT-сканы и рекурсивные пивоты.
- 🛡️ **Данные об утечках Hudson Rock (Infostealer):** запрос журналов утечек от инфостилер-малвари с флагом `--hudson` для корреляции высокоприоритетных целей.
- ⚡ **Высокопроизводительный параллельный движок:** построен на `httpx` и `curl_cffi` для максимальной конкурентности с автоматической имитацией TLS-отпечатков.
- 🔀 **Генератор перестановок и псевдонимов:** генерация вариаций имени пользователя на основе подстановочных символов для выявления тайпсквоттинга или альтернативных псевдонимов.
- 📂 **Отчёты в нескольких форматах:** автоматический экспорт в **PDF** (с фотографиями профилей), **JSON** и **CSV** для интеграции в конвейеры.
- 🌐 **Продвинутые прокси-пивоты:** встроенная ротация прокси с автодетектом протокола (`http`, `socks5`) и проверкой доступности перед сканом (`--validate-proxies`).
- 🎨 **Адаптивный терминальный UI:** динамическое отслеживание прогресса, самоподстраивающиеся сетки категорий (`-lu`/`-le`) и наглядный отчёт о статусах.

---

## 🚀 Установка

### 🐍 Через PyPI (рекомендуется)

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 Настройка виртуального окружения

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ Через Nix (Linux и macOS)

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 Руководство по использованию

### 1. Базовое сканирование имён пользователей и email

Сканирование одного имени пользователя или email-адреса по всем доступным модулям платформ:

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. Кросс-сканирование и разведка через пивоты

Скан по email доказывает существование аккаунта, но редко раскрывает хэндл. `--cross-scan` извлекает раскрытые хэндлы, ссылки на профили и вторичные email-адреса из профилей цели, переходя в многопроходную разведку по всем совпадающим платформам:

| Направление пивота | Что извлекается |
| :--- | :--- |
| `-e` → **username** | Хэндлы или ссылки на соцсети, раскрытые в профиле, зарегистрированном на email |
| `-u` → **username** | Вторичные псевдонимы, заявленные в соцпрофилях цели |
| `-u` → **email** | Публичные email-адреса, опубликованные на страницах профиля цели |
| `-e` → **email** | Вторичные адреса, раскрытые в первичных профилях по email |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *Оценка достоверности, правила классификации ссылок и модели стоимости описаны в **[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)**.*

### 3. Данные о заражениях малварью от Hudson Rock

Проверьте, попало ли имя пользователя или email-адрес цели в **журналы заражений инфостилер-малварью**:

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *Скриншоты вывода терминала и визуальные превью см. в **[docs/EXAMPLES.md](docs/EXAMPLES.md)**.*

### 4. Точечное сканирование по категориям и модулям

Сканируйте конкретные категории или отдельные модули либо выводите список доступных модулей в адаптивной сетке:

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. Массовое сканирование из файлов

Сканирование нескольких целей из входного файла (одна цель на строку):

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. Экспорт отчётов, опции и прокси

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. Интеграция с ИИ и LLM-агентами (MCP-сервер)

Подключите `user-scanner` напрямую к ИИ-ассистентам для кодинга и LLM-платформам через **Model Context Protocol (MCP)**. Это позволяет ИИ-агентам (Claude Desktop, Cursor, Antigravity, Open-WebUI) автономно исследовать хэндлы и email-адреса, совершать пивоты по раскрытым профилям и анализировать цифровые следы.

#### Запуск сервера

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### Конфигурация MCP-клиента

Добавьте `user-scanner` в конфигурацию вашего клиента (например, `claude_desktop_config.json` или `mcp_config.json`):

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### Доступные ИИ-инструменты

| Инструмент | Описание | Возможности |
| :--- | :--- | :--- |
| `scan_username` | Глубокая OSINT по имени пользователя и обогащение профиля на множестве платформ | Точечные сканы (`category`, `module`), рекурсивный `cross_scan`, подключение прокси, переключатели «громкости» вывода |
| `scan_email` | Глубокая проверка email и поиск аккаунтов на множестве платформ | Ограничение области цели, автоматические пивоты по ссылкам (`cross_scan`), собственные прокси, переключатели «громкости» вывода |
| `list_available_modules` | Динамический каталог и обнаружение модулей | Позволяет ИИ-агентам динамически запрашивать все поддерживаемые платформы и категории |

Неизвестное имя `category` или `module` отклоняется с ошибкой, предлагающей ближайшие корректные имена, поэтому опечатка никогда не вернёт пустой скан. Используйте `list_available_modules`, чтобы увидеть полный каталог.

---

## 📚 Центр документации

Изучите подробные руководства в каталоге [`docs/`](docs/):

- 📋 **[Справочник флагов CLI](docs/FLAGS.md)** — Полный разбор каждого флага и опции CLI.
- 🔀 **[Руководство по кросс-сканированию и пивотам](docs/CROSS_SCAN.md)** — Подробное руководство по многопроходной разведке через кросс-скан.
- 🔀 **[Руководство по синтаксису шаблонов](docs/PATTERNS.md)** — Подстановочные и перестановочные шаблоны для генерации имён пользователей.
- 🐍 **[Режим библиотеки](docs/USAGE.md)** — Программный вызов Python-движка из ваших собственных скриптов.
- 🌐 **[Руководство по прокси и сети](docs/PROXIES.md)** — Форматы ротации прокси, проверки работоспособности и устранение неполадок с региональными VPN.
- 🖼️ **[Галерея медиа и вывода](docs/EXAMPLES.md)** — Видеодемонстрации, записи терминала и превью-скриншоты.

---

## 🐍 Режим Python-библиотеки

Интегрируйте движок User Scanner напрямую в свои Python-скрипты:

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

> 💡 *Полную документацию по Python API и примеры пакетной проверки категорий см. в **[docs/USAGE.md](docs/USAGE.md)**.*

---

## 💖 Поддержите проект

Веб-платформы постоянно обновляют механизмы аутентификации. Поддержание более чем 2710 модулей сканирования требует круглосуточной вовлечённости, чтобы набор оставался надёжным и бесплатным для сообщества по кибербезопасности.

Если `user-scanner` сэкономил вам часы ручных пивотов или помог в ваших расследованиях, подумайте о поддержке проекта:

👉 **[Стать спонсором на GitHub](https://github.com/sponsors/kaifcodec)**

### Спонсоры проекта

Огромное спасибо нашим замечательным спонсорам, поддерживающим дальнейшую разработку `user-scanner`!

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

## 📜 Участие в разработке

Мы приветствуем вклад сообщества! Пожалуйста, ознакомьтесь с нашими **[Рекомендациями по участию](CONTRIBUTING.md)** перед открытием PR или добавлением новых модулей сканирования.

---

## ⚠️ Отказ от ответственности

Этот инструмент предоставляется строго в **образовательных целях**, для **авторизованных исследований безопасности** и **оборонительных OSINT-расследований**. Разработчики не несут никакой ответственности за любое злоупотребление, непредвиденные последствия или юридические действия, возникшие в результате использования этого ПО.
