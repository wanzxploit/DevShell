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
  <b>Disponible en</b>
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

El concepto detrás de Seeker es simple: así como alojamos páginas de phishing para obtener credenciales, ¿por qué no alojar una página falsa que solicite tu ubicación como muchos sitios web populares basados en la ubicación? Lee más en el <a href="https://thewhiteh4t.github.io"> Blog de thewhiteh4t </a>. Seeker aloja un sitio web falso que solicita el Permiso de Ubicación y, si el objetivo lo permite, podemos obtener :

* Longitud
* Latitud
* Precisión
* Altitud - No siempre disponible
* Dirección - Solo disponible si el usuario está en movimiento
* Velocidad - Solo disponible si el usuario está en movimiento

Junto con la Información de Ubicación, también obtenemos **Información del Dispositivo** sin ningún permiso :

* ID único mediante Canvas Fingerprinting
* Modelo del Dispositivo - No siempre disponible
* Sistema Operativo
* Plataforma
* Número de Núcleos de CPU - Resultados Aproximados
* Cantidad de RAM - Resultados Aproximados
* Resolución de Pantalla
* Información de la GPU
* Nombre y Versión del Navegador
* Dirección IP Pública
* Dirección IP Local
* Puerto Local

**El Reconocimiento Automático de la Dirección IP** se realiza después de recibir la información anterior.

**Esta herramienta es una Prueba de Concepto y es solo con Fines Educativos; Seeker muestra qué datos puede recopilar un sitio web malicioso sobre ti y tus dispositivos, y por qué no debes hacer clic en enlaces aleatorios ni permitir permisos críticos como la Ubicación, etc.**

## En qué se Diferencia esto de la Geolocalización por IP

* Otras herramientas y servicios ofrecen Geolocalización por IP, la cual NO es precisa en absoluto y no da la ubicación del objetivo; en cambio, es la ubicación aproximada del ISP.

* Seeker usa la API de HTML y obtiene el Permiso de Ubicación y luego captura la Longitud y la Latitud usando el hardware GPS que está presente en el dispositivo, por lo que Seeker funciona mejor con Smartphones; si el hardware GPS no está presente, como en una Laptop, Seeker recurre a la Geolocalización por IP o buscará Coordenadas en Caché.  

* Generalmente, si un usuario acepta el permiso de ubicación, la Precisión de la información recibida es **precisa aproximadamente a 30 metros**

* La precisión depende de múltiples factores que puedes controlar o no, tales como :
  * Dispositivo - No funcionará en laptops o teléfonos con el GPS dañado
  * Navegador - Algunos navegadores bloquean los javascripts
  * Calibración del GPS - Si el GPS no está calibrado puedes obtener resultados inexactos, y esto es muy común

## Plantillas

Plantillas disponibles : 

* NearYou
* Google Drive (Sugerida por @Akaal_no_one)
* WhatsApp (Sugerida por @Dazmed707)
* Telegram
* Zoom (Hecha por @a7maadf)
* Google reCAPTCHA (Hecha por @MrEgyptian)

¡Crea tu propia plantilla ! 
Los pasos para crear tu plantilla se describen en este [how-to](./createTemplate.md)

Una vez que tu plantilla esté lista, **no olvides proponerla a la comunidad mediante un PR (pull request)**

## Probado en :

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## Instalación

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

Para poder ejecutar en modo túnel, instala ngrok ejecutando este comando en la terminal:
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

## Túneles Locales
Usa
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
como alternativa a ngrok

## Demo

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
