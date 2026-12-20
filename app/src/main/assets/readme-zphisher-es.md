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

<p align="center"><b>Una herramienta de phishing automatizada con más de 30 plantillas, ideal para principiantes.</b></p>

##

<h3><p align="center">Aviso legal</p></h3>

<i>Cualquier acción o actividad relacionada con <b>Zphisher</b> es responsabilidad exclusivamente tuya. El mal uso de este kit de herramientas puede dar lugar a <b>cargos penales</b> contra las personas involucradas. <b>Los colaboradores no serán considerados responsables</b> en caso de que se presenten cargos penales contra cualquier individuo que haga un mal uso de este kit de herramientas para infringir la ley.

<b>Este kit de herramientas contiene materiales que pueden ser potencialmente dañinos o peligrosos para las redes sociales</b>. Consulta las leyes de tu provincia/país antes de acceder, usar o de cualquier otro modo utilizar esto de manera incorrecta.

<b>Esta herramienta está hecha únicamente con fines educativos</b>. No intentes violar la ley con nada de lo que aquí se contiene. <b>Si esa es tu intención, entonces lárgate de aquí</b>!

Solo demuestra "cómo funciona el phishing". <b>No debes hacer mal uso de la información para obtener acceso no autorizado a las redes sociales de alguien</b>. Sin embargo, puedes probarlo bajo tu propio riesgo.</i>

##

### Características

- Páginas de inicio de sesión actualizadas y al día.
- Amigable para principiantes
- Múltiples opciones de túnel
  - Localhost
  - Cloudflared
  - LocalXpose
- Soporte para enmascarar URL
- Soporte para Docker

##

### Instalación

- Simplemente clona este repositorio -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- Ahora ve al directorio clonado y ejecuta `zphisher.sh` -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- En el primer arranque, se instalarán las dependencias y listo. ***Zphisher*** está instalado.

##

### Instalación (Termux)
Puedes instalar zphisher fácilmente en Termux usando tur-repo
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### Una nota :
***Termux desaconseja el hacking*** .. Así que nunca discutas nada relacionado con *zphisher* en ninguno de los grupos de discusión de termux. Para más información consulta : [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### Instalación mediante archivo ".deb"

- Descarga los archivos `.deb` desde la [**Última versión**](https://github.com/htr-tech/zphisher/releases/latest)
- Si estás usando ***termux***, entonces descarga el `*_termux.deb`

- Instala el archivo `.deb` ejecutando
  ```
  apt install <tu ruta hacia el archivo deb>
  ```
  O
  ```
  $ dpkg -i <tu ruta hacia el archivo deb>
  $ apt install -f
  ```

##

### Ejecutar en Docker

- Espejo de la imagen de Docker:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- Usando el script de envoltura [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- Contenedor temporal

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - Recuerda montar el directorio `auth`.

##

<details>
  <summary><h3>Dependencias</h3></summary>

<b>Zphisher</b> requiere los siguientes programas para funcionar correctamente -
- `git`
- `curl`
- `php`

> Todas las dependencias se instalarán automáticamente cuando ejecutes **Zphisher** por primera vez.
</details>

<details>
  <summary><h3>Probado en</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Flujo de trabajo ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### Encuéntrame en:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *Gracias a todos los colaboradores*:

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