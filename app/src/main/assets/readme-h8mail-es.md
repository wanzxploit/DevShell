<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** es una herramienta de OSINT de correos electrónicos y búsqueda de filtraciones que utiliza [diferentes servicios de filtraciones y reconocimiento](#apis), o filtraciones locales como la "Collection1" de Troy Hunt y el infame torrent "Breach Compilation".  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: Tabla de Contenido

- [Tabla de Contenido](#book-Tabla-de-Contenido)
- [Características](#tangerine-Características)
    - [APIs](#APIs)
- [Uso](#tangerine-Uso)
- [Ejemplos de uso](#tangerine-Ejemplos-de-uso)
- [Agradecimientos y Créditos](#tangerine-Agradecimientos-y-Créditos)
- [Proyectos de código abierto relacionados](#tangerine-Proyectos-de-código-abierto-relacionados)


----


##  :tangerine: Características

* :mag_right: Coincidencia de patrones de correo electrónico (exp. reg.), útil para leer salidas de otras herramientas
* :earth_africa: Pasa URLs para encontrar y apuntar directamente a correos electrónicos en páginas
* :dizzy: Patrones laxos para búsquedas locales ("john.smith", "evilcorp")
* :package: Instalación sin complicaciones. Disponible a través de `pip`, solo requiere `requests`
* :white_check_mark: Lectura masiva de archivos para selección de objetivos
* :memo: Salida a archivo CSV o JSON
* :muscle: Compatible con los scripts del torrent "Breach Compilation"
* :house: Búsqueda local de archivos en texto claro y comprimidos .gz usando multiprocesamiento
  * :cyclone: Compatible con "Collection#1"
* :fire: Obtención de correos electrónicos relacionados
* :dragon_face: Persecución de correos electrónicos relacionados añadiéndolos a la búsqueda en curso
* :crown: Admite servicios de búsqueda premium para usuarios avanzados
* :factory: APIs premium de consultas personalizadas. Admite usuario, hash, ip, dominio, contraseña y más
* :books: Agrupa los resultados de filtraciones para todos los objetivos y métodos
* :eyes: Incluye opción para ocultar contraseñas en demostraciones
* :rainbow: Colores deliciosos

---

### :package: `pip3 install h8mail`

-----


####  APIs
| Servicio | Funciones | Estado |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | Número de filtraciones del correo electrónico | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | URLs de archivos de texto que mencionan a los objetivos | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Público | Número de correos electrónicos relacionados | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Servicio (nivel gratuito) | Correos electrónicos relacionados en texto claro, Persecución | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Servicio | Contraseñas en texto claro, hashes y salts, nombres de usuario, IPs - Rápido :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Público | Número de resultados de filtraciones que se pueden buscar | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Servicio | Contraseñas en texto claro, hashes y salts, nombres de usuario, IPs, dominio | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Servicio (gratuito) | Última vez visto en filtraciones, perfiles de redes sociales | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Servicio (gratuito) | Contraseñas en texto claro, hashes y salts, nombres de usuario, IPs, dominio | :construction: |
| [Dehashed.com](https://dehashed.com/) - Servicio | Contraseñas en texto claro, hashes y salts, nombres de usuario, IPs, dominio | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Servicio (prueba gratuita) | Contraseñas en texto claro, hashes y salts, nombres de usuario, IPs, dominio, Monederos Bitcoin, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Servicio (gratuito) | Contraseñas en texto claro, hashes y salts, nombres de usuario, dominio | :construction: :key: |

*:key: - Se requiere clave de API*  




-----

##  :tangerine: Uso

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

## :tangerine: Ejemplos de uso

###### Consulta para un único objetivo

```bash
$ h8mail -t target@example.com
```

###### Consulta para una lista de objetivos, indicar archivo de configuración para las claves de API, salida a `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Consultar una lista de objetivos contra una copia local de la Breach Compilation, pasar la clave de API de [Snusbase](https://snusbase.com/) desde la línea de comandos
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Consulta sin realizar llamadas de API contra una copia local de la Breach Compilation
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### Buscar en cada archivo .gz los objetivos encontrados en targets.txt localmente, omitir las comprobaciones predeterminadas

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### Comprobar un volcado en texto claro en busca de un objetivo. Añadir los siguientes 10 correos electrónicos relacionados a los objetivos a comprobar. Leer las claves desde la CLI

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### Consulta por nombre de usuario. Leer las claves desde la CLI

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### Consulta por IP. Perseguir todos los objetivos relacionados. Leer las claves desde la CLI


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### Obtener el contenido de URLs (CLI + archivo). Apuntar a todos los correos electrónicos encontrados


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: Agradecimientos y Créditos

* [Snusbase](https://snusbase.com/) por ser amigable con los desarrolladores
* [kodykinzie](https://twitter.com/kodykinzie) por hacer un bonito [artículo de introducción y guía paso a paso](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) y un [video](https://www.youtube.com/watch?v=z8G_vBBHtfA) sobre la instalación y el uso de h8mail
* [Leak-Lookup](https://leak-lookup.com/) por ser amigable con los desarrolladores
* [Dehashed](https://dehashed.com/) por ser amigable con los desarrolladores  
* La integración de h8mail en Pypi se basa fuertemente en el trabajo de [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage) de audreyr
* Logo generado usando Hatchful de Shopify
* [Jake Creps](https://twitter.com/jakecreps) por su [introducción a h8mail v2](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) por hacer disponible scylla.so. Asegúrate de [apoyarlo](https://www.buymeacoffee.com/Eiw47ImnT) si puedes
* [IntelX](https://intelx.io) por ser amigable con los desarrolladores
* [Breachdirectory.tk](https://breachdirectory.tk) por ser amigable con los desarrolladores

:purple_heart: **h8mail se puede encontrar en:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: Proyectos de código abierto relacionados
* [WhatBreach](https://github.com/Ekultek/WhatBreach) por Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster) por s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery) por g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker) por woj-ciech
* [buster](https://github.com/sham00n/buster) por sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger) por ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb) por davidtavarez


-----

## :tangerine: Notas

* Los proveedores de servicios que deseen ser integrados pueden enviarme un correo electrónico a `k at khast3x dot club` (PGP friendly)
* h8mail se mantiene en mi tiempo libre. Los comentarios y las historias de guerra son bienvenidos.
* La licencia es BSD de 3 cláusulas
* Mi código está [firmado](https://help.github.com/en/articles/signing-commits) con mi clave PGP de [Keybase](https://keybase.io/ktx). Puedes obtenerla usando:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*Si deseas mantenerte al día sobre este proyecto:*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
