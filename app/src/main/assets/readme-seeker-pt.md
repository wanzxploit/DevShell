<p align="center"><img src="https://i.imgur.com/DIpuNTI.jpg"></p>

<p align="center">
    <a href="https://twitter.com/thewhiteh4t">
      <img src="https://img.shields.io/badge/-TWITTER-black?logo=twitter&style=for-the-badge">
    </a>
    &nbsp;
    <a href="https://twc1rcle.com/">
      <img src="https://img.shields.io/badge/-THE WHITE CIRCLE-black?logo=&style=for-the-badge">
    </a>
    &nbsp;
    <a href="https://thewhiteh4t.github.io/">
      <img src="https://img.shields.io/badge/-BLOG-black?logo=dialogflow&style=for-the-badge">
    </a>
</p>

<p align="center">
  <br>
  <b>Disponível em</b>
  <br>
  <img src="https://i.imgur.com/1wJVDV5.png">
</p>

<p>
  <a style="margin-right: 10px;" href="https://github.com/thewhiteh4t/seeker#installation">
    <img src="https://dabuttonfactory.com/button.png?t=INSTALL&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
  <a style="margin-right: 10px;" href="https://github.com/thewhiteh4t/seeker#usage">
    <img src="https://dabuttonfactory.com/button.png?t=USAGE&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
  <a href="https://github.com/thewhiteh4t/seeker#demo">
    <img src="https://dabuttonfactory.com/button.png?t=DEMO&f=Open+Sans&ts=15&tc=000&hp=25&vp=10&c=5&bgt=unicolored&bgc=00e2ff">
  </a>
</p>

O conceito por trás do Seeker é simples: assim como hospedamos páginas de phishing para obter credenciais, por que não hospedar uma página falsa que solicita a sua localização, como muitos sites populares baseados em localização fazem? Leia mais no <a href="https://thewhiteh4t.github.io"> blog do thewhiteh4t </a>. O Seeker hospeda um site falso que pede permissão de Localização e, se o alvo permitir, podemos obter:

* Longitude
* Latitude
* Precisão
* Altitude - Nem sempre disponível
* Direção - Disponível apenas se o usuário estiver em movimento
* Velocidade - Disponível apenas se o usuário estiver em movimento

Junto com as informações de localização, também obtemos **informações do dispositivo** sem nenhuma permissão:

* ID único usando Canvas Fingerprinting
* Modelo do dispositivo - Nem sempre disponível
* Sistema operacional
* Plataforma
* Número de núcleos de CPU - Resultados aproximados
* Quantidade de RAM - Resultados aproximados
* Resolução de tela
* Informações da GPU
* Nome e versão do navegador
* Endereço IP público
* Endereço IP local
* Porta local

O **reconhecimento automático de endereço IP** é realizado após o recebimento das informações acima.

**Esta ferramenta é uma Prova de Conceito e é apenas para fins educacionais. O Seeker mostra quais dados um site malicioso pode coletar sobre você e seus dispositivos e por que você não deve clicar em links aleatórios e permitir permissões críticas, como Localização, etc.**

## Como isso é diferente da GeoLocalização por IP

* Outras ferramentas e serviços oferecem geolocalização por IP, que NÃO é precisa de forma alguma e não fornece a localização do alvo; em vez disso, ela mostra a localização aproximada do ISP.

* O Seeker usa a API HTML, obtém a permissão de Localização e, em seguida, captura a Longitude e a Latitude usando o hardware de GPS presente no dispositivo, então o Seeker funciona melhor com Smartphones; se o hardware de GPS não estiver presente, como em um Notebook, o Seeker recorre à geolocalização por IP ou procura por Coordenadas em Cache.

* Em geral, se um usuário aceitar a permissão de localização, a precisão das informações recebidas será **exata a aproximadamente 30 metros**

* A precisão depende de vários fatores que você pode ou não controlar, tais como:
  * Dispositivo - Não funcionará em notebooks ou celulares com o GPS quebrado
  * Navegador - Alguns navegadores bloqueiam javascripts
  * Calibração do GPS - Se o GPS não estiver calibrado, você pode obter resultados imprecisos, e isso é muito comum

## Modelos

Modelos disponíveis :

* NearYou
* Google Drive (Sugerido por @Akaal_no_one)
* WhatsApp (Sugerido por @Dazmed707)
* Telegram
* Zoom (Feito por @a7maadf)
* Google reCAPTCHA (Feito por @MrEgyptian)

Crie o seu próprio modelo !
Os passos para você criar o seu modelo estão descritos neste [how-to](./createTemplate.md)

Quando o seu modelo estiver pronto, **não se esqueça de propô-lo à comunidade por meio de um PR (pull request)**

## Testado em :

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## Instalação

### Kali Linux / Arch Linux / Ubuntu / Fedora / Parrot OS / Termux

```bash
git clone https://github.com/thewhiteh4t/seeker.git
cd seeker/
chmod +x install.sh
./install.sh
```

### BlackArch Linux

```bash
sudo pacman -S seeker
```

### Docker

```bash
docker pull thewhiteh4t/seeker
```

### OSX
```bash
git clone https://github.com/thewhiteh4t/seeker.git
cd seeker/
python3 seeker.py
````

Para executar em modo túnel, instale o ngrok executando este comando no terminal:
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## Uso

```bash
python3 seeker.py -h

usage: seeker.py [-h] [-k KML] [-p PORT] [-u] [-v] [-t TEMPLATE] [-d] [--telegram token:chatId] [--webhook WEBHOOK]

options:
  -h, --help                            show this help message and exit
  -k KML, --kml KML                     KML filename
  -p PORT, --port PORT                  Web server port [ Default : 8080 ]
  -u, --update                          Check for updates
  -v, --version                         Prints version
  -t TEMPLATE, --template TEMPLATE      Auto choose the template with the given index
  -d, --debugHTTP                       Disable auto http --> https redirection for testing purposes 
                                        (only works for the templates having index_temp.html file)
  --telegram                            Send info to a telegram bot, provide telegram token and chat to use
                                        format = token:chatId separated by a colon
  --webhook                             Send events to a webhook endpoint to be processed
                                        Note : endpoint must be unauthenticated and accept POST request

#########################
# Environment Variables #
#########################

Some of the options above can also be enabled via environment variables, to ease deployment.
Other parameters can be provided via environment variables to avoid interactive mode.

Variables:
  DEBUG_HTTP            Same as -d, --debugHTTP
  PORT                  Same as -p, --port
  TEMPLATE              Same as -t, --template
  TITLE                 Provide the group title or the page title
  REDIRECT              Provide the URL to redirect the user to, after the job is done
  IMAGE                 Provide the image to use, can either be remote (http or https) or local
                        Note : Remote image will be downloaded locally during the startup
  DESC                  Provide the description of the item (group or webpage depending on the template)
  SITENAME              Provide the name of the website
  DISPLAY_URL           Provide the URL to display on the page
  MEM_NUM               Provide the number of group membres (Telegram so far)
  ONLINE_NUM            Provide the number of the group online members (Telegram so far)
  TELEGRAM              Provide telegram token and chat to use to send info to a telegram bot
                        format = token:chatId separated by a colon
  WEBHOOK               Provide the webhook url to forward the events to 
                        Note : endpoint should be unauthenticated and accept POST method
                        

##################
# Usage Examples #
##################

# Step 1 : In first terminal
$ python3 seeker.py

# Step 2 : In second terminal start a tunnel service such as ngrok
$ ./ngrok http 8080

###########
# Options #
###########

# Ouput KML File for Google Earth
$ python3 seeker.py -k <filename>

# Use Custom Port
$ python3 seeker.py -p 1337
$ ./ngrok http 1337

# Pre-select a specific template
$ python3 seeker.py -t 1

################
# Docker Usage #
################

# Step 1
$ docker network create ngroknet

# Step 2
$ docker run --rm -it --net ngroknet --name seeker thewhiteh4t/seeker

# Step 3
$ docker run --rm -it --net ngroknet --name ngrok wernight/ngrok ngrok http seeker:8080
```

## Túneis locais
Use
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
como alternativa ao ngrok

## Demonstração

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>