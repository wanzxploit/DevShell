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

<p align="center"><b>Удобный для новичков автоматизированный инструмент фишинга с более чем 30 шаблонами.</b></p>

##

<h3><p align="center">Отказ от ответственности</p></h3>

<i>Любые действия и/или мероприятия, связанные с <b>Zphisher</b>, являются исключительно вашей ответственностью. Неправомерное использование этого набора инструментов может привести к <b>уголовному преследованию</b> соответствующих лиц. <b>Контрибьюторы не несут ответственности</b> в случае возбуждения уголовных дел против лиц, незаконно использующих этот набор инструментов для нарушения закона.

<b>Этот набор инструментов содержит материалы, которые могут быть потенциально вредоносными или опасными для социальных сетей</b>. Ознакомьтесь с законами вашей провинции/страны, прежде чем получать доступ к этому инструменту, использовать его или любым иным неправильным образом применять его.

<b>Этот инструмент создан исключительно в образовательных целях</b>. Не пытайтесь нарушать закон с помощью чего-либо из описанного здесь. <b>Если это ваша цель — тогда убирайтесь отсюда</b>!

Он лишь демонстрирует, «как работает фишинг». <b>Вы не должны использовать эту информацию для получения несанкционированного доступа к чужим социальным сетям</b>. Тем не менее, вы можете опробовать этот инструмент на свой страх и риск.</i>

##

### Возможности

- Актуальные и обновлённые страницы входа.
- Удобство для новичков
- Несколько вариантов туннелирования
  - Localhost
  - Cloudflared
  - LocalXpose
- Поддержка маскировки URL
- Поддержка Docker

##

### Установка

- Просто склонируйте этот репозиторий -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- Теперь перейдите в склонированный каталог и запустите `zphisher.sh` -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- При первом запуске будут установлены все зависимости, и на этом всё. ***Zphisher*** установлен.

##

### Установка (Termux)
Вы можете легко установить zphisher в Termux, используя tur-repo
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### Примечание :
***Termux не поощряет взлом*** .. Поэтому никогда не обсуждайте ничего, связанного с *zphisher*, ни в одной из дискуссионных групп Termux. Подробнее смотрите: [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### Установка через файл ".deb"

- Скачайте файлы `.deb` со страницы [**Latest Release**](https://github.com/htr-tech/zphisher/releases/latest)
- Если вы используете ***termux***, то скачайте `*_termux.deb`

- Установите файл `.deb`, выполнив
  ```
  apt install <your path to deb file>
  ```
  Или
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### Запуск в Docker

- Зеркала Docker-образа:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- С помощью скрипта-обёртки [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- Временный контейнер

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - Не забудьте смонтировать каталог `auth`.

##

<details>
  <summary><h3>Зависимости</h3></summary>

<b>Zphisher</b> требует следующие программы для корректной работы -
- `git`
- `curl`
- `php`

> Все зависимости будут установлены автоматически при первом запуске **Zphisher**.
</details>

<details>
  <summary><h3>Протестировано на</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Рабочий процесс ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### Найти меня можно здесь:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *Благодарим всех контрибьюторов*:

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