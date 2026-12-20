<!-- Zphisher -->

<p align="center">
  <img src=".github/misc/logo.png">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-2.3.5-green?style=for-the-badge">
  <img src="https://img.shields.io/github/license/htr-tech/zphisher?style=for-the-badge">
  <img src="https://img.shields.io/github/stars/htr-tech/zphisher?style=for-the-badge">
  <img src="https://img.shields.io/github/issues/htr-tech/zphisher?color=red&style=for-the-badge">
  <img src="https://img.shields.io/github/forks/htr-tech/zphisher?color=teal&style=for-the-badge">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Author-htr--tech-blue?style=flat-square">
  <img src="https://img.shields.io/badge/Open%20Source-Yes-darkgreen?style=flat-square">
  <img src="https://img.shields.io/badge/Maintained%3F-Yes-lightblue?style=flat-square">
  <img src="https://img.shields.io/badge/Written%20In-Bash-darkcyan?style=flat-square">
  <img src="https://hits.seeyoufarm.com/api/count/incr/badge.svg?url=https%3A%2F%2Fgithub.com%2Fhtr-tech%2Fzphisher&title=Visitors&edge_flat=false"/></a>
</p>

<p align="center"><b>Un outil de phishing automatisé, adapté aux débutants, avec plus de 30 modèles.</b></p>

##

<h3><p align="center">Avertissement</p></h3>

<i>Toute action ou activité liée à <b>Zphisher</b> relève de votre seule responsabilité. L'utilisation abusive de cette trousse à outils peut entraîner des <b>accusations criminelles</b> à l'encontre des personnes concernées. <b>Les contributeurs ne seront pas tenus responsables</b> dans l'éventualité où des accusations criminelles seraient portées contre des individus qui utiliseraient cette trousse à outils de manière abusive pour enfreindre la loi.

<b>Cette trousse à outils contient des éléments potentiellement nuisibles ou dangereux pour les réseaux sociaux</b>. Consultez les lois en vigueur dans votre province/pays avant d'y accéder, de l'utiliser ou de l'employer de quelque autre manière que ce soit de façon inappropriée.

<b>Cet outil est conçu à des fins éducatives uniquement</b>. N'essayez pas d'enfreindre la loi avec quoi que ce soit de ce qui est présenté ici. <b>Si c'est votre intention, alors filez illico</b> !

Il ne fait que démontrer « comment fonctionne le phishing ». <b>Vous ne devez pas détourner ces informations pour obtenir un accès non autorisé aux réseaux sociaux d'autrui</b>. Toutefois, vous pouvez l'essayer à vos propres risques.</i>

##

### Fonctionnalités

- Pages de connexion récentes et mises à jour.
- Convivial pour les débutants
- Plusieurs options de tunneling
  - Localhost
  - Cloudflared
  - LocalXpose
- Prise en charge du masquage d'URL
- Prise en charge de Docker

##

### Installation

- Il suffit de cloner ce dépôt -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- Rendez-vous ensuite dans le répertoire cloné et exécutez `zphisher.sh` -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- Au premier lancement, les dépendances seront installées, et voilà. ***Zphisher*** est installé.

##

### Installation (Termux)
Vous pouvez facilement installer zphisher dans Termux en utilisant tur-repo
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### Une remarque :
***Termux déconseille le piratage*** .. Ne discutez donc jamais de quoi que ce soit en rapport avec *zphisher* dans les groupes de discussion Termux. Pour en savoir plus, consultez : [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### Installation via un fichier « .deb »

- Téléchargez les fichiers `.deb` depuis la [**Dernière Version**](https://github.com/htr-tech/zphisher/releases/latest)
- Si vous utilisez ***termux***, téléchargez alors le fichier `*_termux.deb`

- Installez le fichier `.deb` en exécutant
  ```
  apt install <your path to deb file>
  ```
  Ou
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### Exécution sur Docker

- Miroir de l'image Docker :
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- En utilisant le script wrapper [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- Conteneur temporaire

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - N'oubliez pas de monter le répertoire `auth`.

##

<details>
  <summary><h3>Dépendances</h3></summary>

<b>Zphisher</b> requiert les programmes suivants pour fonctionner correctement -
- `git`
- `curl`
- `php`

> Toutes les dépendances seront installées automatiquement lors du premier lancement de **Zphisher**.
</details>

<details>
  <summary><h3>Testé sur</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Workflow ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### Me trouver sur :
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *Merci à tous les contributeurs* :

<table>
  <tr align="center">
    <td><a href="https://github.com/1RaY-1"><img src="https://avatars.githubusercontent.com/u/78962948?s=100" /><br /><sub><b>1RaY-1</b></sub></a></td>
    <td><a href="https://github.com/adi1090x"><img src="https://avatars.githubusercontent.com/u/26059688?s=100" /><br /><sub><b>Aditya Shakya</b></sub></a></td>
    <td><a href="https://github.com/AliMilani"><img src="https://avatars.githubusercontent.com/u/59066012?s=100" /><br /><sub><b>Ali Milani</b></sub></a></td>
    <td><a href="https://github.com/Meht-evaS"><img src="https://avatars.githubusercontent.com/u/57435273?s=100" /><br /><sub><b>AmnesiA</b></sub></a></td>
    <td><a href="https://github.com/KasRoudra"><img src="https://avatars.githubusercontent.com/u/78908440?s=100" /><br /><sub><b>KasRoudra</b></sub></a></td>
   <td><a href="https://github.com/MoisesTapia"><img src="https://avatars.githubusercontent.com/u/28166400?s=100" /><br /><sub><b>Moises Tapia</b></sub></a></td>
  </tr>
  <tr align="center">
   <td><a href="https://github.com/E343IO"><img src="https://avatars.githubusercontent.com/u/74646789?s=100" /><br /><sub><b>Mr.Derek</b></sub></a></td>
    <td><a href="https://github.com/BDhackers009"><img src="https://avatars.githubusercontent.com/u/67186139?s=100" /><br /><sub><b>Mustakim Ahmed</b></sub></a></td>
    <td><a href="https://github.com/sepp0"><img src="https://avatars.githubusercontent.com/u/36642137?s=100" /><br /><sub><b>sepp0</b></sub></a></td>
    <td><a href="https://github.com/TripleHat"><img src="https://avatars.githubusercontent.com/u/68332137?s=100" /><br /><sub><b>TripleHat</b></sub></a></td>
    <td><a href="https://github.com/Yisus7u7"><img src="https://avatars.githubusercontent.com/u/64093255?s=100" /><br /><sub><b>Yisus7u7</b></sub></a></td>
  </tr>
<table>

<!-- // -->