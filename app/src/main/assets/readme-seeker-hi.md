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
  <b>उपलब्ध है</b>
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

Seeker के पीछे का विचार सरल है, जैसे हम क्रेडेंशियल प्राप्त करने के लिए फ़िशिंग पेज होस्ट करते हैं, वैसे ही क्यों न ऐसा फ़र्ज़ी पेज होस्ट किया जाए जो आपकी लोकेशन माँगे, जैसा कई लोकप्रिय लोकेशन-आधारित वेबसाइटें करती हैं। <a href="https://thewhiteh4t.github.io"> thewhiteh4t के ब्लॉग </a> पर और पढ़ें। Seeker एक फ़र्ज़ी वेबसाइट होस्ट करता है जो Location Permission माँगती है और यदि टारगेट इसकी अनुमति देता है, तो हमें मिल सकता है:

* Longitude
* Latitude
* Accuracy
* Altitude - हमेशा उपलब्ध नहीं
* Direction - केवल तब उपलब्ध जब यूज़र गतिमान हो
* Speed - केवल तब उपलब्ध जब यूज़र गतिमान हो

लोकेशन जानकारी के साथ-साथ हमें **डिवाइस जानकारी** भी मिलती है, बिना किसी अनुमति के:

* Canvas Fingerprinting द्वारा Unique ID
* Device Model - हमेशा उपलब्ध नहीं
* Operating System
* Platform
* CPU कोर की संख्या - लगभग (Approximate) परिणाम
* RAM की मात्रा - लगभग (Approximate) परिणाम
* Screen Resolution
* GPU जानकारी
* Browser का नाम और संस्करण
* Public IP Address
* Local IP Address
* Local Port

उपरोक्त जानकारी प्राप्त होने के बाद **स्वचालित IP पुनर्जाँच (Reconnaissance)** की जाती है।

**यह टूल एक Proof of Concept है और केवल शैक्षिक (Educational) उद्देश्यों के लिए है। Seeker दिखाता है कि एक दुर्भावनापूर्ण वेबसाइट आपके और आपके डिवाइसों के बारे में कौन-सा डेटा एकत्र कर सकती है, और आपको यादृच्छिक लिंक पर क्लिक क्यों नहीं करना चाहिए तथा Location जैसी महत्वपूर्ण अनुमतियाँ क्यों नहीं देनी चाहिए।**

## यह IP GeoLocation से कैसे भिन्न है

* अन्य टूल्स और सेवाएँ IP Geolocation प्रदान करती हैं जो बिल्कुल सटीक नहीं होती और टारगेट की लोकेशन नहीं देती, इसके बजाय वह ISP की अनुमानित लोकेशन होती है।

* Seeker HTML API का उपयोग करता है और Location Permission प्राप्त करता है और फिर डिवाइस में मौजूद GPS हार्डवेयर का उपयोग करके Longitude और Latitude प्राप्त करता है, इसलिए Seeker स्मार्टफ़ोन पर सबसे अच्छा काम करता है; यदि GPS हार्डवेयर मौजूद नहीं है, जैसे लैपटॉप पर, तो Seeker IP Geolocation पर फ़ॉलबैक करता है या Cached Coordinates खोजेगा।  

* सामान्यतः यदि कोई यूज़र लोकेशन अनुमति स्वीकार करता है, तो प्राप्त जानकारी की Accuracy **लगभग 30 मीटर तक सटीक** होती है

* Accuracy कई कारकों पर निर्भर करती है जिन्हें आप नियंत्रित कर सकते या नहीं भी कर सकते, जैसे:
  * Device - लैपटॉप पर या ऐसे फ़ोन पर जिनका GPS खराब है, काम नहीं करेगा
  * Browser - कुछ ब्राउज़र जावास्क्रिप्ट ब्लॉक करते हैं
  * GPS Calibration - यदि GPS कैलिब्रेट नहीं है तो आपको असटीक परिणाम मिल सकते हैं और यह बहुत आम है

## टेम्पलेट्स

उपलब्ध टेम्पलेट्स: 

* NearYou
* Google Drive (@Akaal_no_one द्वारा सुझाया गया)
* WhatsApp (@Dazmed707 द्वारा सुझाया गया)
* Telegram
* Zoom (@a7maadf द्वारा बनाया गया)
* Google reCAPTCHA (@MrEgyptian द्वारा बनाया गया)

अपना खुद का टेम्पलेट बनाएँ! 
अपना टेम्पलेट बनाने के चरण इस [how-to](./createTemplate.md) में वर्णित हैं।

एक बार जब आपका टेम्पलेट तैयार हो जाए, **PR (pull request) के माध्यम से इसे समुदाय को प्रस्तावित करना न भूलें**

## जिन पर टेस्ट किया गया:

* Kali Linux
* BlackArch Linux
* Ubuntu
* Fedora
* Kali Nethunter
* Termux
* Parrot OS
* OSX - Monterey v.12.0.1

## इंस्टॉलेशन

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

टनल मोड में चलाने के लिए, टर्मिनल में यह कमांड चलाकर ngrok इंस्टॉल करें:
```bash
brew install ngrok/ngrok/ngrok

ngrok http 8080
````

## उपयोग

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

## लोकल टनल्स
ngrok के विकल्प के रूप में उपयोग करें
```
ssh -R 80:localhost:8080 nokey@localhost.run
```

## डेमो

**YouTube**

<a href="https://odysee.com/@thewhiteh4t:2/seeker_v126_demo:e">
  <img src="https://thumbnails.odycdn.com/optimize/s:1024:768/quality:85/plain/https://thumbs.odycdn.com/5ce9ed06e0ce8a995987dba0949dbc9a.webp">
</a>
