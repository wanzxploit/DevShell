Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap wird unter einer eigenen Lizenz veröffentlicht, die auf der GPLv2 basiert
(aber nicht mit ihr kompatibel ist). Die Nmap-Lizenz erlaubt Endnutzern die
kostenlose Nutzung, und wir bieten zudem eine kommerzielle Lizenz für Firmen an,
die die Nmap-Technologie zusammen mit ihren Produkten weiterverbreiten möchten.
Siehe [Nmap Copyright und Lizenzierung](https://nmap.org/book/man-legal.html)
für alle Details.

Die neueste Version dieser Software sowie binäre Installationspakete für
Windows, macOS und Linux (RPM) sind auf
[Nmap.org](https://nmap.org/download.html) verfügbar.

Die vollständige Dokumentation ist ebenfalls
[auf der Nmap.org-Website](https://nmap.org/docs.html) verfügbar.

Fragen und Vorschläge können an
[die Nmap-dev-Mailingliste](https://nmap.org/mailman/listinfo/dev) gesendet werden.

Installation
----------
Im Idealfall kannst du einfach Folgendes eingeben:

    ./configure
    make
    make install

Für deutlich ausführlichere Hinweise zur Kompilierung, Installation und
Deinstallation lies die
[Nmap-Installationsanleitung](https://nmap.org/book/install.html) auf Nmap.org.

Nmap verwenden
----------
Nmap bietet zahlreiche Funktionen, aber der Einstieg ist so einfach wie das
Ausführen von `nmap scanme.nmap.org`. Das Ausführen von `nmap` ohne
Parameter liefert eine hilfreiche Liste der gängigsten Optionen, die in
[der Manpage](https://nmap.org/book/man.html) ausführlich behandelt werden.
Benutzer, die eine grafische Oberfläche bevorzugen, können das mitgelieferte
[Zenmap-Frontend](https://nmap.org/zenmap/) verwenden.

Mitwirken
----------
Informationen zum Einreichen von Fehlerberichten und zum Beitragen zum
Nmap-Projekt findest du in den Dateien
[HACKING](HACKING) und [CONTRIBUTING.md](CONTRIBUTING.md).