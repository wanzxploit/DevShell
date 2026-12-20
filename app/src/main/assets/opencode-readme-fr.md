<!-- DevShell : section spéciale placée AU-DESSUS du README original d'opencode -->
## 📱 Dans DevShell (Android / proot) — lisez ceci d'abord

**L'INSTALLATION et la MISE À JOUR ne doivent pas se faire depuis opencode.** Utilisez les boutons du plugin DevShell :

| Ce que vous voulez faire | La bonne méthode dans DevShell |
|---|---|
| Pas encore installé | Bouton **INSTALLER** sur la page du plugin — installation via npm automatique. Une fois réussi, le statut passe à **Installé** et le bouton devient **EXÉCUTER** |
| Mettre à jour vers une nouvelle version | Bouton **METTRE À JOUR** sur la page du plugin (opencode ne doit PAS être en cours d'exécution à ce moment-là) |
| Supprimer opencode | Bouton **DÉSINSTALLER** sur la page du plugin |
| Lancer | Bouton **EXÉCUTER** |

### Pourquoi ne PAS faire `/update` depuis opencode ?

1. **RAM** : opencode consomme déjà à lui seul ±0,5 Go. Lors d'un `/update`, il télécharge
   un binaire d'environ 200 MB **tout en étant encore en cours d'exécution** → Android manque de mémoire et
   **ferme l'application** (c'est le fameux « plantage répété »).
2. **Réseau** : les téléchargements de l'updater passent par GitHub — un canal limité
   (bridé) par les FAI (npm est bien plus rapide ici, ±7 MB/s contre GitHub).
3. **proot** : chaque processus auxiliaire lancé par l'updater paie la taxe
   fork/exec de 37–97 ms — le téléchargement + la vérification paraissent lourds.

La section *Installation* ci-dessous est le README **original d'opencode pour PC**
(curl/brew/npm sous Linux/macOS de bureau). Dans DevShell, les boutons du plugin
font tout cela pour vous.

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
<p align="center">L'agent de codage IA open source.</p>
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

# Package managers
npm i -g @opencode/cli@latest      # or bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS and Linux (recommended, always up to date)
brew install opencode              # macOS and Linux (official brew formula, updated less)
sudo pacman -S opencode            # Arch Linux (Stable)
paru -S opencode-beta              # Arch Linux (Latest from AUR)
mise use -g opencode               # Any OS
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> Supprimez les versions antérieures à 0.1.x avant d'installer.

### Application de bureau (BETA)

OpenCode est également disponible sous forme d'application de bureau. Téléchargez-la depuis [opencode.ai/download](https://opencode.ai/download).

| Plateforme             | Téléchargement                     |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm` ou `.AppImage`      |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### Répertoire d'installation

Le script d'installation installe OpenCode dans `$HOME/.opencode/bin`.

### Agents

OpenCode inclut deux agents intégrés entre lesquels vous pouvez basculer avec la touche `Tab`.

- **build** - Agent par défaut avec accès complet pour le travail de développement
- **plan** - Agent en lecture seule pour l'analyse et l'exploration du code
  - Refuse les modifications de fichiers par défaut
  - Demande la permission avant d'exécuter des commandes bash
  - Idéal pour explorer des bases de code inconnues ou planifier des modifications

Est également inclus un sous-agent **general** pour les recherches complexes et les tâches en plusieurs étapes.
Il est utilisé en interne et peut être invoqué avec `@general` dans les messages.

En savoir plus sur les [agents](https://opencode.ai/docs/agents).

### Documentation

Pour plus d'informations sur la configuration d'OpenCode, [**consultez notre documentation**](https://opencode.ai/docs).

### Contribuer

Si vous souhaitez contribuer à OpenCode, veuillez lire notre [documentation de contribution](./CONTRIBUTING.md) avant de soumettre une pull request.

### Construire sur OpenCode

Si vous travaillez sur un projet lié à OpenCode et utilisant « opencode » dans son nom, par exemple « opencode-dashboard » ou « opencode-mobile », veuillez ajouter une note dans votre README pour préciser qu'il n'est pas développé par l'équipe OpenCode et qu'il n'est affilié à nous d'aucune manière.

---

**Rejoignez notre communauté** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)