[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

Ceci est la version communautaire enrichie, dite « jumbo », de John the Ripper.
Elle contient beaucoup de code, de documentation et de données contribué par les
développeurs jumbo et la communauté d'utilisateurs.  Il est facile d'ajouter du
nouveau code à jumbo, et les exigences de qualité sont faibles, bien que récemment
nous ayons commencé à soumettre toutes les contributions à une certaine quantité de
tests automatisés.
Cela signifie que vous obtenez de nombreuses fonctionnalités qui ne sont pas
nécessairement « matures », ce qui implique à son tour que des bogues dans ce code
sont à prévoir.

La page d'accueil de John the Ripper est :

https://www.openwall.com/john/

Si vous avez des commentaires sur cette version ou sur JtR en général, veuillez
rejoindre la liste de diffusion john-users et y publier vos messages :

https://www.openwall.com/lists/john-users/

Pour contribuer à John the Ripper jumbo, veuillez utiliser les pull requests sur
GitHub :

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

Vous trouverez ci-dessous la documentation de base de John the Ripper.

---

##	John the Ripper, cracker de mots de passe.

John the Ripper est un cracker de mots de passe rapide, actuellement disponible
pour de nombreuses variantes d'Unix, macOS, Windows, DOS, BeOS et OpenVMS (cette
dernière nécessite un patch contribué).  Son objectif principal est de détecter les
mots de passe Unix faibles.  Outre plusieurs types de hachages de mots de passe
crypt(3) les plus couramment rencontrés sur les diverses variantes d'Unix, sont
pris en charge nativement les hachages Kerberos/AFS et LM de Windows, ainsi que
les tripcodes basés sur DES, plus des centaines de hachages et de chiffrements
supplémentaires dans les versions « -jumbo ».


##	Comment installer.

Consultez [INSTALL](doc/INSTALL) pour les informations sur l'installation de John
sur votre système.


##	Comment utiliser.

Pour exécuter John, vous devez lui fournir des fichiers de mots de passe et
éventuellement spécifier un mode de cassage, comme ceci, en utilisant l'ordre
par défaut des modes et en supposant que « passwd » est une copie de votre fichier
de mots de passe :

	john passwd

ou, pour le restreindre au seul mode liste de mots, tout en permettant l'utilisation
de règles de modification des mots :

	john --wordlist=password.lst --rules passwd

Les mots de passe craqués seront affichés dans le terminal et sauvegardés dans le
fichier nommé $JOHN/john.pot (dans la documentation et dans le
fichier de configuration de John, « $JOHN » désigne le « répertoire
personnel » de John ; le répertoire dont il s'agit réellement dépend de la manière
dont vous avez installé John).  Le fichier $JOHN/john.pot sert également à ne pas
charger les hachages de mots de passe que vous avez déjà craqués lors de la prochaine
exécution de John.

Pour récupérer les mots de passe craqués, exécutez :

	john --show passwd

Pendant le cassage, vous pouvez appuyer sur n'importe quelle touche pour afficher
l'état, ou sur 'q' ou Ctrl-C pour interrompre la session en sauvegardant son état
dans un fichier ($JOHN/john.rec par défaut).  Si vous appuyez une deuxième fois sur
Ctrl-C avant que John n'ait eu le temps de finir de traiter votre premier Ctrl-C,
John s'interrompra immédiatement sans sauvegarder.  Par défaut, l'état est
également sauvegardé toutes les 10 minutes pour permettre une reprise en cas de
plantage.

Pour reprendre une session interrompue, exécutez :

	john --restore

Ce ne sont là que les choses les plus essentielles que vous pouvez faire avec
John.  Pour une liste complète des options de ligne de commande et pour des
exemples d'utilisation plus complexes, vous devriez vous référer respectivement à
OPTIONS et EXAMPLES.

Veuillez noter que les distributions « binaires » (précompilées) de John peuvent
inclure des exécutables alternatifs au lieu du simple « john ».  Vous devrez peut-être
choisir l'exécutable qui convient le mieux à votre système, p. ex. « john-omp » pour
tir parti de plusieurs CPU et/ou de plusieurs cœurs de CPU.


##	Fonctionnalités.

John the Ripper est conçu pour être à la fois riche en fonctionnalités et rapide.  Il
combine plusieurs modes de cassage dans un seul programme et est entièrement
configurable selon vos besoins particuliers (vous pouvez même définir un mode de
cassage personnalisé à l'aide du compilateur intégré prenant en charge un sous-ensemble
du C).  En outre, John est disponible pour plusieurs plateformes différentes, ce qui
vous permet d'utiliser le même cracker partout (vous pouvez même poursuivre une
session de cassage commencée sur une autre plateforme).

Nativement, John prend en charge (et détecte automatiquement) les types de hachage
crypt(3) Unix suivants : basé sur DES traditionnel, « bigcrypt », basé sur DES
étendu BSDI, basé sur MD5 de FreeBSD (également utilisé sous Linux et dans Cisco IOS),
et basé sur Blowfish d'OpenBSD (désormais également utilisé par certaines
distributions Linux et pris en charge par les versions récentes de Solaris).  Sont
également pris en charge nativement les hachages Kerberos/AFS et LM (basé sur DES) de
Windows, ainsi que les tripcodes basés sur DES.

Lorsqu'il s'exécute sur des distributions Linux avec glibc 2.7 ou supérieur, John 1.7.6
ou supérieur prend également en charge (et détecte automatiquement) les hachages
SHA-crypt (qui sont en réalité utilisés par les versions récentes de Fedora et
d'Ubuntu), avec une parallélisation OpenMP optionnelle (nécessite GCC 4.2 ou
supérieur ; doit être activée explicitement à la compilation en décommentant la
ligne OMPFLAGS appropriée près du début du Makefile).

De même, lorsqu'il s'exécute sur des versions récentes de Solaris, John 1.7.6 ou
supérieur prend en charge et détecte automatiquement les hachages SHA-crypt et
SunMD5, également avec une parallélisation OpenMP optionnelle (nécessite GCC 4.2 ou
supérieur ou une version récente de Sun Studio ; doit être activée explicitement à la
compilation en décommentant la ligne OMPFLAGS appropriée près du début du Makefile,
et à l'exécution en définissant la variable d'environnement OMP_NUM_THREADS au nombre
de threads souhaité).

Les versions « -jumbo » ajoutent la prise en charge de centaines de types de hachages
et de chiffrements supplémentaires, notamment des implémentations intégrées rapides de
SHA-crypt et SunMD5, des hachages de mots de passe Windows NTLM (basés sur MD4),
divers hachages de mots de passe utilisateurs macOS et Mac OS X, des hachages rapides
tels que raw MD5, SHA-1, SHA-256 et SHA-512 (que beaucoup d'« applications web »
ont historiquement utilisés à tort pour les mots de passe), divers autres hachages de
mots de passe d'« applications web », divers hachages de mots de passe de serveurs
SQL et LDAP, et de nombreux autres types de hachages, ainsi que de nombreux
éléments autres que des hachages tels que les clés privées SSH, les fichiers skeykeys
S/Key, les TGT Kerberos, les systèmes de fichiers chiffrés tels que les fichiers .dmg
macOS et « sparse bundles », les archives chiffrées telles que ZIP (PKZIP classique et
WinZip/AES), RAR et 7z, les fichiers de documents chiffrés tels que PDF et ceux de
Microsoft Office - et ce ne sont que quelques exemples.  Pour charger certains de
ces fichiers volumineux pour le cassage, il convient d'abord d'utiliser le programme
*2john correspondant fourni avec, puis de fournir sa sortie à JtR -jumbo.


##	Interface graphique (GUI).

Il existe une interface graphique officielle pour John the Ripper : Johnny.

Bien que Johnny soit orienté vers le cœur de JtR, toutes les fonctionnalités de
base sont censées fonctionner dans toutes les versions, y compris jumbo.

Johnny est un programme distinct, vous devez donc avoir installé John the Ripper
pour l'utiliser.

De plus amples informations sur Johnny et ses versions se trouvent sur le wiki :

https://openwall.info/wiki/john/johnny


##	Documentation.

Le reste de la documentation se trouve dans des fichiers séparés, listés ici
dans l'ordre de lecture recommandé :

* [INSTALL](doc/INSTALL) - instructions d'installation
* [OPTIONS](doc/OPTIONS) - options de ligne de commande et utilitaires supplémentaires
* [MODES](doc/MODES) - modes de cassage : ce qu'ils sont
* [CONFIG](doc/CONFIG) (*) - comment personnaliser
* [RULES](doc/RULES) (*) - syntaxe des règles de liste de mots
* [EXTERNAL](doc/EXTERNAL) (*) - définition d'un mode externe
* [EXAMPLES](doc/EXAMPLES) - exemples d'utilisation - fortement recommandé
* [FAQ](doc/FAQ) - devinez
* [CHANGES](doc/CHANGES) (*) - historique des modifications
* [CONTACT](doc/CONTACT) (*) - comment contacter l'auteur ou obtenir de l'aide autrement
* [CREDITS](doc/CREDITS) (*) - crédits
* [LICENSE](doc/LICENSE) - droits d'auteur et conditions de licence
* [COPYING](doc/COPYING) - GNU GPL version 2, telle que référencée par LICENSE ci-dessus

(*) la plupart des utilisateurs peuvent les ignorer sans risque.

Il existe de nombreux fichiers de documentation supplémentaires dans le répertoire
« doc » de jumbo, que vous voudrez également explorer.

Bonne lecture !
