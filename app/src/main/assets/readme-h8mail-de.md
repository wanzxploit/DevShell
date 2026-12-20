<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** ist ein E-Mail-OSINT- und Leak-Hunting-Werkzeug, das [verschiedene Leak- und Reconnaissance-Dienste](#apis) oder lokale Leaks wie Troy Hunts „Collection1" und den berüchtigten „Breach Compilation"-Torrent nutzt.  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: Inhaltsverzeichnis

- [Inhaltsverzeichnis](#book-Table-of-Content)
- [Funktionen](#tangerine-Features)
    - [APIs](#APIs)
- [Verwendung](#tangerine-Usage)
- [Verwendungsbeispiele](#tangerine-Usage-examples)
- [Danksagungen & Credits](#tangerine-Thanks--Credits)
- [Verwandte Open-Source-Projekte](#tangerine-Related-open-source-projects)


----


##  :tangerine: Funktionen

* :mag_right: Mustererkennung für E-Mails (reguläre Ausdrücke), nützlich zum Einlesen von Ausgaben anderer Tools
* :earth_africa: URLs übergeben, um E-Mails auf Seiten direkt zu finden und anzugreifen
* :dizzy: Ungefähre Muster für lokale Suchen („john.smith", „evilcorp")
* :package: Problemlose Installation. Verfügbar über `pip`, benötigt nur `requests`
* :white_check_mark: Massenauslesen von Dateien für die Zielbestimmung
* :memo: Ausgabe in CSV-Datei oder JSON
* :muscle: Kompatibel mit den Skripten des „Breach Compilation"-Torrents
* :house: Lokale Suche in Klartext- und komprimierten .gz-Dateien mittels Multiprocessing
  * :cyclone: Kompatibel mit „Collection#1"
* :fire: Verwandte E-Mails ermitteln
* :dragon_face: Verwandten E-Mails nachjagen, indem man sie zur laufenden Suche hinzufügt
* :crown: Unterstützung Premium-Lookup-Dienste für fortgeschrittene Nutzer
* :factory: Benutzerdefinierte Premium-API-Abfragen. Unterstützt Benutzername, Hash, IP, Domain und Passwort sowie mehr
* :books: Zusammenfassung der Leak-Ergebnisse für alle Ziele und Methoden
* :eyes: Enthält Option zum Verbergen von Passwörtern für Demonstrationen
* :rainbow: Köstliche Farben

---

### :package: `pip3 install h8mail`

-----


####  APIs
| Dienst | Funktionen | Status |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | Anzahl der E-Mail-Leaks | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | URLs von Textdateien, die Ziele erwähnen | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Öffentlich | Anzahl verwandter E-Mails | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Dienst (kostenlose Stufe) | Klartext-verwandte E-Mails, Chasing | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Dienst | Klartext-Passwörter, Hashes und Salts, Benutzernamen, IPs - Schnell :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Öffentlich | Anzahl durchsuchbarer Leak-Ergebnisse | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Dienst | Klartext-Passwörter, Hashes und Salts, Benutzernamen, IPs, Domain | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Dienst (kostenlos) | Zuletzt in Leaks gesehen, Social-Media-Profile | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Dienst (kostenlos) | Klartext-Passwörter, Hashes und Salts, Benutzernamen, IPs, Domain | :construction: |
| [Dehashed.com](https://dehashed.com/) - Dienst | Klartext-Passwörter, Hashes und Salts, Benutzernamen, IPs, Domain | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Dienst (kostenlose Testphase) | Klartext-Passwörter, Hashes und Salts, Benutzernamen, IPs, Domain, Bitcoin-Wallets, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Dienst (kostenlos) | Klartext-Passwörter, Hashes und Salts, Benutzernamen, Domain | :construction: :key: |

*:key: - API-Schlüssel erforderlich*  




-----

##  :tangerine: Verwendung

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

## :tangerine: Verwendungsbeispiele

###### Abfrage für ein einzelnes Ziel

```bash
$ h8mail -t target@example.com
```

###### Abfrage für eine Liste von Zielen, Konfigurationsdatei für API-Schlüssel angeben, Ausgabe in `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Abfrage einer Liste von Zielen gegen eine lokale Kopie der Breach Compilation, API-Schlüssel für [Snusbase](https://snusbase.com/) per Kommandozeile übergeben
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Abfrage ohne API-Aufrufe gegen eine lokale Kopie der Breach Compilation
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### Lokale Suche jeder .gz-Datei nach in targets.txt gefundenen Zielen, Standardprüfungen überspringen

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### Klartext-Dump nach Ziel durchsuchen. Die nächsten 10 verwandten E-Mails zu den zu prüfenden Zielen hinzufügen. Schlüssel aus der CLI einlesen

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### Benutzername abfragen. Schlüssel aus der CLI einlesen

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### IP abfragen. Allen verwandten Zielen nachjagen. Schlüssel aus der CLI einlesen


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### URL-Inhalt abrufen (CLI + Datei). Alle gefundenen E-Mails anvisieren


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: Danksagungen & Credits

* [Snusbase](https://snusbase.com/) für ihre Entwicklerfreundlichkeit
* [kodykinzie](https://twitter.com/kodykinzie) für einen schönen [Einführungs- und Walkthrough-Artikel](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) und ein [Video](https://www.youtube.com/watch?v=z8G_vBBHtfA) zur Installation und Nutzung von h8mail
* [Leak-Lookup](https://leak-lookup.com/) für ihre Entwicklerfreundlichkeit
* [Dehashed](https://dehashed.com/) für ihre Entwicklerfreundlichkeit  
* h8mails Pypi-Integration basiert stark auf der Arbeit von audreyr's [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage)
* Logo erstellt mit Hatchful von Shopify
* [Jake Creps](https://twitter.com/jakecreps) für seine [h8mail-v2-Einführung](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) dafür, scylla.so verfügbar zu machen. Unterstütze ihn bitte, wenn du kannst: [Support](https://www.buymeacoffee.com/Eiw47ImnT)
* [IntelX](https://intelx.io) für ihre Entwicklerfreundlichkeit
* [Breachdirectory.tk](https://breachdirectory.tk) für ihre Entwicklerfreundlichkeit

:purple_heart: **h8mail ist zu finden in:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: Verwandte Open-Source-Projekte
* [WhatBreach](https://github.com/Ekultek/WhatBreach) von Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster) von s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery) von g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker) von woj-ciech
* [buster](https://github.com/sham00n/buster) von sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger) von ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb) von davidtavarez


-----

## :tangerine: Hinweise

* Dienstanbieter, die integriert werden möchten, können mir eine E-Mail an `k at khast3x dot club` schicken (PGP-freundlich)
* h8mail wird in meiner Freizeit gepflegt. Feedback und Kriegsgeschichten sind willkommen.
* Lizenz ist BSD 3-Klausel
* Mein Code ist mit meinem [Keybase](https://keybase.io/ktx)-PGP-Schlüssel [signiert](https://help.github.com/en/articles/signing-commits). Du kannst ihn so abrufen:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*Wenn du über dieses Projekt auf dem Laufenden bleiben möchtest:*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
