<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** est un outil d'OSINT sur les e-mails et de recherche de fuites de données utilisant [différents services de fuites et de reconnaissance](#apis), ou des fuites locales telles que la « Collection1 » de Troy Hunt et le tristement célèbre torrent « Breach Compilation ».  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: Sommaire

- [Sommaire](#book-Table-of-Content)
- [Fonctionnalités](#tangerine-Features)
    - [APIs](#APIs)
- [Utilisation](#tangerine-Usage)
- [Exemples d'utilisation](#tangerine-Usage-examples)
- [Remerciements & Crédits](#tangerine-Thanks--Credits)
- [Projets open source connexes](#tangerine-Related-open-source-projects)


----


##  :tangerine: Fonctionnalités

* :mag_right: Correspondance de motifs d'e-mails (expressions régulières), utile pour lire les sorties d'autres outils
* :earth_africa: Passer des URL pour trouver et cibler directement les e-mails présents dans les pages
* :dizzy: Motifs souples pour les recherches locales (« john.smith », « evilcorp »)
* :package: Installation sans effort. Disponible via `pip`, ne nécessite que `requests`
* :white_check_mark: Lecture en masse de fichiers pour le ciblage
* :memo: Export vers un fichier CSV ou JSON
* :muscle: Compatible avec les scripts du torrent « Breach Compilation »
* :house: Recherche locale dans les fichiers en clair et compressés .gz grâce au multiprocessing
  * :cyclone: Compatible avec « Collection#1 »
* :fire: Obtention des e-mails associés
* :dragon_face: Poursuite des e-mails associés en les ajoutant à la recherche en cours
* :crown: Prise en charge de services de recherche premium pour les utilisateurs avancés
* :factory: APIs premium avec requêtes personnalisées. Prend en charge nom d'utilisateur, hash, IP, domaine et mot de passe, entre autres
* :books: Regroupement des résultats de fuites pour toutes les cibles et toutes les méthodes
* :eyes: Inclut une option pour masquer les mots de passe lors de démonstrations
* :rainbow: De délicieuses couleurs

---

### :package: `pip3 install h8mail`

-----


####  APIs
| Service | Fonctions | Statut |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | Nombre de fuites concernant l'e-mail | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | URL des fichiers texte mentionnant les cibles | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Public | Nombre d'e-mails associés | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Service (offre gratuite) | E-mails associés en clair, Poursuite | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Service | Mots de passe, hashs et sels en clair, noms d'utilisateur, IP - Rapide :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Public | Nombre de résultats de fuites consultables | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Service | Mots de passe, hashs et sels en clair, noms d'utilisateur, IP, domaine | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Service (gratuit) | Dernière apparition dans des fuites, profils sur les réseaux sociaux | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Service (gratuit) | Mots de passe, hashs et sels en clair, noms d'utilisateur, IP, domaine | :construction: |
| [Dehashed.com](https://dehashed.com/) - Service | Mots de passe, hashs et sels en clair, noms d'utilisateur, IP, domaine | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Service (essai gratuit) | Mots de passe, hashs et sels en clair, noms d'utilisateur, IP, domaine, portefeuilles Bitcoin, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Service (gratuit) | Mots de passe, hashs et sels en clair, noms d'utilisateur, domaine | :construction: :key: |

*:key: - Clé API requise*  




-----

##  :tangerine: Utilisation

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

## :tangerine: Exemples d'utilisation

###### Requête pour une cible unique

```bash
$ h8mail -t target@example.com
```

###### Requête pour une liste de cibles, indiquer le fichier de configuration pour les clés API, export vers `pwned_targets.csv`
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Requête sur une liste de cibles contre une copie locale de la Breach Compilation, passer la clé API pour [Snusbase](https://snusbase.com/) depuis la ligne de commande
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Requête sans appels API contre une copie locale de la Breach Compilation
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### Rechercher chaque fichier .gz localement pour les cibles présentes dans targets.txt, ignorer les vérifications par défaut

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### Vérifier un dump en clair pour une cible. Ajouter les 10 prochains e-mails associés aux cibles à vérifier. Lire les clés depuis la ligne de commande

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### Requête sur un nom d'utilisateur. Lire les clés depuis la ligne de commande

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### Requête sur une IP. Poursuivre toutes les cibles associées. Lire les clés depuis la ligne de commande


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### Récupérer le contenu d'une URL (ligne de commande + fichier). Cibler tous les e-mails trouvés


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: Remerciements & Crédits

* [Snusbase](https://snusbase.com/) pour son accueil bienveillant envers les développeurs
* [kodykinzie](https://twitter.com/kodykinzie) pour son [article d'introduction et de présentation](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) et sa [vidéo](https://www.youtube.com/watch?v=z8G_vBBHtfA) sur l'installation et l'utilisation de h8mail
* [Leak-Lookup](https://leak-lookup.com/) pour son accueil bienveillant envers les développeurs
* [Dehashed](https://dehashed.com/) pour son accueil bienveillant envers les développeurs  
* L'intégration PyPI de h8mail s'appuie fortement sur le travail d'audreyr avec [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage)
* Logo généré à l'aide de Hatchful par Shopify
* [Jake Creps](https://twitter.com/jakecreps) pour son [introduction à h8mail v2](https://jakecreps.com/2019/06/21/h8mail/)  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) pour avoir rendu scylla.so disponible. Pensez à le [soutenir](https://www.buymeacoffee.com/Eiw47ImnT) si vous le pouvez
* [IntelX](https://intelx.io) pour son accueil bienveillant envers les développeurs
* [Breachdirectory.tk](https://breachdirectory.tk) pour son accueil bienveillant envers les développeurs

:purple_heart: **h8mail est présent dans :**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: Projets open source connexes
* [WhatBreach](https://github.com/Ekultek/WhatBreach) par Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster) par s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery) par g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker) par woj-ciech
* [buster](https://github.com/sham00n/buster) par sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger) par ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb) par davidtavarez


-----

## :tangerine: Notes

* Les fournisseurs de services souhaitant être intégrés peuvent m'envoyer un e-mail à `k at khast3x dot club` (PGP bienvenu)
* h8mail est maintenu sur mon temps libre. Les retours et récits d'aventures sont les bienvenus.
* La licence est BSD 3 clauses
* Mon code est [signé](https://help.github.com/en/articles/signing-commits) avec ma clé PGP [Keybase](https://keybase.io/ktx). Vous pouvez l'obtenir via :  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*Si vous souhaitez rester informé de ce projet :*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
