<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** — это инструмент для OSINT по электронной почте и охоты за утечками, использующий [различные сервисы утечек и разведки](#apis), а также локальные утечки, такие как «Collection1» Троя Ханта и печально известный торрент «Breach Compilation».  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: Содержание

- [Содержание](#book-Содержание)
- [Возможности](#tangerine-Возможности)
    - [API](#API)
- [Использование](#tangerine-Использование)
- [Примеры использования](#tangerine-Примеры-использования)
- [Благодарности и авторы](#tangerine-Благодарности-и-авторы)
- [Связанные проекты с открытым исходным кодом](#tangerine-Связанные-проекты-с-открытым-исходным-кодом)


----


##  :tangerine: Возможности

* :mag_right: Поиск email-адресов по шаблону (регулярные выражения) — удобно при чтении вывода других инструментов
* :earth_africa: Передача URL для прямого поиска и захвата email-адресов на страницах
* :dizzy: Свободные шаблоны для локального поиска ("john.smith", "evilcorp")
* :package: Простая установка. Доступен через `pip`, требуется только `requests`
* :white_check_mark: Массовое чтение файлов для выбора целей
* :memo: Вывод в CSV-файл или JSON
* :muscle: Совместимость со скриптами торрента «Breach Compilation»
* :house: Локальный поиск по открытым текстам и сжатым .gz-файлам с использованием мультипроцессинга
  * :cyclone: Совместимость с «Collection#1»
* :fire: Получение связанных email-адресов
* :dragon_face: Преследование связанных email-адресов путём добавления их в текущий поиск
* :crown: Поддержка премиум-сервисов поиска для опытных пользователей
* :factory: Собственные запросы к премиум-API. Поддержка username, hash, ip, domain, password и не только
* :books: Объединение результатов утечек по всем целям и методам
* :eyes: Опция скрытия паролей для демонстраций
* :rainbow: Восхитительные цвета

---

### :package: `pip3 install h8mail`

-----



####  API
| Сервис | Функции | Статус |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | Количество утечек с email-адресом | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | URL-адреса текстовых файлов, упоминающих цели | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Публичный | Количество связанных email-адресов | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Сервис (бесплатный тариф) | Связанные email-адреса в открытом виде, преследование | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Сервис | Пароли в открытом виде, хэши и соли, имена пользователей, IP — Быстро :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Публичный | Количество результатов поиска по утечкам | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Сервис | Пароли в открытом виде, хэши и соли, имена пользователей, IP, домен | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Сервис (бесплатный) | Последнее появление в утечках, профили в социальных сетях | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Сервис (бесплатный) | Пароли в открытом виде, хэши и соли, имена пользователей, IP, домен | :construction: |
| [Dehashed.com](https://dehashed.com/) - Сервис | Пароли в открытом виде, хэши и соли, имена пользователей, IP, домен | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Сервис (бесплатный пробный период) | Пароли в открытом виде, хэши и соли, имена пользователей, IP, домен, биткоин-кошельки, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Сервис (бесплатный) | Пароли в открытом виде, хэши и соли, имена пользователей, домен | :construction: :key: |

*:key: — требуется API-ключ*  




-----

##  :tangerine: Использование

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

## :tangerine: Примеры использования

###### Запрос по одной цели

```bash
$ h8mail -t target@example.com
```

###### Запрос по списку целей, указание конфигурационного файла для API-ключей, вывод в `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Запрос по списку целей против локальной копии Breach Compilation, передача API-ключа для [Snusbase](https://snusbase.com/) из командной строки
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Запрос без выполнения вызовов API против локальной копии Breach Compilation
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### Локальный поиск по всем .gz-файлам целей, найденных в targets.txt, пропуск проверок по умолчанию

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### Проверка дампа в открытом тексте на наличие цели. Добавление следующих 10 связанных email-адресов в список целей для проверки. Чтение ключей из командной строки

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### Запрос по имени пользователя. Чтение ключей из командной строки

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### Запрос по IP-адресу. Преследование всех связанных целей. Чтение ключей из командной строки


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### Получение содержимого URL (командная строка + файл). Захват всех найденных email-адресов


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: Благодарности и авторы

* [Snusbase](https://snusbase.com/) — за дружелюбное отношение к разработчикам
* [kodykinzie](https://twitter.com/kodykinzie) — за отличную [статью с введением и пошаговым руководством](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) и [видео](https://www.youtube.com/watch?v=z8G_vBBHtfA) об установке и использовании h8mail
* [Leak-Lookup](https://leak-lookup.com/) — за дружелюбное отношение к разработчикам
* [Dehashed](https://dehashed.com/) — за дружелюбное отношение к разработчикам  
* Интеграция h8mail с PyPI во многом основана на работе audreyr над [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage)
* Логотип создан с помощью Hatchful от Shopify
* [Jake Creps](https://twitter.com/jakecreps) — за его [введение в h8mail v2](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) — за то, что сделал scylla.so доступной. Обязательно [поддержите](https://www.buymeacoffee.com/Eiw47ImnT) его, если можете
* [IntelX](https://intelx.io) — за дружелюбное отношение к разработчикам
* [Breachdirectory.tk](https://breachdirectory.tk) — за дружелюбное отношение к разработчикам

:purple_heart: **h8mail можно найти в:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: Связанные проекты с открытым исходным кодом
* [WhatBreach](https://github.com/Ekultek/WhatBreach) от Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster) от s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery) от g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker) от woj-ciech
* [buster](https://github.com/sham00n/buster) от sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger) от ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb) от davidtavarez


-----

## :tangerine: Примечания

* Поставщики сервисов, желающие быть интегрированными, могут написать мне на `k at khast3x dot club` (PGP приветствуется)
* h8mail поддерживается в моё свободное время. Отзывы и истории подвигов приветствуются.
* Лицензия — BSD с 3 пунктами
* Мой код [подписан](https://help.github.com/en/articles/signing-commits) моим PGP-ключом [Keybase](https://keybase.io/ktx). Получить его можно так:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*Если вы хотите оставаться в курсе новостей этого проекта:*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
