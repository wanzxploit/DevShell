# User Scanner

<p align="center">
  <img src="https://github.com/user-attachments/assets/49ec8d24-665b-4115-8525-01a8d0ca2ef4" alt="User Scanner Logo" width="600" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1.5.2.5-blueviolet?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/pepy/dt/user-scanner?style=for-the-badge" />
  <a href="https://discord.gg/tVNrKVXb49" target="_blank">
     <img src="https://img.shields.io/badge/Discord-Join%20Chat-7289da?style=for-the-badge&logo=discord&logoColor=white" alt="Discord" />
  </a>
  <a href="https://user-scanner.app?utm_source=github&utm_medium=readme&utm_campaign=repo-badge" target="_blank">
     <img src="https://img.shields.io/badge/Web%20App-user--scanner.app-000000?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Web App" />
  </a>
</p>


<p align="center">
  <a href="https://trendshift.io/repositories/16556" target="_blank">
    <img src="https://trendshift.io/api/badge/repositories/16556" alt="kaifcodec%2Fuser-scanner | Trendshift" width="250" height="55"/>
  </a>
</p>

---

Eine leistungsstarke **2-in-1-OSINT-Suite**, konzipiert für tiefe **E-Mail- und Benutzernamen-Intelligence**.

Mit **2720+ Scan-Vektoren insgesamt** – darunter **210+ E-Mail-integrierte Seiten** und **2510+ Benutzernamen-Plattformen** – kannst du digitale Fußspuren kartieren, das Verhalten von Zielen analysieren, Interessen aufdecken, vollständige Metadaten von Benutzernamen ermitteln und Kontoregistrierungen in Sekunden verifizieren.

---

## 💖 Gefördert von

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>Geh über die reine Konto-Ermittlung hinaus.</strong> WebVetted macht aus einer E-Mail oder einem Benutzernamen eine vollständige Identitätsuntersuchung mit tiefgreifender OSINT-Anreicherung, Breach-Intel, KI-Analyse und einem interaktiven Identitätsgraphen.</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>Eine Untersuchung starten →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>Umfassende OSINT-Plattform für professionelle Ermittler und Analysten.</strong> Rückwärtssuche nach E-Mails, Telefonnummern und Benutzernamen über 250+ Module. Automatisiere deine Intelligence-Beschaffung mit unseren leistungsstarken Tools.</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>Loslegen →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>Besorge zuverlässige Proxys für Web-Scraping und Automatisierung. Nutze den Gutscheincode <em>KAIF15</em> für 15% RABATT!</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>Starte mit 15% RABATT →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>Du suchst Telefonnummern-OSINT?</strong> Schau dir unser anderes Projekt <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a> an, um Konten, maskierte E-Mails und Profilfotos ohne SMS-Benachrichtigungen aufzudecken.
  <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint entdecken →</strong></a>
</p>

## ✨ Hauptmerkmale

- 🔎 **Tiefe E-Mail- und Benutzernamen-OSINT:** E-Mail-Registrierungen nachschlagen und erweitertes Benutzernamen-Profiling über 2710+ Plattformen durchführen.
- 👤 **Umfassendes Metadaten-Scraping:** Lädt Profilbilder, Bio-Beschreibungen, Follower-Zahlen, UID-Nummern, Verkäufer-Status und Kontoattribute aus.
- 🔀 **Cross-Scan & Pivot-Engine:** Bergt Handles, Profil-Links und offengelegte E-Mail-Adressen aus ersten Scans und dreht automatisch über sekundäre Zielvektoren weiter.
- 🤖 **Model Context Protocol (MCP)-Server:** Native KI-Agent-Integration für Claude Desktop, Cursor, Antigravity und LLMs, um autonome OSINT-Scans und rekursive Pivots auszuführen.
- 🛡️ **Hudson Rock Infostealer-Breach-Intel:** Abfrage von Infostealer-Malware-Breach-Logs über das `--hudson`-Flag für Hochprioritäts-Zielkorrelation.
- ⚡ **Hochdurchsatz-Parallel-Engine:** Angetrieben von `httpx` und `curl_cffi` für maximale Nebenläufigkeit mit automatisierter TLS-Fingerprint-Imitation.
- 🔀 **Permutations- & Alias-Generator:** Wildcard-basierte Erzeugung von Benutzernamen-Varianten, um Typosquatting oder alternative Aliasse zu erfassen.
- 📂 **Berichte in mehreren Formaten:** Automatisierte Exporte als **PDF** (mit Profilfotos), **JSON** und **CSV** zur Pipeline-Integration.
- 🌐 **Fortgeschrittenes Proxy-Pivoting:** Eingebauter Proxy-Rotationsmechanismus mit automatischer Protokollerkennung (`http`, `socks5`) und Erreichbarkeitsprüfung vor dem Scan (`--validate-proxies`).
- 🎨 **Reaktionsschnelle Terminal-UI:** Dynamische Fortschrittsverfolgung, sich selbst anpassende Kategorie-Raster (`-lu`/`-le`) und klare Statusberichte.

---

## 🚀 Installation

### 🐍 Über PyPI (empfohlen)

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 Einrichtung einer virtuellen Umgebung

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ Über Nix (Linux & macOS)

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 Bedienungsanleitung

### 1. Grundlegender Benutzernamen- und E-Mail-Scan

Einen einzelnen Benutzernamen oder eine einzelne E-Mail-Adresse über alle verfügbaren Plattformmodule scannen:

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. Cross-Scan & Pivot-Intelligence

Ein E-Mail-Scan beweist, dass ein Konto existiert, offenbart aber selten einen Handle. `--cross-scan` bergt offengelegte Handles, Profil-Links und sekundäre E-Mail-Adressen aus Zielprofilen und dreht in eine mehrstufige Aufklärung über alle passenden Plattformen weiter:

| Pivot-Richtung | Was geborgen wird |
| :--- | :--- |
| `-e` → **Benutzername** | Handles oder Social-Links, die auf dem Profil einer registrierten E-Mail offengelegt werden |
| `-u` → **Benutzername** | Sekundäre Aliasse, die über Social-Profile des Ziels beworben werden |
| `-u` → **E-Mail** | Öffentliche E-Mail-Adressen, die auf den Profilseiten des Ziels veröffentlicht werden |
| `-e` → **E-Mail** | Sekundäre Adressen, die von anfänglichen E-Mail-Profilen offengelegt werden |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *Für Confidence-Scoring, Regeln zur Link-Klassifizierung und Kostenmodelle siehe **[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)**.*

### 3. Hudson Rock Malware-Breach-Intelligence

Prüfen, ob ein Ziel-Benutzername oder eine Ziel-E-Mail-Adresse in **Infostealer-Malware-Infektionslogs** offengelegt wurde:

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *Um Screenshots der Terminal-Ausgabe und visuelle Vorschauen zu sehen, siehe **[docs/EXAMPLES.md](docs/EXAMPLES.md)**.*

### 4. Gezielter Kategorie- & Modul-Scan

Bestimmte Kategorien oder einzelne Module scannen oder verfügbare Module in einem reaktionsschnellen Raster auflisten:

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. Sammel-Scan aus Dateien

Mehrere Ziele aus einer Eingabedatei scannen (ein Ziel pro Zeile):

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. Berichts-Exporte, Optionen & Proxys

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. KI- & LLM-Agent-Integration (MCP-Server)

Verbinde `user-scanner` direkt über das **Model Context Protocol (MCP)** mit KI-Coding-Assistenten und LLM-Plattformen. Dies ermöglicht es KI-Agenten (Claude Desktop, Cursor, Antigravity, Open-WebUI), autonom Handles und E-Mails zu untersuchen, auf offengelegten Profilen weiterzudrehen und digitale Fußspuren zu analysieren.

#### Server starten

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### MCP-Client-Konfiguration

Füge `user-scanner` zu deiner Client-Konfiguration hinzu (z. B. `claude_desktop_config.json` oder `mcp_config.json`):

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### Bereitgestellte KI-Tools

| Tool | Beschreibung | Fähigkeiten |
| :--- | :--- | :--- |
| `scan_username` | Tiefe Benutzernamen-OSINT & Profil-Anreicherung über Plattformen hinweg | Gezielte Scans (`category`, `module`), rekursives `cross_scan`, Proxy-Injektion, Lautstärke-Schalter |
| `scan_email` | Tiefe E-Mail-Verifikation & Konto-Auffindung über Plattformen hinweg | Ziel-Eingrenzung, automatisiertes Link-Pivoting (`cross_scan`), benutzerdefinierte Proxys, Lautstärke-Schalter |
| `list_available_modules` | Dynamischer Katalog- & Modul-Auffindung | Ermöglicht es KI-Agenten, alle unterstützten Plattformen und Kategorien dynamisch abzufragen |

Ein unbekannter `category`- oder `module`-Name wird mit einem Fehler abgelehnt, der die nächstgelegenen gültigen Namen vorschlägt, sodass ein Tippfehler nie als Scan ohne Funde zurückkommt. Verwende `list_available_modules`, um den vollständigen Katalog zu sehen.

---

## 📚 Dokumentations-Hub

Entdecke detaillierte Dokumentationsleitfäden im Verzeichnis [`docs/`](docs/):

- 📋 **[CLI-Flags-Referenz](docs/FLAGS.md)** — Vollständige Aufschlüsselung jedes CLI-Flags und jeder Option.
- 🔀 **[Cross-Scan & Pivot-Leitfaden](docs/CROSS_SCAN.md)** — Ausführlicher Leitfaden zur mehrstufigen Cross-Scan-Aufklärung.
- 🔀 **[Leitfaden zur Muster-Syntax](docs/PATTERNS.md)** — Wildcard- und Permutationsmuster zur Benutzernamen-Generierung.
- 🐍 **[Leitfaden zum Bibliotheksmodus](docs/USAGE.md)** — Programmatischer Aufruf der Python-Engine aus eigenen Skripten.
- 🌐 **[Proxy- & Netzwerk-Leitfaden](docs/PROXIES.md)** — Proxy-Rotationsformate, Health Checks und Fehlerbehebung bei regionalen VPNs.
- 🖼️ **[Medien- & Ausgabegalerie](docs/EXAMPLES.md)** — Videodemonstrationen, Terminal-Aufzeichnungen und Screenshot-Vorschauen.

---

## 🐍 Python-Bibliotheksmodus

Integriere die User-Scanner-Engine direkt in deine Python-Skripte:

```python
import asyncio
from user_scanner.core import engine
from user_scanner.email_scan.shopping import etsy

async def main():
    # Engine validates target against module and returns Result object
    result = await engine.check(etsy, "test@gmail.com")
    print(result.to_json())

asyncio.run(main())
```

> 💡 *Für die vollständige Python-API-Dokumentation und Beispiele zur batchweisen Kategorieprüfung siehe **[docs/USAGE.md](docs/USAGE.md)**.*

---

## 💖 Unterstütze das Projekt

Web-Plattformen ändern ständig ihre Authentifizierungsabläufe. Die Wartung von über 2710+ Scan-Modulen erfordert eine rund um die Uhr geleistete Verpflichtung, um die Suite zuverlässig und für die Cybersecurity-Community kostenlos zu halten.

Wenn `user-scanner` dir stundenlanges manuelles Pivoting erspart oder deine Untersuchungen unterstützt hat, erwäge eine Unterstützung des Projekts:

👉 **[Auf GitHub sponsern](https://github.com/sponsors/kaifcodec)**

### Projekt-Sponsoren

Großen Dank an unsere großartigen Sponsoren, die die laufende Entwicklung von `user-scanner` unterstützen!

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/soxoj">
        <img src="https://github.com/soxoj.png?size=100" width="50px;" alt="soxoj"/>
        <br />
        <sub><b>@soxoj</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/hienyimba">
        <img src="https://github.com/hienyimba.png?size=100" width="50px;" alt="hienyimba"/>
        <br />
        <sub><b>@hienyimba</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/InDieTasten">
        <img src="https://github.com/InDieTasten.png?size=100" width="50px;" alt="InDieTasten"/>
        <br />
        <sub><b>@InDieTasten</b></sub>
      </a>
    </td>
  </tr>
</table>

---

## 📜 Mitwirken

Wir begrüßen Beiträge aus der Community! Bitte lies unsere **[Contributing Guidelines](CONTRIBUTING.md)**, bevor du einen PR eröffnest oder neue Scan-Module einreichst.

---

## ⚠️ Haftungsausschluss

Dieses Tool wird ausschließlich für **Bildungszwecke**, **autorisierte Sicherheitsforschung** und **defensive OSINT-Untersuchungen** bereitgestellt. Die Entwickler übernehmen keine Haftung und sind nicht verantwortlich für jeglichen Missbrauch, unbeabsichtigte Folgen oder rechtliche Schritte, die aus dem Einsatz dieser Software resultieren.
