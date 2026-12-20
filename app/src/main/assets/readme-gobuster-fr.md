# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 Introduction

> Un outil de brute-force rapide et flexible écrit en Go

**Gobuster** est un outil de brute-force de répertoires/fichiers, DNS et hôtes virtuels, performant et écrit en Go. Il est conçu pour être rapide, fiable et facile à utiliser pour les professionnels de la sécurité et les pentesters.

## ✨ Fonctionnalités

- 🚀 **Haute performance** : scans multi-threads avec concurrence configurable
- 🔍 **Modes multiples** : modes répertoire, DNS, hôte virtuel, S3, GCS, TFTP et fuzzing
- 🛡️ **Orienté sécurité** : conçu pour les tests d'intrusion et les évaluations de sécurité
- 🐳 **Support Docker** : disponible en tant que conteneur Docker
- 🔧 **Extensible** : scans basés sur des motifs et wordlists personnalisées

## 🎯 Que peut faire Gobuster ?

- **Énumération de répertoires/fichiers Web** : découvrir les répertoires et fichiers cachés sur les serveurs Web
- **Découverte de sous-domaines DNS** : trouver des sous-domaines avec prise en charge des wildcards
- **Détection d'hôtes virtuels** : identifier les hôtes virtuels sur les serveurs Web cibles
- **Énumération de stockage cloud** : découvrir les buckets Amazon S3 et Google Cloud Storage ouverts
- **Découverte de fichiers TFTP** : trouver des fichiers sur des serveurs TFTP
- **Fuzzing personnalisé** : fuzzing flexible avec paramètres personnalisables

## 🚀 Démarrage rapide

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

### Installation rapide (recommandée)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**Prérequis** : Go 1.24 ou supérieur

### Méthodes d'installation alternatives

#### Utiliser les versions binaires

Téléchargez les binaires pré-compilés depuis la [page des releases](https://github.com/OJ/gobuster/releases).

#### Utiliser Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### Compiler depuis les sources

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### Dépannage de l'installation

Si vous rencontrez des problèmes :

- Assurez-vous que Go version 1.24+ est installé : `go version`
- Vérifiez vos variables d'environnement `$GOPATH` et `$GOBIN`
- Vérifiez que `$GOPATH/bin` est dans votre `$PATH`

## 🎯 Utilisation

Gobuster utilise une approche par modes. Chaque mode est conçu pour des tâches d'énumération spécifiques :

```bash
gobuster [mode] [options]
```

### Obtenir de l'aide

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 Modes disponibles

#### 🌐 Mode répertoire (`dir`)

Énumérer les répertoires et fichiers sur les serveurs Web.

**Utilisation de base :**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**Options avancées :**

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

#### 🔍 Mode DNS (`dns`)

Découvrir des sous-domaines via la résolution DNS.

**Utilisation de base :**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**Options avancées :**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 Mode hôte virtuel (`vhost`)

Découvrir les hôtes virtuels sur les serveurs Web.

**Utilisation de base :**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ Mode S3 (`s3`)

Énumérer les buckets Amazon S3.

**Utilisation de base :**

```bash
gobuster s3 -w bucket-names.txt
```

**Avec sortie de débogage :**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ Mode TFTP (`tftp`)

Énumérer les fichiers sur des serveurs tftp.

**Utilisation de base :**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ Mode GCS (`gcs`)

Énumérer les buckets Google Cloud Storage.

**Utilisation de base :**

```bash
gobuster gcs -w bucket-names.txt
```

**Avec sortie de débogage :**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Mode Fuzz (`fuzz`)

Fuzzing personnalisé avec le mot-clé `FUZZ`.

**Utilisation de base :**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**Exemples avancés :**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 Soutenir

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### Vous adorez cet outil ? Soutenez-le !

Si vous nous soutenez déjà, vous êtes génial. Si ce n'est pas le cas, pas de problème ! Vous voulez nous soutenir ? [Devenez un backer](https://opencollective.com/gobuster#backer) !

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

Tous les fonds donnés à ce projet seront reversés à des œuvres caritatives. Un journal complet des dons caritatifs sera disponible dans ce dépôt au fur et à mesure de leur traitement.

## 💡 Cas d'usage courants

### Tests de sécurité des applications Web

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### Reconnaissance DNS

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### Évaluation du stockage cloud

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 Dépannage

### Problèmes courants

#### « Permission Denied » ou « Access Denied »

- Essayez de réduire le nombre de threads avec le flag `-t`
- Ajoutez des délais entre les requêtes avec `--delay`
- Utilisez un user agent différent avec le flag `-a`

#### « Connection Timeout »

- Augmentez le délai d'attente avec le flag `--timeout`
- Réduisez le nombre de threads pour les cibles plus lentes
- Vérifiez votre connexion Internet

#### « No Results Found »

- Vérifiez que l'URL cible est accessible
- Essayez des wordlists différentes
- Vérifiez le filtrage par codes de statut avec le flag `-s`

### Problèmes de performance

#### Scan lent

- Augmentez le nombre de threads avec le flag `-t` (mais attention à ne pas submerger la cible)
- Utilisez des wordlists plus petites et plus ciblées

## 🎯 Bonnes pratiques

### Directives pour les tests de sécurité

1. **Obtenez toujours une autorisation appropriée** avant de tester une cible
2. **Commencez avec un faible nombre de threads** pour éviter de submerger les serveurs
3. **Utilisez des wordlists adaptées** à la technologie de la cible
4. **Respectez les limites de requêtes** et implémentez des délais si nécessaire
5. **Surveillez votre trafic réseau** pour éviter d'être détecté

### Choix des wordlists

- **Pour les applications Web** : utilisez des wordlists spécifiques à la technologie (PHP, ASP.NET, etc.)
- **Pour les API** : concentrez-vous sur les points d'entrée API courants et les schémas de versionnage
- **Pour le DNS** : utilisez des wordlists spécifiques aux sous-domaines avec des motifs courants
- **Pour le stockage cloud** : utilisez des motifs spécifiques à l'entreprise/la marque

### Gestion de la sortie

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 Ressources supplémentaires

### Wordlists recommandées

- **SecLists** : [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB** : [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS** : [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**Bon hacking ! 🚀**

_N'oubliez pas : testez toujours de manière responsable et avec une autorisation appropriée._

# Changements

<details>

<summary>3.8.2</summary>

## 3.8.2

- Correction du mode étendu pour afficher à nouveau l'URL complète

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Correction du mode étendu qui affichait les entrées en double

</details>

<details>

<summary>3.8</summary>

## 3.8

- Ajout du flag exclude-hostname-length pour ajuster dynamiquement exclude-length, par @0xyy66
- Correction du fuzzing des paramètres de requête
- Ajout du flag `--force` en mode `dir` pour continuer l'exécution si des erreurs de pré-vérification surviennent

</details>

<details>

<summary>3.7</summary>

## 3.7

- utilisation d'une nouvelle bibliothèque cli
- beaucoup plus d'options courtes grâce à la nouvelle bibliothèque cli
- messages d'erreur plus conviviaux
- nettoyage du mode DNS
- renommage de `show-cname` en `check-cname` en mode dns
- suppression du flag `verbose` et introduction de `debug` à la place
- la commande version affiche désormais également certaines variables de build pour plus d'informations
- passage à une autre bibliothèque pkcs12 pour prendre en charge les p12 générés avec openssl3 utilisant HMAC SHA256
- les commentaires dans les wordlists (chaînes commençant par #) ne sont plus ignorés
- avertissement en mode vhost si le switch --append-domain a pu être oublié
- possibilité d'exclure le code de statut et la longueur en mode vhost
- ajout d'automaxprocs pour une utilisation dans docker avec des limites cpu
- journalisation des requêtes http avec debug activé
- possibilité de fuzzing de l'en-tête Host en mode fuzz
- désactivation automatique de l'affichage de la progression lorsque la sortie est redirigée
- correction des caractères spéciaux supplémentaires lors de l'exécution avec `--no-progress`
- avertissement lors de l'utilisation du mode vhost avec un proxy et des URLs basées sur http, car cela pourrait ne pas fonctionner comme prévu
- ajout des paramètres `interface` et `local-ip` pour spécifier l'interface sortante pour les requêtes http
- ajout de la prise en charge de la renégociation tls
- correction de la progression avec les motifs par @acammack
- correction de la découverte de sauvegardes par @acammack
- prise en charge du protocole tcp pour les serveurs dns
- ajout de la prise en charge des paramètres de requête URL

</details>

<details>
<summary>3.6</summary>

## 3.6

- Paramètre de décalage (offset) de la wordlist pour ignorer x lignes du début de la wordlist
- prévention des doubles barres obliques lors de la construction d'une URL en mode dir
- prise en charge de plusieurs valeurs et plages pour `--exclude-length`
- paramètre `no-fqdn` sur le bruteforce dns pour désactiver l'utilisation des domaines de recherche du système. Cela devrait accélérer l'exécution si vous avez configuré des domaines de recherche. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Prise en charge des plages dans les codes de statut et la liste noire de codes de statut. Exemple : 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Activation de la prise en charge de TLS1.0 et TLS1.1
- Ajout du mode TFTP pour rechercher des fichiers sur les serveurs tftp

</details>

<details>
<summary>3.3</summary>

## 3.3

- Prise en charge des certificats clients TLS / mtls
- prise en charge du chargement des extensions depuis un fichier
- prise en charge du fuzzing du corps POST, des en-têtes HTTP et de l'authentification basique
- nouvelle option pour ne pas canoniser les noms d'en-têtes

</details>

<details>
<summary>3.2</summary>

## 3.2

- Utilisation de go 1.19
- utilisation correcte des contexts
- suppression du flag wildcard (sauf en mode DNS)
- sortie en couleur
- nouvelle tentative en cas de timeout
- énumération des buckets Google Cloud
- correction des erreurs de référence nil

</details>

<details>
<summary>3.1</summary>

## 3.1

- énumération des buckets AWS S3 publics
- mode fuzzing
- spécification de la méthode HTTP
- ajout de la prise en charge des motifs. Vous pouvez désormais spécifier un fichier contenant des motifs appliqués à chaque mot, un par ligne. Chaque occurrence du terme `{GOBUSTER}` dans celui-ci sera remplacée par l'élément courant de la wordlist. Veuillez l'utiliser avec précaution, car cela peut fortement augmenter le nombre de requêtes émises.
- Le flag abrégé `p` qui était attribué au proxy est désormais utilisé par le flag de motif

</details>

<details>
<summary>3.0</summary>

## 3.0

- Nouvelles options CLI afin que les modes soient strictement séparés (`-m` a maintenant disparu !)
- Optimisations de performance et meilleure gestion des connexions
- Possibilité d'énumérer les noms de vhost
- Option pour fournir des en-têtes HTTP personnalisés

</details>
