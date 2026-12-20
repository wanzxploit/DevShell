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
  <b>Disponible sur</b>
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

Le concept derrière Seeker est simple : tout comme nous hébergeons des pages de phishing pour récupérer des identifiants, pourquoi ne pas héberger une fausse page qui demande votre position, comme le font de nombreux sites web populaires basés sur la géolocalisation. En savoir plus sur <a href="https://thewhiteh4t.github.io"> le blog de thewhiteh4t </a>. Seeker héberge un faux site web qui demande l'autorisation d'accéder à la position et, si la cible l'accepte, nous pouvons obtenir :

* Longitude
* Latitude
* Précision
* Altitude - Pas toujours disponible
* Direction - Uniquement disponible si l'utilisateur est en mouvement
* Vitesse - Uniquement disponible si l'utilisateur est en mouvement

En plus des informations de position, nous obtenons également des **informations sur l'appareil** sans aucune autorisation :

* Identifiant unique via l'empreinte Canvas
* Modèle de l'appareil - Pas toujours disponible
* Système d'exploitation
* Plateforme
* Nombre de cœurs CPU - Résultats approximatifs
* Quantité de RAM - Résultats approximatifs
* Résolution d'écran
* Informations sur le GPU
* Nom et version du navigateur
* Adresse IP publique
* Adresse IP locale
* Port local

Une **reconnaissance automatique de l'adresse IP** est effectuée une fois les informations ci-dessus reçues.

**Cet outil est une preuve de concept et est destiné uniquement à des fins éducatives. Seeker montre quelles données un site web malveillant peut recueillir sur vous et vos appareils, et pourquoi vous ne devriez pas cliquer sur des liens aléatoires ni accorder d'autorisations critiques telles que la localisation.**

## En quoi est-ce différent de la géolocalisation IP

* Les autres outils et services proposent la géolocalisation IP, qui n'est PAS du tout précise et ne donne pas la position de la cible mais plutôt la position approximative du FAI.

* Seeker utilise l'API HTML, obtient l'autorisation de localisation, puis récupère la longitude et la latitude à l'aide du matériel GPS présent dans l'appareil ; ainsi, Seeker fonctionne au mieux avec les smartphones. Si le matériel GPS est absent, comme sur un ordinateur portable, Seeker se rabat sur la géolocalisation IP ou cherchera des coordonnées en cache.

* En général, si un utilisateur accepte l'autorisation de localisation, la précision des informations reçues est **d'environ 30 mètres**

* La précision dépend de plusieurs facteurs que vous contrôlez ou non, tels que :
  * L'appareil - Ne fonctionnera pas sur les ordinateurs portables ou les téléphones dont le GPS est défectueux
  * Le navigateur - Certains navigateurs bloquent les javascripts
  * L'étalonnage du GPS - Si le GPS n'est pas étalonné, vous pouvez obtenir des résultats inexacts, ce qui est très courant

## Modèles

Modèles disponibles :

* NearYou
* Google Drive (suggéré par @Akaal_no_one)
* WhatsApp (suggéré par @Dazmed707)
* Telegram
* Zoom (réalisé par @a7maadf)
* Google reCAPTCHA (réalisé par @MrEgyptian)

Créez votre propre modèle !
Les étapes pour créer votre modèle sont décrites dans ce [guide pratique](./createTemplate.md)

Une fois votre modèle prêt, **n'oubliez pas de le proposer à la communauté via une PR (pull request)**

## Testé sur :

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## Installation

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

Afin de fonctionner en mode tunnel, installez ngrok en exécutant cette commande dans le terminal :
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## Utilisation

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

## Tunnels locaux
Utilisez
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
comme alternative à ngrok

## Démo

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
