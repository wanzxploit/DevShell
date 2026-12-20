
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       Многие модули были написаны David (dot) Maciejak @ gmail (dot) com
                 Код BFG написан Jan Dlabal <dlabaljan@gmail.com>

  		    Лицензия AGPLv3 (см. файл LICENSE)

           Пожалуйста, не используйте в военных или секретных
                          организациях или в незаконных целях.
      (Это пожелание автора, не имеющее обязательной силы. Многие люди,
       работающие в таких организациях, всё равно не заботятся о законах
            и этике. Вы не из «хороших», если игнорируете это.)

           ПРИМЕЧАНИЕ: Нет, это не задумывалось как markdown-документ! олдскул!


Актуальную версию Hydra из GitHub можно напрямую скачать через Docker:
```
docker pull vanhauser/hydra
```


ВВЕДЕНИЕ
--------
Самая большая уязвимость в безопасности — это пароли, как показывает
каждое исследование безопасности паролей.
Этот инструмент — код уровня proof-of-concept, дающий исследователям и
консультантам по безопасности возможность показать, насколько легко
можно получить несанкционированный удалённый доступ к системе.

ЭТОТ ИНСТРУМЕНТ ПРЕДНАЗНАЧЕН ТОЛЬКО ДЛЯ ЗАКОННЫХ ЦЕЛЕЙ!

Уже существует несколько инструментов для взлома логинов; однако ни один
из них не поддерживает более одного протокола для атаки и не поддерживает
параллельные подключения.

Он тестировался на чистую компиляцию в Linux, Windows/Cygwin, Solaris,
FreeBSD/OpenBSD, QNX (Blackberry 10) и MacOS.

В настоящее время инструмент поддерживает следующие протоколы:
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 и v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC и XMPP.

Однако движок модулей для новых сервисов очень прост, поэтому пройдёт
немного времени, и ещё больше сервисов будут поддерживаться.
Ваша помощь в написании, улучшении или исправлении модулей очень
приветствуется!! :-)



ГДЕ ПОЛУЧИТЬ
------------
Новейшую релизную/производственную версию Hydra всегда можно найти на
странице проекта: https://github.com/vanhauser-thc/thc-hydra/releases
Если вас интересует текущее состояние разработки, публичный репозиторий
разработки находится на GitHub:
  svn co https://github.com/vanhauser-thc/thc-hydra
 или
  git clone https://github.com/vanhauser-thc/thc-hydra
Используйте версию разработки на свой страх и риск. Она содержит новые
функции и новые баги. Что-то может не работать!

Либо (и это проще), вы можете скачать его как Docker-контейнер:
```
docker pull vanhauser/hydra
```


КАК СКОМПИЛИРОВАТЬ
------------------
Чтобы сконфигурировать, скомпилировать и установить Hydra, просто введите:

```
./configure
make
make install
```

Если вам нужен модуль SSH, придётся настроить в вашей системе libssh
(не libssh2!), возьмите её с https://www.libssh.org; для поддержки ssh v1
также нужно добавить опцию "-DWITH_SSH1=On" в командную строку cmake.
ВАЖНО: если вы компилируете на macOS, вы обязаны это сделать — не
устанавливайте libssh через Homebrew.

Если вы используете Ubuntu/Debian, следующая команда установит
дополнительные библиотеки, нужные для нескольких необязательных модулей
(учтите, что некоторые из них могут отсутствовать в вашем дистрибутиве):

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

Это включит все необязательные модули и возможности, кроме Oracle,
SAP R/3, NCP и протокола Apple filing protocol — их нужно будет скачать
и установить с сайтов производителей.

Для всех остальных Linux-производных и систем на базе BSD используйте
системный установщик ПО и ищите библиотеки с похожими названиями, как в
команде выше. Во всех остальных случаях придётся скачать все библиотеки
с исходным кодом и скомпилировать их вручную.



ПОДДЕРЖИВАЕМЫЕ ПЛАТФОРМЫ
------------------------
- Все платформы UNIX (Linux, *BSD, Solaris и т.д.)
- MacOS (по сути клон BSD)
- Windows с Cygwin (как IPv4, так и IPv6)
- Мобильные системы на базе Linux, MacOS или QNX (например, Android, iPhone, Blackberry 10, Zaurus, iPaq)



КАК ПОЛЬЗОВАТЬСЯ
----------------
Если вы просто введёте `hydra`, то увидите краткий обзор доступных
важных опций.
Введите `./hydra -h`, чтобы увидеть все доступные параметры командной строки.

Обратите внимание, что файлы логинов/паролей НЕ входят в комплект.
Создайте их сами.
Однако список паролей по умолчанию присутствует; используйте
"dpl4hydra.sh" для его генерации.

Для пользователей Linux доступен GTK GUI; попробуйте `./xhydra`

Синтаксис для работы из командной строки следующий:
 Для атаки на одну цель или сеть можно использовать новый стиль "://":
  hydra [некоторые опции командной строки] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 Старый режим тоже можно использовать для этого, и, кроме того, если вы
 хотите задать цели из текстового файла, вы *обязаны* использовать его:

```
hydra [некоторые опции командной строки] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

Через опции командной строки вы указываете, какие логины и пароли
пробовать, следует ли использовать SSL, сколько параллельных задач
использовать для атаки и т.д.

PROTOCOL — это протокол, который вы хотите использовать для атаки,
например, ftp, SMTP, http-get и многие другие
TARGET — это цель, которую вы хотите атаковать
MODULE-OPTIONS — необязательные значения, специфичные для модуля PROTOCOL

ПЕРВОЕ — выберите свою цель
 У вас есть три варианта указать цель, которую вы хотите атаковать:
 1. Одна цель в командной строке: просто укажите IP или DNS-адрес
 2. Диапазон сети в командной строке: CIDR-нотация, например "192.168.0.0/24"
 3. Список хостов в текстовом файле: по одной записи в строке (см. ниже)

ВТОРОЕ — выберите свой протокол
 Старайтесь избегать telnet, так как он ненадёжен для определения
 корректной или неверной попытки входа.
 Используйте сканер портов, чтобы увидеть, какие протоколы включены на цели.

ТРЕТЬЕ — проверьте, есть ли у модуля необязательные параметры
  hydra -U PROTOCOL
  например hydra -U smtp

ЧЕТВЁРТОЕ — порт назначения
  Это необязательно; если порт не указан, используется стандартный
  порт по умолчанию для PROTOCOL.
  Если вы указали использовать SSL (опция "-S"), по умолчанию используется
  стандартный SSL-порт.


Если вы используете нотацию "://", вы должны использовать квадратные
скобки "[" "]", если хотите задать IPv6-адреса или CIDR-нотацию
("192.168.0.0/24") для атаки:
  hydra [некоторые опции командной строки] ftp://[192.168.0.0/24]/
  hydra [некоторые опции командной строки] -6 smtps://[2001:db8::1]/NTLM

Обратите внимание, что всё, что делает Hydra по умолчанию, работает
только с IPv4!
Если вы хотите атаковать IPv6-адреса, нужно добавить опцию "-6"
командной строки. Тогда все атаки будут выполняться только по IPv6!

Если вы хотите задать цели через текстовый файл, вы не можете
использовать нотацию "://", а должны использовать старый стиль и просто
указать протокол (и опции модуля):
  hydra [некоторые опции командной строки] -M targets.txt ftp
Вы также можете указать порт для каждой записи цели, добавив ":<порт>"
после записи цели в файле, например:

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

Обратите внимание, что если вы хотите атаковать IPv6-цели, вы должны
указать опцию -6 и *обязательно* поместить IPv6-адреса в квадратные
скобки в файле(!) вот так:

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

ЛОГИНЫ И ПАРОЛИ
---------------
У вас есть множество вариантов атаки с логинами и паролями.
С опциями -l для логина и -p для пароля вы говорите Hydra, что это
единственный логин и/или пароль, который следует попробовать.
С опциями -L для логинов и -P для паролей вы указываете текстовые файлы
с записями.
Например:

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

Кроме того, вы можете подбирать пароли на основе логина с помощью опции
"-e". У опции "-e" есть три параметра:

```
s - попробовать логин как пароль
n - попробовать пустой пароль
r - развернуть логин и попробовать его как пароль
```

Если вы хотите, например, попробовать "логин как пароль" и "пустой
пароль", укажите в командной строке "-e sn".

Но есть ещё два режима подбора паролей помимо -p/-P:
Вы можете использовать текстовый файл, где пара логин и пароль
разделена двоеточием, например:

```
admin:password
test:test
foo:bar
```

Это распространённый формат списка аккаунтов по умолчанию, который
также генерируется входящим в состав Hydra генератором файлов аккаунтов
по умолчанию dpl4hydra.sh.
Такой текстовый файл используется с опцией -C — обратите внимание, что
в этом режиме нельзя использовать опции -l/-L/-p/-P (а вот -e nsr можно).
Пример:

```
hydra -C default_accounts.txt ftp://localhost/
```

И наконец, есть режим перебора (brute-force) с опцией -x (которую нельзя
использовать вместе с -p/-P/-C):

```
-x минимальная_длина:максимальная_длина:набор_символов
```

В определении набора символов `a` — это строчные буквы, `A` — прописные
буквы, `1` — цифры, а для всего остального используется их реальное
представление.
Примеры:

```
-x 1:3:a generate passwords from length 1 to 3 with all lowercase letters
-x 2:5:/ generate passwords from length 2 to 5 containing only slashes
-x 5:8:A1 generate passwords from length 5 to 8 with uppercase and numbers
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v generates length 3 passwords with all 95 characters, and verbose.
```

Пример:

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

ОСОБЫЕ ОПЦИИ ДЛЯ МОДУЛЕЙ
------------------------
Через третий параметр командной строки (TARGET SERVICE OPTIONAL) или
опцию -m командной строки можно передать модулю одну опцию.
Многие модули её используют; для некоторых она обязательна!

Чтобы увидеть особую опцию модуля, введите:

  hydra -U <module>

например

  ./hydra -U http-post-form

Особые опции можно передать через параметр -m, как третий параметр
командной строки или в формате service://target/option.

Примеры (все они равнозначны):

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

ВОССТАНОВЛЕНИЕ ПРЕРВАННОЙ/АВАРИЙНО ЗАВЕРШЁННОЙ СЕССИИ
----------------------------------------------------
Когда Hydra прерывается по Control-C, уничтожается или падает, она
оставляет файл "hydra.restore", содержащий всю необходимую информацию
для восстановления сессии. Этот файл сессии записывается каждые 5 минут.
ПРИМЕЧАНИЕ: файл hydra.restore НЕЛЬЗЯ скопировать на другую платформу
(например, с little endian на big endian или с Solaris на AIX)

КАК СКАНИРОВАТЬ/ВЗЛАМЫВАТЬ ЧЕРЕЗ ПРОКСИ
--------------------------------------
Переменная окружения HYDRA_PROXY_HTTP задаёт веб-прокси (это работает
только для HTTP-сервисов!).
Допустим следующий синтаксис:

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

Последний пример — это текстовый файл, содержащий до 64 прокси (в том
же формате определения, что и в других примерах).

Для всех остальных сервисов используйте переменную HYDRA_PROXY для
сканирования/взлома.
Она использует тот же синтаксис, например:

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

например:

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

ДОПОЛНИТЕЛЬНЫЕ СОВЕТЫ
---------------------
* Отсортируйте свои файлы паролей по вероятности и используйте опцию -u,
  чтобы находить пароли гораздо быстрее!
* Удалите дубликаты из файлов словарей (uniq)! Это может сэкономить вам
  кучу времени :-)
    cat words.txt | sort | uniq > dictionary.txt
* Если вы знаете, что на цели действует политика паролей (пользователям
  разрешено выбирать только пароли минимальной длины 6, содержащие хотя
  бы одну букву и одну цифру и т.д.), используйте инструмент
  pw-inspector, поставляемый вместе с пакетом hydra, чтобы сократить
  список паролей:
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


ВЫВОД РЕЗУЛЬТАТОВ
-----------------

Результаты выводятся в stdio вместе с остальной информацией. С помощью
опции -o командной строки результаты также могут быть записаны в файл.
С помощью -b можно задать формат вывода. На текущий момент поддерживаются:

* `text`   - формат обычного текста
* `jsonv1` - JSON-данные по версии 1.x схемы (определена ниже).
* `json`   - JSON-данные по последней версии схемы; на данный момент есть
             только версия 1.

При использовании JSON-вывода файл результатов может оказаться
некорректным JSON, если при запуске Hydra произошли серьёзные ошибки.


JSON-схема
----------
Вот пример JSON-вывода. Примечания к некоторым полям:

* `errormessages` - массив из нуля или более строк, которые обычно
   выводятся в stderr в конце работы Hydra. Текст очень свободной формы.
* `success` - признак того, что Hydra отработала корректно, без ошибок
   (**НЕ** признак того, что пароли были найдены). Значение этого
   параметра — JSON-значение `true` или `false` в зависимости от
   завершения.
* `quantityfound` - Сколько комбинаций имя пользователя+пароль было
   найдено.
* `jsonoutputversion` - Версия схемы: 1.00, 1.01, 1.11, 2.00, 2.03 и т.д.
   Hydra всегда делает вторую часть версии двузначной, чтобы упростить
   обработку для нижестоящих процессоров (в отличие от v1.1 против
   v1.10). Младшие версии аддитивны, поэтому 1.02 будет содержать больше
   полей, чем версия 1.00, и будет обратно совместима. Версия 2.x
   нарушит что-то в выводе версии 1.x.

Пример версии 1.00:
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


СКОРОСТЬ
--------
Благодаря функции параллелизации этот инструмент для взлома паролей
может быть очень быстрым; однако это зависит от протокола. Самые
быстрые — как правило, POP3 и FTP.
Поэкспериментируйте с опцией задач (-t), чтобы ускорить процесс! Чем
выше — тем быстрее ;-) (но слишком высокое значение — и сервис
отключается)



СТАТИСТИКА
----------
Запуск против SuSE Linux 7.2 на localhost с файлом "-C FILE", содержащим
295 записей (294 неверные попытки логина, 1 корректная). Каждый тест
запускался три раза (для "1 задачи" — только один раз), и фиксировалось
среднее значение.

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
Примечание: для telnet тайминги при 64–128 задачах могут СИЛЬНО
различаться! Например, при 128 задачах четыре запуска дали тайминги от
28 до 97 секунд!
Причина этого неизвестна...

подборов на задачу (округлено вверх):

  295	74	38	19	10	6	5	3	3

возможных подборов на подключение (зависит от серверного ПО и конфигурации):

  telnet	4
	ftp	6
	pop3	1
	imap	3



БАГИ И ФУНКЦИИ
--------------
Hydra:
Пишите мне или Дэвиду, если вы нашли баги или написали новый модуль.
vh@thc.org (и укажите "antispam" в строке темы)


Для шифрования писем на vh@thc.org следует использовать PGP:

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
