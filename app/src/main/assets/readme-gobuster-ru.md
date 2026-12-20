# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 Введение

> Быстрый и гибкий инструмент брутфорса, написанный на Go

**Gobuster** — это высокопроизводительный инструмент брутфорса директорий/файлов, DNS и виртуальных хостов, написанный на Go. Он спроектирован быстрым, надёжным и простым в использовании для специалистов по безопасности и пентестеров.

## ✨ Возможности

- 🚀 **Высокая производительность**: многопоточное сканирование с настраиваемой конкурентностью
- 🔍 **Несколько режимов**: режимы директорий, DNS, виртуальных хостов, S3, GCS, TFTP и фаззинга
- 🛡️ **Ориентирован на безопасность**: создан для пентестинга и оценки безопасности
- 🐳 **Поддержка Docker**: доступен в виде Docker-контейнера
- 🔧 **Расширяемость**: сканирование по шаблонам и пользовательские словари

## 🎯 Что умеет Gobuster?

- **Перебор веб-директорий/файлов**: обнаружение скрытых директорий и файлов на веб-серверах
- **Поиск DNS-поддоменов**: поиск поддоменов с поддержкой wildcard
- **Обнаружение виртуальных хостов**: выявление виртуальных хостов на целевых веб-серверах
- **Перебор облачных хранилищ**: обнаружение открытых бакетов Amazon S3 и Google Cloud Storage
- **Поиск файлов на TFTP**: поиск файлов на TFTP-серверах
- **Пользовательский фаззинг**: гибкий фаззинг с настраиваемыми параметрами

## 🚀 Быстрый старт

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

## 📦 Установка

### Быстрая установка (рекомендуется)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**Требования**: Go 1.24 или выше

### Альтернативные способы установки

#### Использование бинарных релизов

Скачайте заранее скомпилированные бинарники со [страницы релизов](https://github.com/OJ/gobuster/releases).

#### Использование Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### Сборка из исходников

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### Устранение проблем с установкой

Если вы столкнулись с проблемами:

- Убедитесь, что установлен Go версии 1.24+: `go version`
- Проверьте переменные окружения `$GOPATH` и `$GOBIN`
- Убедитесь, что `$GOPATH/bin` присутствует в вашем `$PATH`

## 🎯 Использование

Gobuster использует подход на основе режимов. Каждый режим предназначен для конкретных задач перебора:

```bash
gobuster [mode] [options]
```

### Как получить справку

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 Доступные режимы

#### 🌐 Режим директорий (`dir`)

Перебор директорий и файлов на веб-серверах.

**Базовое использование:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**Расширенные опции:**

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

#### 🔍 Режим DNS (`dns`)

Обнаружение поддоменов через DNS-резолвинг.

**Базовое использование:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**Расширенные опции:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 Режим виртуальных хостов (`vhost`)

Обнаружение виртуальных хостов на веб-серверах.

**Базовое использование:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ Режим S3 (`s3`)

Перебор бакетов Amazon S3.

**Базовое использование:**

```bash
gobuster s3 -w bucket-names.txt
```

**С отладочным выводом:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ Режим TFTP (`tftp`)

Перебор файлов на TFTP-серверах.

**Базовое использование:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ Режим GCS (`gcs`)

Перебор бакетов Google Cloud Storage.

**Базовое использование:**

```bash
gobuster gcs -w bucket-names.txt
```

**С отладочным выводом:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Режим фаззинга (`fuzz`)

Пользовательский фаззинг с ключевым словом `FUZZ`.

**Базовое использование:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**Расширенные примеры:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 Поддержка

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### Нравится этот инструмент? Поддержите его!

Если вы уже поддерживаете нас — вы великолепны. Если нет — тоже неплохо! Хотите поддержать нас? [Станьте беккером](https://opencollective.com/gobuster#backer)!

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

Все средства, пожертвованные этому проекту, передаются на благотворительность. Полный журнал благотворительных пожертвований будет публиковаться в этом репозитории по мере их обработки.

## 💡 Распространённые сценарии использования

### Тестирование безопасности веб-приложений

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### DNS-разведка

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### Оценка облачных хранилищ

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 Устранение неполадок

### Частые проблемы

#### «Permission Denied» или «Access Denied»

- Попробуйте уменьшить количество потоков флагом `-t`
- Добавьте задержки между запросами с помощью `--delay`
- Используйте другой user agent флагом `-a`

#### «Connection Timeout»

- Увеличьте таймаут флагом `--timeout`
- Уменьшите количество потоков для медленных целей
- Проверьте своё интернет-соединение

#### «No Results Found»

- Убедитесь, что целевой URL доступен
- Попробуйте другие словари
- Проверьте фильтрацию по кодам статусов флагом `-s`

### Проблемы с производительностью

#### Медленное сканирование

- Увеличьте количество потоков флагом `-t` (но будьте осторожны и не «задушите» цель)
- Используйте меньшие, более прицельные словари

## 🎯 Лучшие практики

### Рекомендации по тестированию безопасности

1. **Всегда получайте надлежащее разрешение** перед тестированием любой цели
2. **Начинайте с малого количества потоков**, чтобы не перегружать серверы
3. **Используйте подходящие словари** для технологии цели
4. **Уважайте лимиты частоты запросов** и при необходимости вводите задержки
5. **Следите за своим сетевым трафиком**, чтобы избежать обнаружения

### Выбор словарей

- **Для веб-приложений**: используйте словари под конкретные технологии (PHP, ASP.NET и т.д.)
- **Для API**: сосредоточьтесь на распространённых эндпоинтах API и шаблонах версионирования
- **Для DNS**: используйте словари поддоменов с типовыми шаблонами
- **Для облачных хранилищ**: используйте шаблоны на основе названий компаний/брендов

### Управление выводом

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 Дополнительные ресурсы

### Рекомендуемые словари

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**Счастливого хакинга! 🚀**

_Помните: всегда тестируйте ответственно и с надлежащим разрешением._

# Изменения

<details>

<summary>3.8.2</summary>

## 3.8.2

- Исправлен расширенный режим, чтобы снова показывать полный URL

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Исправлено дублирование записей в расширенном режиме

</details>

<details>

<summary>3.8</summary>

## 3.8

- Добавлен флаг exclude-hostname-length для динамической подстройки exclude-length, от @0xyy66
- Исправлен фаззинг параметров запроса
- Добавлен флаг `--force` в режиме `dir`, позволяющий продолжить выполнение при ошибках предварительной проверки

</details>

<details>

<summary>3.7</summary>

## 3.7

- переход на новую CLI-библиотеку
- гораздо больше коротких опций благодаря новой CLI-библиотеке
- более дружелюбные к пользователю сообщения об ошибках
- наведён порядок в режиме DNS
- `show-cname` в режиме dns переименован в `check-cname`
- избавились от флага `verbose` и ввели вместо него `debug`
- команда version теперь также показывает некоторые переменные сборки для большей информативности
- переход на другую библиотеку pkcs12 для поддержки p12, сгенерированных openssl3 и использующих SHA256 HMAC
- комментарии в словарях (строки, начинающиеся с #) больше не игнорируются
- предупреждение в режиме vhost, если мог быть забыт переключатель --append-domain
- возможность исключать коды статусов и длину в режиме vhost
- добавлен automaxprocs для использования в Docker с ограничениями по CPU
- логирование HTTP-запросов при включённой отладке
- возможность фаззинга заголовка Host в режиме fuzz
- автоматическое отключение вывода прогресса при перенаправлении вывода
- исправлены лишние специальные символы при запуске с `--no-progress`
- предупреждение при использовании режима vhost с прокси и URL на базе http, так как это может работать не так, как ожидается
- добавлены параметры `interface` и `local-ip` для указания исходящего интерфейса HTTP-запросов
- добавлена поддержка пересогласования TLS (tls renegotiation)
- исправлен прогресс с шаблонами, от @acammack
- исправлено обнаружение backup-файлов, от @acammack
- поддержка tcp-протокола на DNS-серверах
- добавлена поддержка параметров URL-запроса

</details>

<details>
<summary>3.6</summary>

## 3.6

- Параметр смещения словаря (wordlist offset) для пропуска x строк словаря
- Предотвращение двойных слэшей при формировании URL в режиме dir
- Возможность указывать несколько значений и диапазонов в `--exclude-length`
- Параметр `no-fqdn` в DNS-брутфорсе для отключения использования системных search-доменов. Это должно ускорить работу, если у вас настроены search-домены. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Поддержка диапазонов в кодах статусов и чёрном списке кодов статусов. Пример: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Включена поддержка TLS1.0 и TLS1.1
- Добавлен режим TFTP для поиска файлов на TFTP-серверах

</details>

<details>
<summary>3.3</summary>

## 3.3

- Поддержка TLS-клиентских сертификатов / mtls
- Поддержка загрузки расширений из файла
- Поддержка фаззинга POST-тела, HTTP-заголовков и basic auth
- Новая опция для отказа от канонизации имён заголовков

</details>

<details>
<summary>3.2</summary>

## 3.2

- Используется go 1.19
- Корректное использование контекстов
- Избавление от флага wildcard (кроме режима DNS)
- Цветной вывод
- Повтор при таймауте
- Перебор бакетов Google Cloud
- Исправлены ошибки nil-ссылок

</details>

<details>
<summary>3.1</summary>

## 3.1

- Перебор публичных бакетов AWS S3
- Режим фаззинга
- Указание HTTP-метода
- Добавлена поддержка шаблонов. Теперь можно указать файл с шаблонами, которые применяются к каждому слову, по одному в строке. Каждое вхождение термина `{GOBUSTER}` в нём будет заменено текущим элементом словаря. Используйте с осторожностью, так как это может значительно увеличить количество выполняемых запросов.
- Короткий флаг `p`, который ранее был закреплён за прокси, теперь используется флагом шаблона

</details>

<details>
<summary>3.0</summary>

## 3.0

- Новые опции CLI, поэтому режимы строго разделены (`-m` больше нет!)
- Оптимизации производительности и улучшенная обработка соединений
- Возможность перебора имён vhost
- Опция для указания пользовательских HTTP-заголовков

</details>
