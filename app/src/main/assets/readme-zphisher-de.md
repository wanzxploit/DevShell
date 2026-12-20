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

<p align="center"><b>Ein einsteigerfreundliches, automatisiertes Phishing-Tool mit über 30 Vorlagen.</b></p>

##

<h3><p align="center">Haftungsausschluss</p></h3>

<i>Jegliche Handlungen und/oder Aktivitäten im Zusammenhang mit <b>Zphisher</b> liegen ausschließlich in Ihrer Verantwortung. Der Missbrauch dieses Toolkits kann <b>strafrechtliche Konsequenzen</b> gegen die betreffenden Personen nach sich ziehen. <b>Die Mitwirkenden übernehmen keinerlei Verantwortung</b>, falls gegen Personen, die dieses Toolkit missbräuchlich einsetzen, um gegen das Gesetz zu verstoßen, strafrechtliche Ermittlungen eingeleitet werden.

<b>Dieses Toolkit enthält Materialien, die für Social-Media-Konten potenziell schädlich oder gefährlich sein können</b>. Machen Sie sich mit den Gesetzen Ihres Bundeslandes/Ihres Landes vertraut, bevor Sie darauf zugreifen, es verwenden oder es in irgendeiner Weise missbräuchlich nutzen.

<b>Dieses Tool dient ausschließlich zu Bildungszwecken</b>. Versuchen Sie nicht, mit irgendetwas, das hier enthalten ist, gegen das Gesetz zu verstoßen. <b>Wenn dies Ihre Absicht ist, dann verschwinden Sie gefälligst von hier</b>!

Es zeigt lediglich, „wie Phishing funktioniert". <b>Sie dürfen die Informationen nicht missbräuchlich verwenden, um unbefugten Zugriff auf das Social-Media-Konto einer anderen Person zu erhalten</b>. Sie können es jedoch auf eigenes Risiko ausprobieren.</i>

##

### Funktionen

- Aktuelle und aktualisierte Login-Seiten.
- Einsteigerfreundlich
- Mehrere Tunneling-Optionen
  - Localhost
  - Cloudflared
  - LocalXpose
- URL-Maskierung wird unterstützt
- Docker-Unterstützung

##

### Installation

- Einfach dieses Repository klonen -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- Wechseln Sie nun in das geklonte Verzeichnis und führen Sie `zphisher.sh` aus -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- Beim ersten Start werden die Abhängigkeiten installiert, und das war es. ***Zphisher*** ist installiert.

##

### Installation (Termux)
Sie können zphisher ganz einfach in Termux über das tur-repo installieren
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### Ein Hinweis :
***Termux rät von Hacking ab*** .. Besprechen Sie daher niemals etwas im Zusammenhang mit *zphisher* in einer der Termux-Diskussionsgruppen. Weitere Informationen finden Sie hier: [Wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### Installation über die „.deb"-Datei

- Laden Sie die `.deb`-Dateien von der [**Neuesten Version**](https://github.com/htr-tech/zphisher/releases/latest) herunter
- Wenn Sie ***termux*** verwenden, laden Sie die Datei `*_termux.deb` herunter

- Installieren Sie die `.deb`-Datei durch Ausführen von
  ```
  apt install <your path to deb file>
  ```
  Oder
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### Mit Docker ausführen

- Docker-Image-Spiegel:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- Mithilfe des Wrapper-Skripts [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- Temporärer Container

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - Denken Sie daran, das Verzeichnis `auth` einzubinden.

##

<details>
  <summary><h3>Abhängigkeiten</h3></summary>

<b>Zphisher</b> benötigt die folgenden Programme, um ordnungsgemäß zu funktionieren -
- `git`
- `curl`
- `php`

> Alle Abhängigkeiten werden automatisch installiert, wenn Sie **Zphisher** zum ersten Mal ausführen.
</details>

<details>
  <summary><h3>Getestet auf</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Arbeitsablauf ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### Finden Sie mich auf:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *Dank an alle Mitwirkenden*:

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