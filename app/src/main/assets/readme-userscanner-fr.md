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

Une **suite OSINT 2-en-1** puissante, conçue pour la **reconnaissance approfondie d'e-mails et de noms d'utilisateur**.

Avec **2720+ vecteurs de scan au total**—dont **210+ sites intégrés pour les e-mails** et **2510+ plateformes pour les noms d'utilisateur**—vous pouvez cartographier les empreintes numériques, analyser le comportement d'une cible, découvrir ses centres d'intérêt, obtenir les métadonnées complètes d'un nom d'utilisateur et vérifier les enregistrements de comptes en quelques secondes.

---

## 💖 Sponsors

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>Allez au-delà de l'énumération de comptes.</strong> WebVetted transforme un e-mail ou un nom d'utilisateur en une enquête d'identité complète avec un enrichissement OSINT approfondi, des informations sur les fuites de données, une analyse par IA et un graphique d'identité interactif.</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>Lancer une investigation →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>Plateforme OSINT complète pour enquêteurs et analystes professionnels.</strong> Recherche inversée d'e-mails, de numéros de téléphone et de noms d'utilisateur sur plus de 250 modules. Automatisez votre collecte de renseignements avec nos outils puissants.</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>Pour commencer →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>Obtenez des proxys fiables pour le web scraping et l'automatisation. Utilisez le code promo <em>KAIF15</em> pour 15% de RÉDUCTION !</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>Pour commencer avec 15% de RÉDUCTION →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>Vous cherchez un outil OSINT pour les numéros de téléphone ?</strong> Découvrez notre autre projet <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a> pour révéler des comptes, des e-mails masqués et des photos de profil sans aucune alerte SMS. 
  <a href="https://github.com/kaifcodec/phonsint"><strong>Explorer phonsint →</strong></a>
</p>

## ✨ Fonctionnalités principales

- 🔎 **OSINT approfondi pour e-mails et noms d'utilisateur :** recherchez les enregistrements d'e-mails et effectuez un profilage avancé des noms d'utilisateur sur plus de 2710 plateformes.
- 👤 **Extraction de métadonnées riches :** extrait les avatars, les bios, les nombres d'abonnés, les numéros d'UID, les statuts de vendeur et les attributs de compte.
- 🔀 **Moteur de cross-scan et de pivot :** mine les pseudos, les liens de profil et les adresses e-mail exposées lors des scans initiaux, pivotant automatiquement vers des vecteurs de cibles secondaires.
- 🤖 **Serveur Model Context Protocol (MCP) :** intégration native pour les agents IA comme Claude Desktop, Cursor, Antigravity et les LLM, afin d'exécuter des scans OSINT autonomes et des pivots récursifs.
- 🛡️ **Informations sur les fuites via Hudson Rock (infostealers) :** interrogez les journaux de fuites de logiciels malveillants infostealers avec le flag `--hudson` pour une corrélation des cibles à haute priorité.
- ⚡ **Moteur parallèle à haut débit :** propulsé par `httpx` et `curl_cffi` pour une concurrence maximale avec usurpation automatisée d'empreintes TLS.
- 🔀 **Générateur de permutations et d'alias :** génération de variantes de noms d'utilisateur à base de jokers pour détecter le typosquatting ou des alias alternatifs.
- 📂 **Rapports multi-formats :** exports automatisés en **PDF** (avec photos de profil), **JSON** et **CSV** pour l'intégration dans vos pipelines.
- 🌐 **Pivot de proxys avancé :** rotation de proxys intégrée avec détection automatique du protocole (`http`, `socks5`) et vérification de joignabilité avant le scan (`--validate-proxies`).
- 🎨 **Interface terminal réactive :** suivi dynamique de la progression, grilles de catégories auto-adaptatives (`-lu`/`-le`) et rapports d'état clairs.

---

## 🚀 Installation

### 🐍 Via PyPI (recommandé)

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 Configuration d'un environnement virtuel

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ Via Nix (Linux & macOS)

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 Guide d'utilisation

### 1. Scan de base de noms d'utilisateur et d'e-mails

Scannez un seul nom d'utilisateur ou une seule adresse e-mail sur tous les modules de plateformes disponibles :

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. Cross-scan et renseignements par pivot

Un scan d'e-mail prouve qu'un compte existe, mais révèle rarement un pseudo. `--cross-scan` mine les pseudos exposés, les liens de profil et les adresses e-mail secondaires à partir des profils de la cible, en pivotant vers une reconnaissance en plusieurs passes sur toutes les plateformes correspondantes :

| Direction du pivot | Ce qui est extrait |
| :--- | :--- |
| `-e` → **nom d'utilisateur** | Pseudos ou liens sociaux exposés sur le profil enregistré d'un e-mail |
| `-u` → **nom d'utilisateur** | Alias secondaires affichés sur les profils sociaux de la cible |
| `-u` → **e-mail** | Adresses e-mail publiées sur les pages de profil de la cible |
| `-e` → **e-mail** | Adresses secondaires exposées par les profils e-mail initiaux |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *Pour le score de confiance, les règles de classification des liens et les modèles de coût, voir **[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)**.*

### 3. Informations sur les fuites de logiciels malveillants via Hudson Rock

Vérifiez si le nom d'utilisateur ou l'adresse e-mail d'une cible a été exposé dans des **journaux d'infections par logiciels malveillants infostealers** :

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *Pour voir des captures d'écran du terminal et des aperçus visuels des sorties, voir **[docs/EXAMPLES.md](docs/EXAMPLES.md)**.*

### 4. Scan ciblé par catégorie et par module

Scannez des catégories spécifiques ou des modules individuels, ou listez les modules disponibles dans une grille réactive :

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. Scan en masse à partir de fichiers

Scannez plusieurs cibles à partir d'un fichier d'entrée (une cible par ligne) :

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. Exports de rapports, options et proxys

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. Intégration des agents IA et LLM (serveur MCP)

Connectez `user-scanner` directement aux assistants de codage IA et aux plateformes LLM via le **Model Context Protocol (MCP)**. Cela permet aux agents IA (Claude Desktop, Cursor, Antigravity, Open-WebUI) d'enquêter de manière autonome sur des pseudos et des e-mails, de pivoter vers des profils exposés et d'analyser les empreintes numériques.

#### Démarrage du serveur

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### Configuration du client MCP

Ajoutez `user-scanner` à la configuration de votre client (par exemple `claude_desktop_config.json` ou `mcp_config.json`) :

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### Outils IA exposés

| Outil | Description | Capacités |
| :--- | :--- | :--- |
| `scan_username` | OSINT approfondi de noms d'utilisateur & enrichissement de profils sur les plateformes | Scans ciblés (`category`, `module`), `cross_scan` récursif, injection de proxys, commutateurs de verbosité |
| `scan_email` | Vérification approfondie d'e-mails & découverte de comptes sur les plateformes | Ciblage de la cible, pivot automatique par liens (`cross_scan`), proxys personnalisés, commutateurs de verbosité |
| `list_available_modules` | Découverte dynamique du catalogue et des modules | Permet aux agents IA d'interroger dynamiquement toutes les plateformes et catégories prises en charge |

Un nom de `category` ou de `module` inconnu est rejeté avec une erreur qui suggère les noms valides les plus proches, de sorte qu'une faute de frappe ne se traduise jamais par un scan sans aucun résultat. Utilisez `list_available_modules` pour voir le catalogue complet.

---

## 📚 Centre de documentation

Explorez les guides de documentation détaillés dans le répertoire [`docs/`](docs/) :

- 📋 **[Référence des flags CLI](docs/FLAGS.md)** — Décomposition complète de chaque flag et option CLI.
- 🔀 **[Guide du cross-scan et des pivots](docs/CROSS_SCAN.md)** — Guide approfondi de la reconnaissance multi-passes par cross-scan.
- 🔀 **[Guide de la syntaxe des motifs](docs/PATTERNS.md)** — Motifs à jokers et de permutation pour la génération de noms d'utilisateur.
- 🐍 **[Guide du mode bibliothèque](docs/USAGE.md)** — Appel du moteur Python par programmation depuis vos propres scripts.
- 🌐 **[Guide des proxys et du réseau](docs/PROXIES.md)** — Formats de rotation de proxys, vérifications de santé et dépannage des VPN régionaux.
- 🖼️ **[Galerie média et sorties](docs/EXAMPLES.md)** — Démonstrations vidéo, enregistrements de terminal et aperçus de captures d'écran.

---

## 🐍 Mode bibliothèque Python

Intégrez le moteur de User Scanner directement dans vos scripts Python :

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

> 💡 *Pour la documentation complète de l'API Python et des exemples de vérification par lots de catégories, voir **[docs/USAGE.md](docs/USAGE.md)**.*

---

## 💖 Soutenir le projet

Les plateformes Web mettent constamment à jour leurs flux d'authentification. Maintenir plus de 2710 modules de scan exige un engagement continu pour garder la suite fiable et gratuite pour la communauté de la cybersécurité.

Si `user-scanner` vous a fait gagner des heures de pivots manuels ou vous a aidé dans vos investigations, pensez à soutenir le projet :

👉 **[Sponsoriser sur GitHub](https://github.com/sponsors/kaifcodec)**

### Sponsors du projet

Un immense merci à nos formidables sponsors qui soutiennent le développement continu de `user-scanner` !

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

## 📜 Contribuer

Les contributions de la communauté sont les bienvenues ! Veuillez lire nos **[directives de contribution](CONTRIBUTING.md)** avant d'ouvrir une PR ou de soumettre de nouveaux modules de scan.

---

## ⚠️ Avertissement

Cet outil est fourni strictement à des **fins éducatives**, pour la **recherche en sécurité autorisée** et pour les **investigations OSINT défensives**. Les développeurs n'assument aucune responsabilité et ne sauraient être tenus pour responsables de toute utilisation abusive, conséquence involontaire ou action en justice résultant du déploiement de ce logiciel.
