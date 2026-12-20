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
  <b>Доступен на</b>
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

Идея Seeker проста: как мы размещаем фишинговые страницы для получения учётных данных, почему бы не разместить поддельную страницу, запрашивающую ваше местоположение, как это делают многие популярные сайты, использующие геолокацию. Подробнее читайте в <a href="https://thewhiteh4t.github.io">блоге thewhiteh4t</a>. Seeker размещает поддельный сайт, который запрашивает разрешение на доступ к местоположению, и если цель разрешает его, мы можем получить:

* Долготу
* Широту
* Точность
* Высоту — доступна не всегда
* Направление — доступно, только если пользователь движется
* Скорость — доступна, только если пользователь движется

Помимо информации о местоположении мы также получаем **информацию об устройстве** без каких-либо разрешений:

* Уникальный идентификатор с помощью Canvas-фингерпринтинга
* Модель устройства — доступна не всегда
* Операционная система
* Платформа
* Количество ядер CPU — приблизительные результаты
* Объём RAM — приблизительные результаты
* Разрешение экрана
* Информация о GPU
* Название и версия браузера
* Публичный IP-адрес
* Локальный IP-адрес
* Локальный порт

После получения указанной выше информации выполняется **автоматическая разведка IP-адреса**.

**Этот инструмент является доказательством концепции и предназначен исключительно для образовательных целей. Seeker показывает, какие данные вредоносный сайт может собрать о вас и ваших устройствах, и почему не следует переходить по случайным ссылкам и предоставлять критические разрешения, такие как доступ к местоположению и т.п.**

## Чем это отличается от IP-геолокации

* Другие инструменты и сервисы предлагают IP-геолокацию, которая вовсе не точна и не даёт местоположение цели — вместо этого она показывает приблизительное местоположение провайдера (ISP).

* Seeker использует HTML API, получает разрешение на доступ к местоположению и затем считывает долготу и широту с помощью GPS-оборудования, присутствующего в устройстве, поэтому Seeker лучше всего работает со смартфонами; если GPS-оборудование отсутствует, например на ноутбуке, Seeker переключается на IP-геолокацию или будет искать кэшированные координаты.  

* Обычно, если пользователь принимает разрешение на доступ к местоположению, точность полученной информации составляет **около 30 метров**

* Точность зависит от множества факторов, которые вы можете контролировать или нет, например:
  * Устройство — не будет работать на ноутбуках или телефонах со сломанным GPS
  * Браузер — некоторые браузеры блокируют JavaScript
  * Калибровка GPS — если GPS не откалиброван, результаты могут быть неточными, и это случается очень часто

## Шаблоны

Доступные шаблоны : 

* NearYou
* Google Drive (предложен @Akaal_no_one)
* WhatsApp (предложен @Dazmed707)
* Telegram
* Zoom (создан @a7maadf)
* Google reCAPTCHA (создан @MrEgyptian)

Создайте свой собственный шаблон ! 
Шаги для создания собственного шаблона описаны в этом [руководстве](./createTemplate.md)

Когда ваш шаблон будет готов, **не забудьте предложить его сообществу через PR (pull request)**

## Протестировано на :

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## Установка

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

Чтобы запустить в режиме туннеля, установите ngrok, выполнив эту команду в терминале:
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## Использование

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

## Локальные туннели
Используйте
```
ssh -R 80:localhost:8080 nokey@localhost.run
```
в качестве альтернативы ngrok

## Демонстрация

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
