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

<p align="center"><b>Uma ferramenta automatizada de phishing com mais de 30 templates, ideal para iniciantes.</b></p>

##

<h3><p align="center">Aviso legal</p></h3>

<i>Qualquer ação e/ou atividade relacionada ao <b>Zphisher</b> é de sua inteira responsabilidade. O uso indevido deste kit de ferramentas pode resultar em <b>acusações criminais</b> contra as pessoas envolvidas. <b>Os contribuidores não serão responsabilizados</b> caso qualquer acusação criminal seja movida contra indivíduos que utilizem este kit de ferramentas de forma indevida para violar a lei.

<b>Este kit de ferramentas contém materiais que podem ser potencialmente danosos ou perigosos para as redes sociais</b>. Consulte as leis do seu estado/província ou país antes de acessar, usar ou, de qualquer outra forma, utilizar isto de maneira indevida.

<b>Esta ferramenta foi criada apenas para fins educacionais</b>. Não tente violar a lei com nada do que está contido aqui. <b>Se essa é a sua intenção, então caia fora daqui</b>!

Ela apenas demonstra "como o phishing funciona". <b>Você não deve usar indevidamente as informações para obter acesso não autorizado às redes sociais de outra pessoa</b>. No entanto, você pode testá-la por sua conta e risco.</i>

##

### Funcionalidades

- Páginas de login mais recentes e atualizadas.
- Amigável para iniciantes
- Múltiplas opções de tunneling
  - Localhost
  - Cloudflared
  - LocalXpose
- Suporte a mascaramento de URL
- Suporte ao Docker

##

### Instalação

- Basta clonar este repositório -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- Agora vá para o diretório clonado e execute `zphisher.sh` -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- Na primeira execução, as dependências serão instaladas, e pronto. ***Zphisher*** está instalado.

##

### Instalação (Termux)
Você pode instalar o zphisher facilmente no Termux usando o tur-repo
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### Uma observação :
***O Termux desencoraja hacking*** .. Portanto, nunca discuta nada relacionado ao *zphisher* em nenhum dos grupos de discussão do termux. Para saber mais, acesse : [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### Instalação via arquivo ".deb"

- Baixe os arquivos `.deb` a partir da [**Última versão (Release)**](https://github.com/htr-tech/zphisher/releases/latest)
- Se você está usando o ***termux***, então baixe o arquivo `*_termux.deb`

- Instale o arquivo `.deb` executando
  ```
  apt install <seu caminho para o arquivo deb>
  ```
  Ou
  ```
  $ dpkg -i <seu caminho para o arquivo deb>
  $ apt install -f
  ```

##

### Executando no Docker

- Espelho da imagem do Docker:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- Usando o script wrapper [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh)

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- Container temporário

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - Lembre-se de montar o diretório `auth`.

##

<details>
  <summary><h3>Dependências</h3></summary>

<b>O Zphisher</b> requer os seguintes programas para funcionar corretamente -
- `git`
- `curl`
- `php`

> Todas as dependências serão instaladas automaticamente quando você executar o **Zphisher** pela primeira vez.
</details>

<details>
  <summary><h3>Testado em</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Fluxo de trabalho ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### Me encontre em:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *Agradecimentos a todos os contribuidores*:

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