# sqlmap

[![.github/workflows/tests.yml](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml/badge.svg)](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml) [![Python 2.7|3.x](https://img.shields.io/badge/python-2.7|3.x-yellow.svg)](https://www.python.org/) [![License](https://img.shields.io/badge/license-GPLv2-red.svg)](https://raw.githubusercontent.com/sqlmapproject/sqlmap/master/LICENSE) [![x](https://img.shields.io/badge/x-@sqlmap-blue.svg)](https://x.com/sqlmap)

sqlmap est un outil de test d'intrusion open source qui automatise le processus de détection et d'exploitation des failles d'injection SQL ainsi que la prise de contrôle de serveurs de bases de données. Il est doté d'un puissant moteur de détection, de nombreuses fonctionnalités spécialisées pour le testeur d'intrusion ultime, et d'une vaste gamme de commutateurs incluant la prise d'empreinte de la base de données, l'extraction de données de la base, l'accès au système de fichiers sous-jacent et l'exécution de commandes sur le système d'exploitation via des connexions hors bande.

Captures d'écran
----

![Screenshot](https://raw.github.com/wiki/sqlmapproject/sqlmap/images/sqlmap_screenshot.png)

Vous pouvez consulter la [collection de captures d'écran](https://github.com/sqlmapproject/sqlmap/wiki/Screenshots) illustrant certaines fonctionnalités sur le wiki.

Installation
----

Vous pouvez télécharger la dernière archive tar en cliquant [ici](https://github.com/sqlmapproject/sqlmap/tarball/master) ou la dernière archive zip en cliquant [ici](https://github.com/sqlmapproject/sqlmap/zipball/master).

De préférence, vous pouvez télécharger sqlmap en clonant le dépôt [Git](https://github.com/sqlmapproject/sqlmap) :

    git clone --depth 1 https://github.com/sqlmapproject/sqlmap.git sqlmap-dev

sqlmap fonctionne directement, sans configuration, avec [Python](https://www.python.org/download/) version **2.7** et **3.x** sur n'importe quelle plateforme.

Utilisation
----

Pour obtenir la liste des options et commutateurs de base, utilisez :

    python sqlmap.py -h

Pour obtenir la liste de toutes les options et commutateurs, utilisez :

    python sqlmap.py -hh

Vous pouvez trouver un exemple d'exécution [ici](https://asciinema.org/a/46601).
Pour avoir un aperçu des capacités de sqlmap, une liste des fonctionnalités prises en charge et une description de toutes les options et commutateurs, avec des exemples, il vous est conseillé de consulter le [manuel de l'utilisateur](https://github.com/sqlmapproject/sqlmap/wiki/Usage).

Liens
----

* Page d'accueil : https://sqlmap.org
* Téléchargement : [.tar.gz](https://github.com/sqlmapproject/sqlmap/tarball/master) ou [.zip](https://github.com/sqlmapproject/sqlmap/zipball/master)
* Flux RSS des commits : https://github.com/sqlmapproject/sqlmap/commits/master.atom
* Gestionnaire de tickets : https://github.com/sqlmapproject/sqlmap/issues
* Manuel de l'utilisateur : https://github.com/sqlmapproject/sqlmap/wiki
* Foire aux questions (FAQ) : https://github.com/sqlmapproject/sqlmap/wiki/FAQ
* X : [@sqlmap](https://x.com/sqlmap)
* Démos : [https://www.youtube.com/user/inquisb/videos](https://www.youtube.com/user/inquisb/videos)
* Terrain de jeu : https://sekumart.sekuripy.hr
* Recherche : https://www.sekuripy.hr/labs/sqlmap/#research
* Captures d'écran : https://github.com/sqlmapproject/sqlmap/wiki/Screenshots

Traductions
----

* [Arabe](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ar-AR.md)
* [Bengali](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bn-BD.md)
* [Bulgare](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bg-BG.md)
* [Chinois](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-zh-CN.md)
* [Croate](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-hr-HR.md)
* [Néerlandais](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-nl-NL.md)
* [Français](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fr-FR.md)
* [Géorgien](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ka-GE.md)
* [Allemand](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-de-DE.md)
* [Grec](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-gr-GR.md)
* [Hindi](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-in-HI.md)
* [Indonésien](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-id-ID.md)
* [Italien](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-it-IT.md)
* [Japonais](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ja-JP.md)
* [Coréen](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ko-KR.md)
* [Kurde (central)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ckb-KU.md)
* [Persan](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fa-IR.md)
* [Polonais](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pl-PL.md)
* [Portugais](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pt-BR.md)
* [Russe](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ru-RU.md)
* [Serbe](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-rs-RS.md)
* [Slovaque](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-sk-SK.md)
* [Espagnol](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-es-MX.md)
* [Turc](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-tr-TR.md)
* [Ukrainien](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-uk-UA.md)
* [Vietnamien](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-vi-VN.md)