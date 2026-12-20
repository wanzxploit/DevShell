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
  <b>Verfügbar in</b>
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

Das Konzept hinter Seeker ist einfach: Genau wie wir Phishing-Seiten hosten, um Zugangsdaten zu erhalten, warum sollten wir dann nicht eine gefälschte Seite hosten, die nach Ihrem Standort fragt, wie es viele beliebte standortbasierte Websites tun? Lesen Sie mehr auf <a href="https://thewhiteh4t.github.io"> thewhiteh4t's Blog </a>. Seeker hostet eine gefälschte Website, die um die Standortberechtigung bittet, und wenn das Ziel diese erlaubt, erhalten wir:

* Längengrad
* Breitengrad
* Genauigkeit
* Höhe - Nicht immer verfügbar
* Richtung - Nur verfügbar, wenn sich der Nutzer bewegt
* Geschwindigkeit - Nur verfügbar, wenn sich der Nutzer bewegt

Zusammen mit den Standortinformationen erhalten wir auch **Geräteinformationen** ohne jegliche Berechtigungen:

* Eindeutige ID mittels Canvas Fingerprinting
* Gerätemodell - Nicht immer verfügbar
* Betriebssystem
* Plattform
* Anzahl der CPU-Kerne - Ungefähre Ergebnisse
* Menge des RAM - Ungefähre Ergebnisse
* Bildschirmauflösung
* GPU-Informationen
* Browsername und -version
* Öffentliche IP-Adresse
* Lokale IP-Adresse
* Lokaler Port

**Automatische IP-Address-Reconnaissance** wird durchgeführt, sobald die obigen Informationen empfangen wurden.

**Dieses Tool ist ein Proof of Concept und dient ausschließlich zu Bildungszwecken. Seeker zeigt, welche Daten eine bösartige Website über Sie und Ihre Geräte sammeln kann und warum Sie nicht auf zufällige Links klicken und kritische Berechtigungen wie Standort usw. erlauben sollten.**

## Wie unterscheidet sich das von IP-GeoLocation

* Andere Tools und Dienste bieten IP-Geolokalisierung an, die überhaupt NICHT genau ist und nicht den Standort des Ziels liefert, sondern die ungefähre Position des ISPs.

* Seeker nutzt die HTML-API, erhält die Standortberechtigung und erfasst dann Längen- und Breitengrad über die im Gerät vorhandene GPS-Hardware. Seeker funktioniert daher am besten mit Smartphones. Ist die GPS-Hardware nicht vorhanden, wie z. B. bei einem Laptop, fällt Seeker auf IP-Geolokalisierung zurück oder sucht nach zwischengespeicherten Koordinaten.  

* Akzeptiert ein Nutzer im Allgemeinen die Standortberechtigung, ist die Genauigkeit der empfangenen Informationen **auf etwa 30 Meter genau**

* Die Genauigkeit hängt von mehreren Faktoren ab, die Sie kontrollieren können oder auch nicht, z. B.:
  * Gerät - Funktioniert nicht auf Laptops oder Smartphones mit defektem GPS
  * Browser - Manche Browser blockieren JavaScripts
  * GPS-Kalibrierung - Ist das GPS nicht kalibriert, erhalten Sie möglicherweise ungenaue Ergebnisse, und das ist sehr häufig der Fall

## Vorlagen

Verfügbare Vorlagen : 

* NearYou
* Google Drive (Vorgeschlagen von @Akaal_no_one)
* WhatsApp (Vorgeschlagen von @Dazmed707)
* Telegram
* Zoom (Erstellt von @a7maadf)
* Google reCAPTCHA (Erstellt von @MrEgyptian)

Erstellen Sie Ihre eigene Vorlage ! 
Die Schritte zum Erstellen Ihrer eigenen Vorlage sind in diesem [How-to](./createTemplate.md) beschrieben.

Sobald Ihre Vorlage fertig ist, **vergessen Sie nicht, sie der Community über einen PR (Pull Request) vorzuschlagen**

## Getestet auf :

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

Um im Tunnel-Modus zu laufen, installieren Sie ngrok, indem Sie diesen Befehl im Terminal ausführen:
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## Verwendung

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

## Lokale Tunnel
Verwenden Sie
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
als Alternative zu ngrok

## Demo

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
