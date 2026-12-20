# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 Einleitung

> Ein schnelles und flexibles Brute-Forcing-Tool, geschrieben in Go

**Gobuster** ist ein leistungsstarkes Brute-Forcing-Tool für Verzeichnisse/Dateien, DNS und virtuelle Hosts, geschrieben in Go. Es wurde für Sicherheitsprofis und Penetrationstester so entworfen, dass es schnell, zuverlässig und einfach zu bedienen ist.

## ✨ Funktionen

- 🚀 **Hohe Leistung**: Multi-Threaded-Scanning mit konfigurierbarer Nebenläufigkeit
- 🔍 **Mehrere Modi**: Verzeichnis-, DNS-, vhost-, S3-, GCS-, TFTP- und Fuzzing-Modi
- 🛡️ **Sicherheitsorientiert**: Gebaut für Penetrationstests und Sicherheitsbewertungen
- 🐳 **Docker-Unterstützung**: Als Docker-Container verfügbar
- 🔧 **Erweiterbar**: Musterbasiertes Scanning und eigene Wortlisten

## 🎯 Was kann Gobuster?

- **Web-Verzeichnis-/Datei-Enumeration**: Versteckte Verzeichnisse und Dateien auf Webservern aufdecken
- **DNS-Subdomain-Findung**: Subdomains mit Wildcard-Unterstützung finden
- **Virtuelle Hosts erkennen**: Virtuelle Hosts auf Ziel-Webservern identifizieren
- **Cloud-Speicher-Enumeration**: Offene Amazon-S3- und Google-Cloud-Storage-Buckets aufdecken
- **TFTP-Datei-Findung**: Dateien auf TFTP-Servern finden
- **Eigenes Fuzzing**: Flexibles Fuzzing mit anpassbaren Parametern

## 🚀 Schnellstart

```bash
# Install gobuster
go install github.com/OJ/gobuster/v3@latest

# Basic directory enumeration
gobuster dir -u https://example.com -w /path/to/wordlist.txt

# DNS subdomain enumeration
gobuster dns -do example.com -w /path/to/wordlist.txt

# Virtual host discovery
gobuster vhost -u https://example.com -w /path/to/wordlist.txt

# S3 bucket enumeration
gobuster s3 -w /path/to/bucket-names.txt
```

## 📦 Installation

### Schnellinstallation (empfohlen)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**Voraussetzungen**: Go 1.24 oder höher

### Alternative Installationsmethoden

#### Über Binary-Releases

Vorkompilierte Binaries von der [Releases-Seite](https://github.com/OJ/gobuster/releases) herunterladen.

#### Über Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### Aus dem Quellcode bauen

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### Fehlerbehebung bei der Installation

Wenn du auf Probleme stößt:

- Stelle sicher, dass Go-Version 1.24+ installiert ist: `go version`
- Prüfe deine Umgebungsvariablen `$GOPATH` und `$GOBIN`
- Verifiziere, dass `$GOPATH/bin` in deinem `$PATH` enthalten ist

## 🎯 Verwendung

Gobuster verwendet einen modusbasierten Ansatz. Jeder Modus ist für bestimmte Enumerationsaufgaben entworfen:

```bash
gobuster [mode] [options]
```

### Hilfe bekommen

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 Verfügbare Modi

#### 🌐 Verzeichnis-Modus (`dir`)

Verzeichnisse und Dateien auf Webservern enumerieren.

**Grundlegende Verwendung:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**Erweiterte Optionen:**

```bash
# With file extensions
gobuster dir -u https://example.com -w wordlist.txt -x php,html,js,txt

# With custom headers and cookies
gobuster dir -u https://example.com -w wordlist.txt -H "Authorization: Bearer token" -c "session=value"

# Show response length
gobuster dir -u https://example.com -w wordlist.txt -l

# Filter by status codes
gobuster dir -u https://example.com -w wordlist.txt -s 200,301,302
```

#### 🔍 DNS-Modus (`dns`)

Subdomains über DNS-Auflösung aufdecken.

**Grundlegende Verwendung:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**Erweiterte Optionen:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 Vhost-Modus (`vhost`)

Virtuelle Hosts auf Webservern aufdecken.

**Grundlegende Verwendung:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ S3-Modus (`s3`)

Amazon-S3-Buckets enumerieren.

**Grundlegende Verwendung:**

```bash
gobuster s3 -w bucket-names.txt
```

**Mit Debug-Ausgabe:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ TFTP-Modus (`tftp`)

Dateien auf TFTP-Servern enumerieren.

**Grundlegende Verwendung:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ GCS-Modus (`gcs`)

Google-Cloud-Storage-Buckets enumerieren.

**Grundlegende Verwendung:**

```bash
gobuster gcs -w bucket-names.txt
```

**Mit Debug-Ausgabe:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Fuzz-Modus (`fuzz`)

Eigenes Fuzzing mit dem `FUZZ`-Schlüsselwort.

**Grundlegende Verwendung:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**Erweiterte Beispiele:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 Unterstützung

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### Liebst du dieses Tool? Unterstütze es!

Wenn du uns bereits unterstützt, bist du spitze. Wenn nicht, ist das auch okay! Willst du uns unterstützen? [Werde ein Backer](https://opencollective.com/gobuster#backer)!

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

Alle Gelder, die an dieses Projekt gespendet werden, werden an wohltätige Zwecke weitergespendet. Ein vollständiges Protokoll der wohltätigen Spenden wird in diesem Repository verfügbar sein, sobald sie verarbeitet sind.

## 💡 Gängige Anwendungsfälle

### Sicherheitsbewertung von Webanwendungen

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### DNS-Aufklärung

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### Cloud-Speicher-Bewertung

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 Fehlerbehebung

### Gängige Probleme

#### "Permission Denied" oder "Access Denied"

- Versuche, die Thread-Anzahl über das Flag `-t` zu reduzieren
- Füge Verzögerungen zwischen Anfragen mit `--delay` ein
- Verwende einen anderen User-Agent über das Flag `-a`

#### "Connection Timeout"

- Erhöhe das Timeout über das Flag `--timeout`
- Reduziere die Thread-Anzahl bei langsamen Zielen
- Prüfe deine Internetverbindung

#### "No Results Found"

- Verifiziere, dass die Ziel-URL erreichbar ist
- Probiere andere Wortlisten
- Prüfe die Filterung nach Statuscodes über das Flag `-s`

### Leistungsprobleme

#### Langsames Scannen

- Erhöhe die Thread-Anzahl über das Flag `-t` (aber passe auf, das Ziel nicht zu überlasten)
- Verwende kleinere, gezieltere Wortlisten

## 🎯 Bewährte Praktiken

### Richtlinien für Sicherheitstests

1. **Hol dir immer eine ordnungsgemäße Genehmigung**, bevor du ein Ziel testest
2. **Starte mit niedrigen Thread-Anzahlen**, um Server nicht zu überlasten
3. **Verwende passende Wortlisten** für die Ziel-Technologie
4. **Respektiere Rate-Limits** und baue bei Bedarf Verzögerungen ein
5. **Beobachte deinen Netzwerkverkehr**, um Entdeckung zu vermeiden

### Auswahl der Wortlisten

- **Für Webanwendungen**: Verwende technologie­spezifische Wortlisten (PHP, ASP.NET usw.)
- **Für APIs**: Konzentriere dich auf gängige API-Endpunkte und Versionierungsmuster
- **Für DNS**: Verwende subdomänenspezifische Wortlisten mit gängigen Mustern
- **Für Cloud-Speicher**: Verwende firmen-/markenspezifische Muster

### Ausgaben-Verwaltung

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 Weitere Ressourcen

### Empfohlene Wortlisten

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**Viel Spaß beim Hacking! 🚀**

_Denke daran: Teste immer verantwortungsvoll und mit ordnungsgemäßer Genehmigung._

# Änderungen

<details>

<summary>3.8.2</summary>

## 3.8.2

- Behoben: Der erweiterte Modus zeigt wieder die vollständige URL an

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Behoben: Der erweiterte Modus zeigte die Einträge doppelt an

</details>

<details>

<summary>3.8</summary>

## 3.8

- Flag `exclude-hostname-length` hinzugefügt, um `exclude-length` dynamisch anzupassen (von @0xyy66)
- Behoben: Fuzzing von Query-Parametern
- Flag `--force` im `dir`-Modus hinzugefügt, um die Ausführung bei Precheck-Fehlern fortzusetzen

</details>

<details>

<summary>3.7</summary>

## 3.7

- neue CLI-Bibliothek verwendet
- dank der neuen CLI-Bibliothek deutlich mehr Kurzoptionen
- benutzerfreundlichere Fehlermeldungen
- DNS-Modus aufgeräumt
- `show-cname` im DNS-Modus in `check-cname` umbenannt
- das `verbose`-Flag entfernt und stattdessen `debug` eingeführt
- der version-Befehl zeigt jetzt auch einige Build-Variablen für weitere Infos an
- zu einer anderen pkcs12-Bibliothek gewechselt, um p12s zu unterstützen, die mit openssl3 erzeugt wurden und SHA256-HMAC verwenden
- Kommentare in Wortlisten (Zeilen, die mit # beginnen) werden nicht mehr ignoriert
- Warnung im vhost-Modus, falls der Schalter --append-domain vergessen worden sein könnte
- im vhost-Modus können Statuscode und Länge ausgeschlossen werden
- automaxprocs hinzugefügt zur Verwendung in Docker mit CPU-Limits
- HTTP-Anfragen mit aktiviertem Debug loggen
- Fuzzing des Host-Headers im Fuzz-Modus ermöglichen
- Fortschrittsausgabe wird automatisch deaktiviert, wenn die Ausgabe umgeleitet wird
- behoben: zusätzliche Sonderzeichen bei Ausführung mit `--no-progress`
- Warnung, wenn der vhost-Modus mit einem Proxy und http-basierten URLs verwendet wird, da dies möglicherweise nicht wie erwartet funktioniert
- Parameter `interface` und `local-ip` hinzugefügt, um das ausgehende Interface für HTTP-Anfragen festzulegen
- Unterstützung für TLS-Renegotiation hinzugefügt
- Fortschritt mit Mustern behoben (von @acammack)
- Auffinden von Backups behoben (von @acammack)
- TCP-Protokoll auf DNS-Servern unterstützen
- Unterstützung für URL-Query-Parameter hinzugefügt

</details>

<details>
<summary>3.6</summary>

## 3.6

- Parameter für den Wortlisten-Offset, um x Zeilen der Wortliste zu überspringen
- doppelte Schrägstriche beim Aufbau einer URL im dir-Modus verhindern
- mehrere Werte und Bereiche bei `--exclude-length` ermöglichen
- Parameter `no-fqdn` beim DNS-Bruteforce, um die Verwendung der Suchdomänen des Systems zu deaktivieren. Dies sollte den Lauf beschleunigen, wenn du einige Suchdomänen konfiguriert hast. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Bereiche im Statuscode und in der Statuscode-Blacklist erlauben. Beispiel: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Unterstützung von TLS1.0 und TLS1.1 aktiviert
- TFTP-Modus hinzugefügt, um Dateien auf TFTP-Servern zu suchen

</details>

<details>
<summary>3.3</summary>

## 3.3

- Unterstützung von TLS-Client-Zertifikaten / mtls
- Laden von Erweiterungen aus einer Datei unterstützen
- Fuzzing des POST-Bodys, von HTTP-Headern und Basic Auth unterstützen
- neue Option, um Headernamen nicht zu kanonisieren

</details>

<details>
<summary>3.2</summary>

## 3.2

- Go 1.19 verwenden
- Kontexte korrekt verwenden
- das Wildcard-Flag loswerden (außer im DNS-Modus)
- farbige Ausgabe
- Wiederholung bei Timeout
- Google-Cloud-Bucket-Enumeration
- Nil-Referenzfehler behoben

</details>

<details>
<summary>3.1</summary>

## 3.1

- öffentliche AWS-S3-Buckets enumerieren
- Fuzzing-Modus
- HTTP-Methode angeben
- Unterstützung für Muster hinzugefügt. Du kannst jetzt eine Datei mit Mustern angeben, die auf jedes Wort einzeln angewendet werden. Jedes Vorkommen des Begriffs `{GOBUSTER}` darin wird durch das aktuelle Wortlisten-Element ersetzt. Bitte mit Vorsicht verwenden, da dies die Anzahl der ausgestellten Anfragen stark erhöhen kann.
- Das Kurzflag `p`, das bisher dem Proxy zugewiesen war, wird jetzt vom pattern-Flag verwendet

</details>

<details>
<summary>3.0</summary>

## 3.0

- Neue CLI-Optionen, sodass die Modi strikt getrennt sind (`-m` ist jetzt weg!)
- Leistungsoptimierungen und besseres Verbindungs-Handling
- Fähigkeit, vhost-Namen zu enumerieren
- Option zum Angeben eigener HTTP-Header

</details>
