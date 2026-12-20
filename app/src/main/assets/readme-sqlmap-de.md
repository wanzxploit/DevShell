# sqlmap

[![.github/workflows/tests.yml](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml/badge.svg)](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml) [![Python 2.7|3.x](https://img.shields.io/badge/python-2.7|3.x-yellow.svg)](https://www.python.org/) [![License](https://img.shields.io/badge/license-GPLv2-red.svg)](https://raw.githubusercontent.com/sqlmapproject/sqlmap/master/LICENSE) [![x](https://img.shields.io/badge/x-@sqlmap-blue.svg)](https://x.com/sqlmap)

sqlmap ist ein Open-Source-Pentesting-Tool, das den Prozess des Aufdeckens und Ausnutzens von SQL-Injection-Schwachstellen sowie die Übernahme von Datenbankservern automatisiert. Es verfügt über eine leistungsstarke Erkennungs-Engine, viele Spezialfunktionen für den ultimativen Pentester und eine breite Palette an Schaltern, darunter Datenbank-Fingerprinting, Datenabruf aus der Datenbank, Zugriff auf das zugrunde liegende Dateisystem und Ausführung von Befehlen auf dem Betriebssystem über Out-of-Band-Verbindungen.

Screenshots
----

![Screenshot](https://raw.github.com/wiki/sqlmapproject/sqlmap/images/sqlmap_screenshot.png)

Auf dem Wiki kannst du dir die [Sammlung der Screenshots](https://github.com/sqlmapproject/sqlmap/wiki/Screenshots) ansehen, die einige der Funktionen demonstrieren.

Installation
----

Du kannst den neuesten Tarball herunterladen, indem du [hier](https://github.com/sqlmapproject/sqlmap/tarball/master) klickst, oder den neuesten Zipball, indem du [hier](https://github.com/sqlmapproject/sqlmap/zipball/master) klickst.

Vorzugsweise kannst du sqlmap herunterladen, indem du das [Git](https://github.com/sqlmapproject/sqlmap)-Repository klonst:

    git clone --depth 1 https://github.com/sqlmapproject/sqlmap.git sqlmap-dev

sqlmap funktioniert auf jeder Plattform out-of-the-box mit [Python](https://www.python.org/download/) in den Versionen **2.7** und **3.x**.

Verwendung
----

Um eine Liste der grundlegenden Optionen und Schalter zu erhalten, verwende:

    python sqlmap.py -h

Um eine Liste aller Optionen und Schalter zu erhalten, verwende:

    python sqlmap.py -hh

Einen Beispiel-Lauf findest du [hier](https://asciinema.org/a/46601).
Um einen Überblick über die Fähigkeiten von sqlmap, eine Liste der unterstützten Funktionen und eine Beschreibung aller Optionen und Schalter samt Beispielen zu erhalten, empfehlen wir dir, die [Benutzerhandbuch](https://github.com/sqlmapproject/sqlmap/wiki/Usage) zu konsultieren.

Links
----

* Homepage: https://sqlmap.org
* Download: [.tar.gz](https://github.com/sqlmapproject/sqlmap/tarball/master) oder [.zip](https://github.com/sqlmapproject/sqlmap/zipball/master)
* Commits-RSS-Feed: https://github.com/sqlmapproject/sqlmap/commits/master.atom
* Issue-Tracker: https://github.com/sqlmapproject/sqlmap/issues
* Benutzerhandbuch: https://github.com/sqlmapproject/sqlmap/wiki
* Häufig gestellte Fragen (FAQ): https://github.com/sqlmapproject/sqlmap/wiki/FAQ
* X: [@sqlmap](https://x.com/sqlmap)
* Demos: [https://www.youtube.com/user/inquisb/videos](https://www.youtube.com/user/inquisb/videos)
* Playground: https://sekumart.sekuripy.hr
* Forschung: https://www.sekuripy.hr/labs/sqlmap/#research
* Screenshots: https://github.com/sqlmapproject/sqlmap/wiki/Screenshots

Übersetzungen
----

* [Arabisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ar-AR.md)
* [Bengalisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bn-BD.md)
* [Bulgarisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bg-BG.md)
* [Chinesisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-zh-CN.md)
* [Kroatisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-hr-HR.md)
* [Niederländisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-nl-NL.md)
* [Französisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fr-FR.md)
* [Georgisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ka-GE.md)
* [Deutsch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-de-DE.md)
* [Griechisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-gr-GR.md)
* [Hindi](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-in-HI.md)
* [Indonesisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-id-ID.md)
* [Italienisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-it-IT.md)
* [Japanisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ja-JP.md)
* [Koreanisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ko-KR.md)
* [Kurdisch (Zentral)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ckb-KU.md)
* [Persisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fa-IR.md)
* [Polnisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pl-PL.md)
* [Portugiesisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pt-BR.md)
* [Russisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ru-RU.md)
* [Serbisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-rs-RS.md)
* [Slowakisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-sk-SK.md)
* [Spanisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-es-MX.md)
* [Türkisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-tr-TR.md)
* [Ukrainisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-uk-UA.md)
* [Vietnamesisch](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-vi-VN.md)