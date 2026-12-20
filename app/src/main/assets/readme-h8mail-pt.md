<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
O **h8mail** é uma ferramenta de OSINT de e-mails e caça a vazamentos que usa [diferentes serviços de vazamentos e reconhecimento](#apis), ou vazamentos locais, como o "Collection1" de Troy Hunt e o infame torrent "Breach Compilation".  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: Sumário

- [Sumário](#book-Table-of-Content)
- [Funcionalidades](#tangerine-Features)
    - [APIs](#APIs)
- [Uso](#tangerine-Usage)
- [Exemplos de uso](#tangerine-Usage-examples)
- [Agradecimentos e créditos](#tangerine-Thanks--Credits)
- [Projetos open source relacionados](#tangerine-Related-open-source-projects)


----


##  :tangerine: Funcionalidades

* :mag_right: Correspondência de padrões de e-mail (expressões regulares), útil para ler saídas de outras ferramentas
* :earth_africa: Passe URLs para encontrar e visar e-mails diretamente em páginas
* :dizzy: Padrões flexíveis para buscas locais ("john.smith", "evilcorp")
* :package: Instalação sem complicações. Disponível via `pip`, requer apenas `requests`
* :white_check_mark: Leitura de arquivos em massa para seleção de alvos
* :memo: Saída para arquivo CSV ou JSON
* :muscle: Compatível com os scripts do torrent "Breach Compilation"
* :house: Busca em arquivos de texto puro e comprimidos .gz localmente usando multiprocessamento
  * :cyclone: Compatível com "Collection#1"
* :fire: Obtenção de e-mails relacionados
* :dragon_face: Perseguição de e-mails relacionados, adicionando-os à busca em andamento
* :crown: Suporte a serviços de consulta premium para usuários avançados
* :factory: APIs premium de consultas personalizadas. Suporta username, hash, ip, domínio, senha e muito mais
* :books: Agrupamento dos resultados de vazamentos para todos os alvos e métodos
* :eyes: Inclui opção de ocultar senhas para demonstrações
* :rainbow: Cores deliciosas

---

### :package: `pip3 install h8mail`

-----


####  APIs
| Serviço | Funções | Status |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | Número de vazamentos de e-mail | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | URLs de arquivos de texto que mencionam os alvos | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Público | Número de e-mails relacionados | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Serviço (camada gratuita) | E-mails relacionados em texto puro, Perseguição (Chasing) | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Serviço | Senhas em texto puro, hashes e salts, nomes de usuário, IPs - Rápido :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Público | Número de resultados de vazamentos pesquisáveis | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Serviço | Senhas em texto puro, hashes e salts, nomes de usuário, IPs, domínio | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Serviço (gratuito) | Última vez visto em vazamentos, perfis em redes sociais | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Serviço (gratuito) | Senhas em texto puro, hashes e salts, nomes de usuário, IPs, domínio | :construction: |
| [Dehashed.com](https://dehashed.com/) - Serviço | Senhas em texto puro, hashes e salts, nomes de usuário, IPs, domínio | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Serviço (teste gratuito) | Senhas em texto puro, hashes e salts, nomes de usuário, IPs, domínio, Carteiras Bitcoin, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Serviço (gratuito) | Senhas em texto puro, hashes e salts, nomes de usuário, domínio | :construction: :key: |

*:key: - Requer chave de API*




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

## :tangerine: Exemplos de uso

###### Consulta para um único alvo

```bash
$ h8mail -t target@example.com
```

###### Consulta para uma lista de alvos, indicando o arquivo de configuração para as chaves de API, com saída para `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Consulta de uma lista de alvos contra uma cópia local do Breach Compilation, passando a chave de API para o [Snusbase](https://snusbase.com/) pela linha de comando
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Consulta sem fazer chamadas de API contra uma cópia local do Breach Compilation
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### Busca em todos os arquivos .gz pelos alvos encontrados em targets.txt, localmente, pulando as verificações padrão

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### Verifica um dump em texto puro em busca do alvo. Adiciona os próximos 10 e-mails relacionados à lista de alvos a verificar. Lê as chaves da linha de comando

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### Consulta por username. Lê as chaves da linha de comando

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### Consulta por IP. Persegue todos os alvos relacionados. Lê as chaves da linha de comando


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### Busca o conteúdo de URLs (CLI + arquivo). Visa todos os e-mails encontrados


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: Agradecimentos e créditos

* [Snusbase](https://snusbase.com/) por ser amigável com desenvolvedores
* [kodykinzie](https://twitter.com/kodykinzie) por escrever um ótimo [artigo de introdução e passo a passo](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) e um [vídeo](https://www.youtube.com/watch?v=z8G_vBBHtfA) sobre como instalar e usar o h8mail
* [Leak-Lookup](https://leak-lookup.com/) por ser amigável com desenvolvedores
* [Dehashed](https://dehashed.com/) por ser amigável com desenvolvedores  
* A integração do h8mail com o Pypi é fortemente baseada no trabalho do [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage) da audreyr
* Logo gerado usando o Hatchful, da Shopify
* [Jake Creps](https://twitter.com/jakecreps) por sua [introdução ao h8mail v2](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) por disponibilizar o scylla.so. Lembre-se de [apoiá-lo](https://www.buymeacoffee.com/Eiw47ImnT) se puder
* [IntelX](https://intelx.io) por ser amigável com desenvolvedores
* [Breachdirectory.tk](https://breachdirectory.tk) por ser amigável com desenvolvedores

:purple_heart: **O h8mail pode ser encontrado em:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: Projetos open source relacionados
* [WhatBreach](https://github.com/Ekultek/WhatBreach), por Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster), por s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery), por g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker), por woj-ciech
* [buster](https://github.com/sham00n/buster), por sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger), por ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb), por davidtavarez


-----

## :tangerine: Notas

* Provedores de serviço que desejam ser integrados podem me enviar um e-mail em `k at khast3x dot club` (PGP friendly)
* O h8mail é mantido no meu tempo livre. Feedback e histórias de guerra são bem-vindos.
* A licença é BSD de 3 cláusulas
* Meu código é [assinado](https://help.github.com/en/articles/signing-commits) com a minha chave PGP do [Keybase](https://keybase.io/ktx). Você pode obtê-la usando:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*Se você quiser ficar por dentro das novidades deste projeto:*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
