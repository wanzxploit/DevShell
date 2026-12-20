Informations générales
----------------------

Wireshark est un analyseur de trafic réseau, ou « sniffer », pour Linux, macOS,
\*BSD et les autres systèmes d'exploitation Unix et de type Unix, ainsi que pour Windows.
Il utilise Qt, une bibliothèque d'interface graphique, ainsi que libpcap et npcap comme
bibliothèques de capture et de filtrage de paquets.

La distribution Wireshark inclut également TShark, un sniffer orienté ligne
(similaire à snoop de Sun ou à tcpdump) qui utilise le même code d'analyse
des protocoles, de lecture et d'écriture de fichiers de capture et de filtrage
de paquets que Wireshark, ainsi qu'editcap, un programme permettant de lire des
fichiers de capture et d'écrire les paquets de ce fichier de capture, éventuellement
dans un autre format de fichier de capture, et avec possibilité de retirer
certains paquets de la capture.

Le site officiel de Wireshark est https://www.wireshark.org.

La dernière distribution est disponible dans le sous-répertoire https://www.wireshark.org/download


Installation
------------

Le projet Wireshark est régulièrement compilé et testé sur les plateformes suivantes :

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Des paquets d'installation officiels sont disponibles pour Microsoft Windows et
macOS.

Il est disponible sous forme de paquet standard ou complémentaire pour de nombreux
systèmes d'exploitation et distributions Linux populaires, dont Debian, Ubuntu, Fedora,
CentOS, RHEL, Arch, Gentoo, openSUSE, FreeBSD, DragonFly BSD, NetBSD et
OpenBSD.

Il est en outre disponible via de nombreux systèmes de paquets tiers
tels que pkgsrc, OpenCSW, Homebrew et MacPorts.

Il devrait fonctionner sur d'autres systèmes de type Unix sans trop de difficultés.

Dans certains cas, la version actuelle de Wireshark peut ne pas prendre en charge
votre système d'exploitation. C'est le cas de Windows XP, qui est pris en charge par
Wireshark 1.10 et versions antérieures. Dans d'autres cas, le paquet standard de
Wireshark peut simplement être ancien. C'est le cas de Solaris et HP-UX.

Python 3 est nécessaire pour compiler Wireshark. AsciiDoctor est requis pour
compiler la documentation, y compris les pages de manuel. Perl et flex sont
nécessaires pour générer une partie du code source.

Vous devez donc installer Python 3, AsciiDoctor et GNU « flex » (le
« lex » standard ne fonctionnera pas) sur les systèmes qui en sont dépourvus. Vous
pourrez également avoir besoin d'installer Perl.

Les instructions d'installation complètes se trouvent dans le fichier INSTALL et dans le
Guide du développeur à l'adresse https://www.wireshark.org/docs/wsdg_html_chunked/

Consultez également les fichiers README._OS_ appropriés pour les instructions
d'installation propres à chaque système d'exploitation.

Utilisation
-----------

Afin de capturer des paquets depuis le réseau, vous devez rendre le programme
dumpcap set-UID root ou disposer d'un accès à l'entrée appropriée sous `/dev`
si votre système le prévoit ainsi (les systèmes dérivés de BSD, ainsi que les
systèmes comme Solaris et HP-UX qui prennent en charge DLPI, entrent
généralement dans cette catégorie).  Bien qu'il puisse être tentant de
rendre les exécutables Wireshark et TShark setuid root, ou de les exécuter en
tant que root, nous vous prions de ne pas le faire.  Le processus de capture a été
isolé dans dumpcap ; ce programme simple a moins de chances de contenir des failles
de sécurité et il est donc plus sûr de l'exécuter en tant que root.

Veuillez consulter la page de manuel pour une description de chaque option
de ligne de commande et de chaque fonctionnalité d'interface.


Types de fichiers multiples
---------------------------

Wireshark peut lire les paquets de plusieurs types de fichiers différents.  Consultez
la page de manuel de Wireshark ou le Guide de l'utilisateur de Wireshark pour une liste des
formats de fichiers pris en charge.

Wireshark peut lire de manière transparente les versions compressées de n'importe lequel de
ces fichiers si la bibliothèque de compression requise était disponible au moment
où Wireshark a été compilé.
Les formats de compression actuellement pris en charge sont :

- GZIP
- LZ4
- ZSTD

GZIP et LZ4 (lors de l'utilisation de blocs indépendants, qui est le comportement
par défaut) prennent en charge la recherche aléatoire rapide, ce qui offre de bien
meilleures performances d'interface graphique sur les gros fichiers. Chacun de ces formats
de compression peut être désactivé à la compilation en passant l'option
correspondante à cmake, c'est-à-dire `cmake -DENABLE_ZLIB=OFF`,
`cmake -DENABLE_LZ4=OFF` ou `cmake -DENABLE_ZSTD=OFF`.

Bien que Wireshark puisse lire les fichiers iptrace d'AIX, la documentation sur
la commande de trace de paquets iptrace d'AIX est peu abondante.  La commande
`iptrace` démarre un démon que vous devez tuer pour arrêter la trace. De manière
empirique, il semble que l'envoi d'un signal HUP à ce démon iptrace entraîne un
arrêt propre et l'écriture d'un paquet complet dans le fichier de trace. Si un
paquet partiel est enregistré à la fin, Wireshark se plaindra à la lecture de
ce fichier, mais vous pourrez lire tous les autres paquets.  Si cela se produit,
veuillez en informer les développeurs de Wireshark à wireshark-dev@wireshark.org ;
veillez à nous envoyer une copie de ce fichier de trace s'il est petit et ne
contient pas de données sensibles.

La prise en charge des produits Lucent/Ascend se limite à la sortie de trace de débogage
générée par les séries de produits MAX et Pipeline.  Wireshark peut lire
la sortie des commandes `wandsession`, `wandisplay`, `wannext` et `wdd`.

Wireshark peut également lire la sortie de trace des dump des routeurs de la gamme
« Compact Router » de Toshiba (routeurs ISDN TR-600 et TR-650). Vous pouvez vous
connecter au routeur via telnet et démarrer une session de dump avec `snoop dump`.

La sortie de débogage L2 de CoSine peut également être lue par Wireshark. Pour obtenir
la sortie de débogage L2, entrez d'abord dans le mode diags, puis utilisez les
commandes `create-pkt-log-profile` et `apply-pkt-lozg-profile` dans la
catégorie layer-2. Pour plus de détails sur l'utilisation de ces commandes,
vous devriez consulter la commande d'aide via `layer-2 create ?` ou `layer-2 apply ?`.

Pour utiliser les traces Lucent/Ascend, Toshiba et CoSine avec Wireshark, vous devez
rediriger la sortie de trace vers un fichier sur disque.  La trace se produit à
l'intérieur du routeur et celui-ci n'a aucun moyen d'enregistrer la trace dans un
fichier pour vous. Un moyen simple de procéder sous Unix est d'exécuter
`telnet <ascend> | tee <outfile>`. Ou, si votre système dispose de la commande
« script », vous pouvez enregistrer une session shell, y compris telnet, dans un
fichier. Par exemple, pour consigner dans un fichier nommé tracefile.out :

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~


Résolution de noms
------------------

Wireshark tentera d'utiliser les capacités de résolution de noms inverse
lors du décodage des paquets IPv4 et IPv6.

Si vous souhaitez désactiver la résolution de noms lors de l'utilisation de Wireshark, démarrez
Wireshark avec l'option `-n` pour désactiver toute résolution de noms (y compris
la résolution des adresses MAC et des numéros de ports TCP/UDP/SMTP en noms) ou
avec l'option `-N mt` pour désactiver la résolution de noms pour toutes les
adresses de la couche réseau (IPv4, IPv6, IPX).

Vous pouvez en faire le réglage par défaut en ouvrant la boîte de dialogue
Préférences via l'élément Préférences du menu Édition, en sélectionnant
« Résolution de noms », en désactivant les options de résolution de noms appropriées,
puis en cliquant sur « OK ».


SNMP
----

Wireshark peut effectuer un décodage basique des paquets SNMP ; il peut également
utiliser la bibliothèque libsmi pour un décodage plus sophistiqué en lisant
les fichiers MIB et en utilisant les informations de ces fichiers pour afficher les OIDs
et les valeurs de liaison de variables de manière plus conviviale.  CMake déterminera
automatiquement si la bibliothèque libsmi est présente sur votre système.  Si vous
disposez de la bibliothèque libsmi mais ne voulez _pas_ que Wireshark l'utilise, vous
pouvez exécuter cmake avec l'option `-DENABLE_SMI=OFF`.

Comment signaler un bogue
-------------------------

Wireshark est en développement constant, il est donc possible que vous
rencontriez un bogue lors de son utilisation. Veuillez signaler les bogues à
l'adresse https://gitlab.com/wireshark/wireshark/-/issues.
Veillez à inclure dans le rapport de bogue :

1. Les informations de compilation complètes provenant de l'élément
   « À propos de Wireshark » du menu Aide ou la sortie de `wireshark -v` pour
   les bogues de Wireshark, et la sortie de `tshark -v` pour les bogues de
   TShark ;

2. Si le bogue s'est produit sous Linux, la distribution Linux que vous
   utilisiez, ainsi que la version de cette distribution ;

3. La commande que vous avez utilisée pour lancer Wireshark, si vous avez
   exécuté Wireshark depuis la ligne de commande, ou TShark, si vous avez
   exécuté TShark, ainsi que la séquence d'opérations que vous avez effectuées
   et qui a provoqué l'apparition du bogue.

Si le bogue est produit par un fichier de trace particulier, veuillez veiller à
joindre au rapport de bogue un fichier de trace accompagné de la description de
votre problème.  Si le fichier de trace contient des informations sensibles
(p. ex. des mots de passe), alors veuillez ne pas l'envoyer.

Si Wireshark a planté avec une erreur « segmentation violation », « bus error »,
« abort » ou toute autre erreur produisant un fichier core dump UNIX, vous
pouvez beaucoup aider les développeurs si vous avez un débogueur installé.  Une
trace de pile peut être obtenue à l'aide de votre débogueur (« gdb » dans cet
exemple), du binaire wireshark et du fichier core obtenu.  Voici un exemple
d'utilisation de la commande « backtrace » de gdb à cette fin.

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

Le fichier core dump peut être nommé « wireshark.core » plutôt que « core » sur
certaines plateformes (p. ex. les systèmes BSD).  Si vous avez obtenu un core dump
avec TShark plutôt qu'avec Wireshark, utilisez « tshark » comme premier argument
du débogueur ; le core dump peut être nommé « tshark.core ».

Licence
-------

Wireshark est distribué sous la GNU GPLv2. Consultez le fichier COPYING pour
le texte intégral de la licence. En cas de doute, le texte intégral est la partie
juridiquement contraignante. Ces notes ont simplement pour but de faciliter la
compréhension pour les personnes peu familières de la GPLv2.

Il n'existe aucune restriction sur son utilisation. Il existe des restrictions sur sa
distribution sous forme source ou binaire.

La plupart des parties de Wireshark sont couvertes par une licence « GPL version 2 ou
ultérieure ». Certains fichiers sont couverts par des licences différentes mais
compatibles avec la GPLv2.

À titre d'exception notable, certains utilitaires distribués avec les sources de
Wireshark sont couverts par d'autres licences qui ne sont pas elles-mêmes directement
compatibles avec la GPLv2. Ce n'est pas un problème, car seuls les outils eux-mêmes
sont sous ces licences ; la sortie de ces outils n'est pas considérée comme une
œuvre dérivée et peut donc être sous licence en toute sécurité pour l'usage de
Wireshark. Une sélection non exhaustive de ces outils comprend :
 - l'utilitaire pidl (tools/pidl), sous licence GPLv3+.

Certaines parties de Wireshark peuvent être compilées et distribuées sous forme de
bibliothèques. Ces parties restent couvertes par la GPL, et NON par la Licence
Publique Générale Amoindrie ou toute autre licence.

Si vous intégrez tout ou partie de Wireshark dans votre propre application et que
vous choisissez de la publier ou de la diffuser, alors l'œuvre combinée doit être
diffusée selon les termes de la GPLv2.


Clause de non-responsabilité
----------------------------

Aucune garantie, expresse ou implicite, n'est associée à ce produit.
Utilisation à vos propres risques.


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>
