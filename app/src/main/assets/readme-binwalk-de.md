# Binwalk v3

Dies ist eine aktualisierte Version des Binwalk-Firmware-Analyse-Tools, neu geschrieben in Rust für Geschwindigkeit und Genauigkeit.

![binwalk v3](images/binwalk_animated.svg)

## Was macht es?

Binwalk kann Dateien und Daten identifizieren und optional extrahieren, die in anderen Dateien eingebettet sind.

Während sein Hauptfokus auf der Firmware-Analyse liegt, unterstützt es eine [große Vielfalt](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures) an Datei- und Datentypen.

Mithilfe der [Entropieanalyse](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs) kann es sogar helfen, unbekannte Komprimierung oder Verschlüsselung zu identifizieren!

Binwalk kann angepasst und in deine eigenen Rust-Projekte [integriert](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) werden.

## Wie erhalte ich es?

Der einfachste Weg, Binwalk und alle Abhängigkeiten zu installieren, ist das [Erstellen eines Docker-Images](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image).

Binwalk kann auch über den Rust-Paketmanager [installiert](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) werden.

Oder du kannst es [aus dem Quellcode kompilieren](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)!

## Wie verwende ich es?

Die Verwendung ist _**einfach**_, die Analyse ist _**schnell**_, und die Ergebnisse sind _**detailliert**_:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

Verwende `--help` oder schau dir das [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) für fortgeschrittenere Optionen an!