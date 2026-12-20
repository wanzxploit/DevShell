<!-- DevShell: dieser Abschnitt gehört GANZ OBEN über das Original-README von opencode -->
## 📱 In DevShell (Android / proot) — zuerst dies lesen

**Installation und Updates niemals aus opencode heraus durchführen.** Verwende die Plugin-Buttons von DevShell:

| Was du tun möchtest | Der richtige Weg in DevShell |
|---|---|
| Noch nicht installiert | Der Button **INSTALLIEREN** auf der Plugin-Seite — installiert automatisch via npm. Nach dem Erfolg wechselt der Status zu **Installiert** und der Button ändert sich zu **AUSFÜHREN** |
| Auf eine neue Version aktualisieren | Der Button **AKTUALISIEREN** auf der Plugin-Seite (opencode läuft zu diesem Zeitpunkt NICHT) |
| opencode entfernen | Der Button **DEINSTALLIEREN** auf der Plugin-Seite |
| Ausführen | Der Button **AUSFÜHREN** |

### Warum NICHT `/update` innerhalb von opencode verwenden?

1. **RAM**: opencode selbst verbraucht bereits ca. 0,5 GB. Bei `/update` wird ein
   Binary von ~200 MB heruntergeladen, **während es noch läuft** → Android geht
   der Speicher aus und **die App wird geschlossen** (das ist das ständige „schließt sich immer wieder").
2. **Netzwerk**: Die Downloads des Updaters laufen über GitHub — ein Weg, den ISPs
   drosseln (npm ist hier deutlich schneller, ca. 7 MB/s gegenüber GitHub).
3. **proot**: Jeder Hilfsprozess, den der Updater startet, zahlt die
   fork/exec-Steuer von 37–97 ms — Herunterladen + Verifikation fühlen sich zäh an.

Der Abschnitt *Installation* unten ist das **Original-README von opencode für den PC**
(curl/brew/npm unter Linux/macOS Desktop). In DevShell übernehmen die Plugin-Buttons
all das für dich.

---

<p align="center">
  <a href="https://opencode.ai">
    <picture>
      <source srcset=".github/assets/logo-ornate-dark.svg" media="(prefers-color-scheme: dark)">
      <source srcset=".github/assets/logo-ornate-light.svg" media="(prefers-color-scheme: light)">
      <img src=".github/assets/logo-ornate-light.svg" alt="OpenCode logo">
    </picture>
  </a>
</p>
<p align="center">Der Open-Source-AI-Coding-Agent.</p>
<p align="center">
  <a href="https://opencode.ai/discord"><img alt="Discord" src="https://img.shields.io/discord/1391832426048651334?style=flat-square&label=discord" /></a>
  <a href="https://www.npmjs.com/package/@opencode/cli"><img alt="npm" src="https://img.shields.io/npm/v/@opencode/cli?style=flat-square" /></a>
  <a href="https://github.com/anomalyco/opencode/actions/workflows/release.yml"><img alt="Build status" src="https://img.shields.io/github/actions/workflow/status/anomalyco/opencode/release.yml?style=flat-square&branch=dev" /></a>
</p>

<p align="center">
  <a href="README.md">English</a> |
  <a href="README.zh.md">简体中文</a> |
  <a href="README.zht.md">繁體中文</a> |
  <a href="README.ko.md">한국어</a> |
  <a href="README.de.md">Deutsch</a> |
  <a href="README.es.md">Español</a> |
  <a href="README.fr.md">Français</a> |
  <a href="README.it.md">Italiano</a> |
  <a href="README.da.md">Dansk</a> |
  <a href="README.ja.md">日本語</a> |
  <a href="README.pl.md">Polski</a> |
  <a href="README.ru.md">Русский</a> |
  <a href="README.bs.md">Bosanski</a> |
  <a href="README.ar.md">العربية</a> |
  <a href="README.no.md">Norsk</a> |
  <a href="README.br.md">Português (Brasil)</a> |
  <a href="README.th.md">ไทย</a> |
  <a href="README.tr.md">Türkçe</a> |
  <a href="README.uk.md">Українська</a> |
  <a href="README.bn.md">বাংলা</a> |
  <a href="README.gr.md">Ελληνικά</a> |
  <a href="README.vi.md">Tiếng Việt</a>
</p>

[![OpenCode Terminal UI](services/site/public/v1/docs/assets/lander/screenshot.png)](https://opencode.ai)

---

### Installation

```bash
# YOLO
curl -fsSL https://opencode.ai/v2/install | bash

# Paketmanager
npm i -g @opencode/cli@latest      # oder bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS und Linux (empfohlen, immer aktuell)
brew install opencode              # macOS und Linux (offizielles Brew-Formula, seltener aktualisiert)
sudo pacman -S opencode            # Arch Linux (Stabil)
paru -S opencode-beta              # Arch Linux (Neueste aus dem AUR)
mise use -g opencode               # Jedes Betriebssystem
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> Entferne Versionen älter als 0.1.x, bevor du installierst.

### Desktop-App (BETA)

OpenCode ist auch als Desktop-Anwendung verfügbar. Lade sie von [opencode.ai/download](https://opencode.ai/download) herunter.

| Plattform             | Download                           |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm` oder `.AppImage`    |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### Installationsverzeichnis

Das Installationsskript installiert OpenCode in `$HOME/.opencode/bin`.

### Agenten

OpenCode enthält zwei eingebaute Agenten, zwischen denen du mit der Taste `Tab` wechseln kannst.

- **build** – Standard-Agent mit vollem Zugriff für Entwicklungsarbeiten
- **plan** – Lesegeschützter Agent für Analyse und Code-Exploration
  - Verbietet Dateiänderungen standardmäßig
  - Fragt vor dem Ausführen von Bash-Befehlen um Erlaubnis
  - Ideal, um unbekannte Codebasen zu erkunden oder Änderungen zu planen

Außerdem ist ein **general**-Subagent für komplexe Suchen und mehrstufige Aufgaben enthalten.
Dieser wird intern verwendet und kann in Nachrichten über `@general` aufgerufen werden.

Erfahre mehr über [Agenten](https://opencode.ai/docs/agents).

### Dokumentation

Weitere Informationen zur Konfiguration von OpenCode findest du [**in unserer Dokumentation**](https://opencode.ai/docs).

### Mitwirken

Wenn du zu OpenCode beitragen möchtest, lies bitte unsere [Contributing-Dokumentation](./CONTRIBUTING.md), bevor du einen Pull-Request einreichst.

### Aufbau auf OpenCode

Wenn du an einem Projekt arbeitest, das mit OpenCode zusammenhängt und „opencode" als Teil seines Namens verwendet, zum Beispiel „opencode-dashboard" oder „opencode-mobile", füge bitte eine Notiz in dein README hinzu, um klarzustellen, dass es nicht vom OpenCode-Team entwickelt wurde und in keiner Weise mit uns verbunden ist.

---

**Werde Teil unserer Community** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)