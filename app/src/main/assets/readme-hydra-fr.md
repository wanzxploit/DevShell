
				  H Y D R A

                      (c) 2001-2023 par van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       De nombreux modules ont été écrits par David (dot) Maciejak @ gmail (dot) com
                 Code BFG par Jan Dlabal <dlabaljan@gmail.com>

  		    Sous licence AGPLv3 (voir le fichier LICENSE)

           Merci de ne pas utiliser cet outil dans des organisations militaires
                ou des services secrets, ni à des fins illégales.
      (C'est le souhait de l'auteur et il n'a rien de contraignant. Bien des
       personnes travaillant dans ces organisations se moquent de toute façon
       des lois et de l'éthique.
             Vous n'êtes pas un des « bons » si vous l'ignorez.)

           NOTE : Non, ce n'est pas censé être un document markdown ! Old school !


Hydra, dans son état GitHub le plus récent, peut être directement téléchargé via Docker :
```
docker pull vanhauser/hydra
```


INTRODUCTION
------------
Le numéro un des plus grandes failles de sécurité, ce sont les mots de passe,
comme le montre chaque étude sur la sécurité des mots de passe.
Cet outil est un code de preuve de concept destiné à donner aux chercheurs et
consultants en sécurité la possibilité de montrer à quel point il serait facile
d'obtenir un accès non autorisé à un système à distance.

CET OUTIL EST DESTINÉ UNIQUEMENT À DES FINS LÉGALES !

Il existe déjà plusieurs outils de piratage de connexions ; toutefois, aucun
d'entre eux ne prend en charge plus d'un protocole pour l'attaque ou des
connexions parallélisées.

Il a été testé et compile proprement sur Linux, Windows/Cygwin, Solaris,
FreeBSD/OpenBSD, QNX (Blackberry 10) et MacOS.

Actuellement, cet outil prend en charge les protocoles suivants :
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 et v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC et XMPP.

Cependant, le moteur de modules pour de nouveaux services est très simple, donc
il ne faudra pas longtemps avant que davantage de services soient pris en charge.
Votre aide pour écrire, améliorer ou corriger des modules est grandement
appréciée !! :-)



OÙ SE LE PROCURER
-----------------
Vous pouvez toujours trouver la version de production la plus récente de Hydra
sur sa page de projet à https://github.com/vanhauser-thc/thc-hydra/releases
Si vous vous intéressez à l'état actuel du développement, le dépôt public de
développement se trouve sur GitHub :
  svn co https://github.com/vanhauser-thc/thc-hydra
 ou
  git clone https://github.com/vanhauser-thc/thc-hydra
Utilisez la version de développement à vos risques et périls. Elle contient de
nouvelles fonctionnalités et de nouveaux bogues. Des choses peuvent ne pas
fonctionner !

Alternativement (et plus simplement), vous pouvez le récupérer en tant que
conteneur Docker :
```
docker pull vanhauser/hydra
```


COMMENT COMPILER
----------------
Pour configurer, compiler et installer Hydra, tapez simplement :

```
./configure
make
make install
```

Si vous voulez le module SSH, vous devez installer libssh (pas libssh2 !) sur
votre système ; récupérez-le sur https://www.libssh.org ; pour la prise en charge
de ssh v1, vous devez également ajouter l'option "-DWITH_SSH1=On" à la ligne de
commande cmake.
IMPORTANT : si vous compilez sur macOS, vous devez procéder ainsi - n'installez
pas libssh via Homebrew.

Si vous utilisez Ubuntu/Debian, ceci installera les bibliothèques
complémentaires nécessaires à quelques modules optionnels (notez que certaines
pourraient ne pas être disponibles sur votre distribution) :

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

Cela active tous les modules et fonctionnalités optionnels à l'exception
d'Oracle, SAP R/3, NCP et du protocole de fichiers Apple - que vous devrez
télécharger et installer depuis les sites Web des éditeurs.

Pour toutes les autres distributions dérivées de Linux et les systèmes basés
sur BSD, utilisez le gestionnaire de logiciels du système et cherchez des
bibliothèques aux noms similaires, comme dans la commande ci-dessus. Dans tous
les autres cas, vous devez télécharger toutes les bibliothèques sources et les
compiler manuellement.



PLATEFORMES PRISES EN CHARGE
----------------------------
- Toutes les plateformes UNIX (Linux, *BSD, Solaris, etc.)
- MacOS (pour l'essentiel un clone de BSD)
- Windows avec Cygwin (IPv4 et IPv6)
- Systèmes mobiles basés sur Linux, MacOS ou QNX (ex. Android, iPhone, Blackberry 10, Zaurus, iPaq)



COMMENT UTILISER
----------------
Si vous entrez simplement `hydra`, vous verrez un bref résumé des options
importantes disponibles.
Tapez `./hydra -h` pour voir toutes les options de ligne de commande disponibles.

Notez qu'aucun fichier de logins/mots de passe n'est inclus. Générez-les
vous-mêmes. Une liste de mots de passe par défaut est toutefois présente ;
utilisez "dpl4hydra.sh" pour générer une liste.

Pour les utilisateurs de Linux, une interface graphique GTK est disponible ;
essayez `./xhydra`

Pour l'utilisation en ligne de commande, la syntaxe est la suivante :
 Pour attaquer une cible ou un réseau, vous pouvez utiliser le nouveau style "://" :
  hydra [quelques options de ligne de commande] PROTOCOLE://CIBLE:PORT/OPTIONS-DE-MODULE
 L'ancien mode peut également être utilisé pour cela, et de plus, si vous
 voulez spécifier vos cibles depuis un fichier texte, vous *devez* utiliser
 celui-ci :

```
hydra [quelques options de ligne de commande] [-s PORT] CIBLE PROTOCOLE [OPTIONS-DE-MODULE]
```

Via les options de ligne de commande, vous spécifiez quels logins essayer,
quels mots de passe, si SSL doit être utilisé, combien de tâches parallèles
doivent être utilisées pour l'attaque, etc.

PROTOCOLE est le protocole que vous voulez utiliser pour l'attaque, par
exemple ftp, SMTP, http-get ou bien d'autres sont disponibles
CIBLE est la cible que vous voulez attaquer
OPTIONS-DE-MODULE sont des valeurs optionnelles propres à chaque module de
PROTOCOLE

PREMIER - sélectionnez votre cible
 Vous avez trois options pour spécifier la cible que vous voulez attaquer :
  1. Une cible unique sur la ligne de commande : indiquez simplement l'adresse IP ou DNS
  2. Une plage réseau sur la ligne de commande : spécification CIDR comme "192.168.0.0/24"
  3. Une liste d'hôtes dans un fichier texte : une ligne par entrée (voir ci-dessous)

DEUXIÈME - sélectionnez votre protocole
 Essayez d'éviter telnet, car il n'est pas fiable pour détecter une tentative
 de login correcte ou erronée.
 Utilisez un scanner de ports pour voir quels protocoles sont activés sur la cible.

TROISIÈME - vérifiez si le module a des paramètres optionnels
  hydra -U PROTOCOLE
  ex. hydra -U smtp

QUATRIÈME - le port de destination
  C'est optionnel ; si aucun port n'est fourni, le port commun par défaut du
  PROTOCOLE est utilisé.
  Si vous spécifiez l'utilisation de SSL (option "-S"), le port commun SSL est
  utilisé par défaut.


Si vous utilisez la notation "://", vous devez utiliser les crochets "[" "]"
si vous voulez fournir des adresses IPv6 ou des notations CIDR
("192.168.0.0/24") à attaquer :
  hydra [quelques options de ligne de commande] ftp://[192.168.0.0/24]/
  hydra [quelques options de ligne de commande] -6 smtps://[2001:db8::1]/NTLM

Notez que tout ce que fait Hydra est en IPv4 uniquement !
Si vous voulez attaquer des adresses IPv6, vous devez ajouter l'option de
ligne de commande "-6". Toutes les attaques seront alors en IPv6 uniquement !

Si vous voulez fournir vos cibles via un fichier texte, vous ne pouvez pas
utiliser la notation ://, mais utilisez l'ancien style en fournissant
simplement le protocole (et les options de module) :
  hydra [quelques options de ligne de commande] -M targets.txt ftp
Vous pouvez également fournir le port pour chaque entrée de cible en ajoutant
":<port>" après une entrée de cible dans le fichier, par exemple :

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

Notez que si vous voulez attaquer des cibles IPv6, vous devez fournir l'option
-6 et *devez* mettre les adresses IPv6 entre crochets dans le fichier (!)
comme ceci :

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

LOGINS ET MOTS DE PASSE
-----------------------
Vous avez de nombreuses options pour attaquer avec des logins et des mots de
passe.
Avec -l pour le login et -p pour le mot de passe, vous indiquez à Hydra qu'il
s'agit du seul login et/ou mot de passe à essayer.
Avec -L pour les logins et -P pour les mots de passe, vous fournissez des
fichiers texte avec des entrées.
par exemple :

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

De plus, vous pouvez essayer des mots de passe en fonction du login via
l'option "-e".
L'option "-e" a trois paramètres :

```
s - essayer le login comme mot de passe
n - essayer un mot de passe vide
r - inverser le login et l'essayer comme mot de passe
```

Si vous voulez, par exemple, essayer « le login comme mot de passe » et
« mot de passe vide », vous spécifiez "-e sn" sur la ligne de commande.

Mais il existe deux autres modes pour essayer des mots de passe que -p/-P :
Vous pouvez utiliser un fichier texte où une paire login/mot de passe est
séparée par deux-points, par exemple :

```
admin:password
test:test
foo:bar
```

Il s'agit d'un style courant de liste de comptes par défaut, qui est également
généré par le générateur de fichiers de comptes par défaut dpl4hydra.sh fourni
avec Hydra.
Vous utilisez un tel fichier texte avec l'option -C - notez que dans ce mode
vous ne pouvez pas utiliser les options -l/-L/-p/-P (-e nsr cependant vous
le pouvez).
Exemple :

```
hydra -C default_accounts.txt ftp://localhost/
```

Et enfin, il existe un mode brute-force avec l'option -x (que vous ne pouvez
pas utiliser avec -p/-P/-C) :

```
-x longueur_minimum:longueur_maximum:jeu_de_caractères
```

La définition du jeu de caractères est `a` pour les lettres minuscules, `A`
pour les lettres majuscules, `1` pour les chiffres et, pour tout autre chose,
ce que vous fournissez est leur représentation réelle.
Exemples :

```
-x 1:3:a génère des mots de passe de longueur 1 à 3 avec toutes les lettres minuscules
-x 2:5:/ génère des mots de passe de longueur 2 à 5 contenant uniquement des barres obliques
-x 5:8:A1 génère des mots de passe de longueur 5 à 8 avec majuscules et chiffres
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v génère des mots de passe de longueur 3 avec les 95 caractères, en mode verbeux
```

Exemple :

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

OPTIONS SPÉCIALES POUR LES MODULES
----------------------------------
Via le troisième paramètre de ligne de commande (CIBLE SERVICE OPTIONNEL) ou
l'option de ligne de commande -m, vous pouvez passer une option à un module.
De nombreux modules l'utilisent ; quelques-uns l'exigent !

Pour voir l'option spéciale d'un module, tapez :

  hydra -U <module>

par exemple

  ./hydra -U http-post-form

Les options spéciales peuvent être passées via le paramètre -m, en 3e option
de ligne de commande ou dans le format service://cible/option.

Exemples (ils sont tous équivalents) :

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

RESTAURER UNE SESSION INTERROMPUE/AYANT PLANTÉ
----------------------------------------------
Quand Hydra est interrompu avec Control-C, tué ou plante, il laisse derrière
lui un fichier "hydra.restore", qui contient toutes les informations
nécessaires pour restaurer la session. Ce fichier de session est écrit toutes
les 5 minutes.
NOTE : le fichier hydra.restore ne peut PAS être copié vers une plateforme
différente (par exemple de little endian vers big endian, ou de Solaris vers
AIX)

COMMENT SCANNER/CRAQUER VIA UN PROXY
------------------------------------
La variable d'environnement HYDRA_PROXY_HTTP définit le proxy web (cela ne
fonctionne que pour les services HTTP !).
La syntaxe suivante est valide :

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

Le dernier exemple est un fichier texte contenant jusqu'à 64 proxys (dans le
même format de définition que les autres exemples).

Pour tous les autres services, utilisez la variable HYDRA_PROXY pour
scanner/craquer.
Elle utilise la même syntaxe. ex :

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]adresse_proxy:port_proxy
```

par exemple :

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

CONSEILS SUPPLÉMENTAIRES
------------------------
* Triez vos fichiers de mots de passe par probabilité et utilisez l'option -u
  pour trouver les mots de passe beaucoup plus vite !
* Rendez uniques vos fichiers de dictionnaires ! Cela peut vous faire gagner
  beaucoup de temps :-)
    cat words.txt | sort | uniq > dictionary.txt
* Si vous savez que la cible applique une politique de mots de passe
  (n'autorisant les utilisateurs à choisir qu'un mot de passe d'une longueur
  minimale de 6, contenant au moins une lettre et un chiffre, etc.), utilisez
  l'outil pw-inspector, fourni avec le paquet hydra, pour réduire la liste de
  mots de passe :
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


SORTIE DES RÉSULTATS
--------------------

Les résultats sont affichés sur la sortie standard (stdio) avec les autres
informations. Via l'option de ligne de commande -o, les résultats peuvent
également être écrits dans un fichier. Avec -b, le format de la sortie peut
être spécifié. Actuellement, ceux-ci sont pris en charge :

* `text`   - format texte brut
* `jsonv1` - données JSON utilisant la version 1.x du schéma (défini
             ci-dessous).
* `json`   - données JSON utilisant la dernière version du schéma ;
             actuellement, il n'y a que la version 1.

Si vous utilisez la sortie JSON, le fichier de résultats peut ne pas être un
JSON valide s'il y a de graves erreurs au démarrage de Hydra.


Schéma JSON
-----------
Voici un exemple de sortie JSON. Remarques sur certains champs :

* `errormessages` - un tableau de zéro ou plusieurs chaînes normalement
   affichées sur stderr à la fin de l'exécution de Hydra. Le texte est très
   libre.
* `success` - indique si Hydra s'est exécuté correctement sans erreur
   (**PAS** si des mots de passe ont été détectés). Ce paramètre vaut soit la
   valeur JSON `true`, soit `false` selon l'achèvement.
* `quantityfound` - Combien de combinaisons utilisateur+mot de passe ont été
   découvertes.
* `jsonoutputversion` - Version du schéma : 1.00, 1.01, 1.11, 2.00,
   2.03, etc. Hydra rendra le second tuple de la version toujours à deux
   chiffres pour faciliter le travail des processeurs en aval (par opposition
   à v1.1 vs v1.10). Les versions de niveau mineur sont additives, donc 1.02
   contiendra plus de champs que la version 1.00 et sera rétrocompatible. La
   version 2.x cassera quelque chose de la sortie de la version 1.x.

Exemple de la version 1.00 :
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


VITESSE
-------
Grâce à la fonctionnalité de parallélisation, cet outil de craquage de mots de
passe peut être très rapide ; toutefois, cela dépend du protocole. Les plus
rapides sont généralement POP3 et FTP.
Expérimentez avec l'option de tâches (-t) pour accélérer les choses ! Plus
c'est élevé - plus c'est rapide ;-) (mais trop élevé - et cela désactive le
service)



STATISTIQUES
------------
Exécuté contre un SuSE Linux 7.2 sur localhost avec un "-C FILE" contenant
295 entrées (294 essais de logins invalides, 1 valide). Chaque test a été
exécuté trois fois (seulement une fois pour "1 tâche") et la moyenne a été
notée.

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
Note : les temps du telnet peuvent être TRÈS différents pour 64 à 128 tâches !
Par exemple avec 128 tâches, exécuté quatre fois, les temps ont varié entre 28
et 97 secondes !
La raison en est inconnue...

essais par tâche (arrondis au supérieur) :

  295	74	38	19	10	6	5	3	3

essais possibles par connexion (dépend du logiciel et de la configuration du
serveur) :

  telnet	4
	ftp	6
	pop3	1
	imap	3



BOGUES & FONCTIONNALITÉS
------------------------
Hydra :
Écrivez-moi ou à David si vous trouvez des bogues ou si vous avez écrit un
nouveau module.
vh@thc.org (et mettez "antispam" dans l'objet)


Vous devriez utiliser PGP pour chiffrer les e-mails envoyés à vh@thc.org :

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
