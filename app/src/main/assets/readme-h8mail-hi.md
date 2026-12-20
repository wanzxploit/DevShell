<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/releases/"><img src="https://i.postimg.cc/LXR6Jq8Y/logo-transparent.png" width="420" title="h8maillogo"></a>
</h1>

[![platforms](https://img.shields.io/badge/platforms-Windows%20%7C%20Linux%20%7C%20OSX-success.svg)](https://pypi.org/project/h8mail/) [![PyPI version](https://badge.fury.io/py/h8mail.svg)](https://badge.fury.io/py/h8mail)
[![PyPI - Python Version](https://img.shields.io/pypi/pyversions/h8mail.svg)](https://pypi.org/project/h8mail/) [![Downloads](https://pepy.tech/badge/h8mail)](https://pepy.tech/project/h8mail)    [![travis](https://img.shields.io/travis/khast3x/h8mail.svg)](https://travis-ci.org/khast3x/h8mail)   
[![Docker Pulls](https://img.shields.io/docker/pulls/kh4st3x00/h8mail.svg)](https://hub.docker.com/r/kh4st3x00/h8mail)    
**h8mail** एक ईमेल OSINT और ब्रीच हंटिंग (breach hunting) टूल है, जो [विभिन्न ब्रीच और रीकॉन (reconnaissance) सेवाओं](#apis) का उपयोग करता है, या Troy Hunt के "Collection1" और प्रसिद्ध "Breach Compilation" टोरेंट जैसे लोकल ब्रीच का उपयोग करता है।  

----


<h1 align="center">
  <a href="https://github.com/khast3x/h8mail/wiki?ref=readmebutton"><img src="https://i.postimg.cc/htg6xGmm/button.png" width="420" title="To the Wiki!"></a>
</h1>



----


## :book: विषय-सूची

- [विषय-सूची](#book-Table-of-Content)
- [विशेषताएँ](#tangerine-Features)
    - [APIs](#APIs)
- [उपयोग](#tangerine-Usage)
- [उपयोग के उदाहरण](#tangerine-Usage-examples)
- [धन्यवाद और श्रेय](#tangerine-Thanks--Credits)
- [संबंधित ओपन सोर्स प्रोजेक्ट](#tangerine-Related-open-source-projects)


----


##  :tangerine: विशेषताएँ

* :mag_right: ईमेल पैटर्न मैचिंग (reg exp), अन्य टूल्स के आउटपुट से पढ़ने के लिए उपयोगी
* :earth_africa: पेजों में ईमेल को सीधे खोजने और टारगेट करने के लिए URL पास करें
* :dizzy: लोकल सर्च के लिए लूज़ (loose) पैटर्न ("john.smith", "evilcorp")
* :package: आसान इंस्टॉलेशन। `pip` के ज़रिए उपलब्ध, केवल `requests` की ज़रूरत है
* :white_check_mark: टारगेटिंग के लिए बल्क फ़ाइल-रीडिंग
* :memo: CSV फ़ाइल या JSON में आउटपुट
* :muscle: "Breach Compilation" टोरेंट स्क्रिप्ट्स के साथ संगत
* :house: मल्टीप्रोसेसिंग का उपयोग करके लोकल पर क्लियरटेक्स्ट और कंप्रेस्ड .gz फ़ाइलें खोजें
  * :cyclone: "Collection#1" के साथ संगत
* :fire: संबंधित ईमेल प्राप्त करें
* :dragon_face: संबंधित ईमेल को चालू सर्च में जोड़कर उनका पीछा करें
* :crown: एडवांस्ड यूज़र्स के लिए प्रीमियम लुकअप सेवाओं का समर्थन
* :factory: कस्टम क्वेरी प्रीमियम APIs। username, hash, ip, domain और password आदि का समर्थन
* :books: सभी टारगेट और विधियों के लिए ब्रीच परिणामों को एक साथ समूहित करें
* :eyes: डेमोंस्ट्रेशन के लिए पासवर्ड छिपाने का विकल्प शामिल
* :rainbow: आकर्षक रंग

---

### :package: `pip3 install h8mail`

-----



####  APIs
| सेवा | कार्य | स्थिति |
|-|-|-|
| [HaveIBeenPwned(v3)](https://haveibeenpwned.com/) | ईमेल ब्रीच की संख्या | :white_check_mark: :key: |
| [HaveIBeenPwned Pastes(v3)](https://haveibeenpwned.com/Pastes) | टारगेट का उल्लेख करने वाली टेक्स्ट फ़ाइलों के URL | :white_check_mark: :key: |
| [Hunter.io](https://hunter.io/) - Public | संबंधित ईमेल की संख्या | :white_check_mark: |
| [Hunter.io](https://hunter.io/) - Service (free tier) | क्लियरटेक्स्ट संबंधित ईमेल, चेसिंग | :white_check_mark: :key: |
| [Snusbase](https://api.snusbase.com/admin/purchase) - Service | क्लियरटेक्स्ट पासवर्ड, हैश और सॉल्ट, यूज़रनेम, IP - तेज़ :zap: | :white_check_mark: :key: |
| [Leak-Lookup](https://leak-lookup.com/) - Public | सर्च करने योग्य ब्रीच परिणामों की संख्या | :white_check_mark: (:key:) |
| [Leak-Lookup](https://leak-lookup.com/) - Service | क्लियरटेक्स्ट पासवर्ड, हैश और सॉल्ट, यूज़रनेम, IP, domain | :white_check_mark: :key: |
| [Emailrep.io](https://emailrep.io/) - Service (free) | ब्रीच में आखिरी बार देखा गया, सोशल मीडिया प्रोफ़ाइल | :white_check_mark: :key: |
| [scylla.so](https://scylla.so/) - Service (free) | क्लियरटेक्स्ट पासवर्ड, हैश और सॉल्ट, यूज़रनेम, IP, domain | :construction: |
| [Dehashed.com](https://dehashed.com/) - Service | क्लियरटेक्स्ट पासवर्ड, हैश और सॉल्ट, यूज़रनेम, IP, domain | :white_check_mark: :key: |
| [IntelX.io](https://intelx.io/signup) - Service (free trial) | क्लियरटेक्स्ट पासवर्ड, हैश और सॉल्ट, यूज़रनेम, IP, domain, Bitcoin Wallets, IBAN | :white_check_mark: :key: |
| :new: [Breachdirectory.org](https://breachdirectory.org) - Service (free) | क्लियरटेक्स्ट पासवर्ड, हैश और सॉल्ट, यूज़रनेम, domain | :construction: :key: |

*:key: - API कुंजी (key) आवश्यक है*  




-----

##  :tangerine: उपयोग

```bash
usage: h8mail [-h] [-t USER_TARGETS [USER_TARGETS ...]]
              [-u USER_URLS [USER_URLS ...]] [-q USER_QUERY] [--loose]
              [-c CONFIG_FILE [CONFIG_FILE ...]] [-o OUTPUT_FILE]
              [-j OUTPUT_JSON] [-bc BC_PATH] [-sk]
              [-k CLI_APIKEYS [CLI_APIKEYS ...]]
              [-lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]]
              [-gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]] [-sf]
              [-ch [CHASE_LIMIT]] [--power-chase] [--hide] [--debug]
              [--gen-config]

Email information and password lookup tool

optional arguments:
  -h, --help            show this help message and exit
  -t USER_TARGETS [USER_TARGETS ...], --targets USER_TARGETS [USER_TARGETS ...]
                        Either string inputs or files. Supports email pattern
                        matching from input or file, filepath globing and
                        multiple arguments
  -u USER_URLS [USER_URLS ...], --url USER_URLS [USER_URLS ...]
                        Either string inputs or files. Supports URL pattern
                        matching from input or file, filepath globing and
                        multiple arguments. Parse URLs page for emails.
                        Requires http:// or https:// in URL.
  -q USER_QUERY, --custom-query USER_QUERY
                        Perform a custom query. Supports username, password,
                        ip, hash, domain. Performs an implicit "loose" search
                        when searching locally
  --loose               Allow loose search by disabling email pattern
                        recognition. Use spaces as pattern seperators
  -c CONFIG_FILE [CONFIG_FILE ...], --config CONFIG_FILE [CONFIG_FILE ...]
                        Configuration file for API keys. Accepts keys from
                        Snusbase, WeLeakInfo, Leak-Lookup, HaveIBeenPwned,
                        Emailrep, Dehashed and hunterio
  -o OUTPUT_FILE, --output OUTPUT_FILE
                        File to write CSV output
  -j OUTPUT_JSON, --json OUTPUT_JSON
                        File to write JSON output
  -bc BC_PATH, --breachcomp BC_PATH
                        Path to the breachcompilation torrent folder. Uses the
                        query.sh script included in the torrent
  -sk, --skip-defaults  Skips Scylla and HunterIO check. Ideal for local scans
  -k CLI_APIKEYS [CLI_APIKEYS ...], --apikey CLI_APIKEYS [CLI_APIKEYS ...]
                        Pass config options. Supported format: "K=V,K=V"
  -lb LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...], --local-breach LOCAL_BREACH_SRC [LOCAL_BREACH_SRC ...]
                        Local cleartext breaches to scan for targets. Uses
                        multiprocesses, one separate process per file, on
                        separate worker pool by arguments. Supports file or
                        folder as input, and filepath globing
  -gz LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...], --gzip LOCAL_GZIP_SRC [LOCAL_GZIP_SRC ...]
                        Local tar.gz (gzip) compressed breaches to scans for
                        targets. Uses multiprocesses, one separate process per
                        file. Supports file or folder as input, and filepath
                        globing. Looks for 'gz' in filename
  -sf, --single-file    If breach contains big cleartext or tar.gz files, set
                        this flag to view the progress bar. Disables
                        concurrent file searching for stability
  -ch [CHASE_LIMIT], --chase [CHASE_LIMIT]
                        Add related emails from hunter.io to ongoing target
                        list. Define number of emails per target to chase.
                        Requires hunter.io private API key if used without
                        power-chase
  --power-chase         Add related emails from ALL API services to ongoing
                        target list. Use with --chase
  --hide                Only shows the first 4 characters of found passwords
                        to output. Ideal for demonstrations
  --debug               Print request debug information
  --gen-config, -g      Generates a configuration file template in the current
                        working directory & exits. Will overwrite existing
                        h8mail_config.ini file

```

-----

## :tangerine: उपयोग के उदाहरण

###### किसी एक टारगेट के लिए क्वेरी

```bash
$ h8mail -t target@example.com
```

###### टारगेट की सूची के लिए क्वेरी, API कुंजियों के लिए कॉन्फ़िग फ़ाइल बताएँ, आउटपुट `pwned_targets.csv` में लिखें
```bash
$ h8mail -t targets.txt -c config.ini -o pwned_targets.csv
```

###### Breach Compilation की लोकल कॉपी के विरुद्ध टारगेट की सूची के लिए क्वेरी, कमांड लाइन से [Snusbase](https://snusbase.com/) के लिए API कुंजी पास करें
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -k "snusbase_token=$snusbase_token"
```

###### Breach Compilation की लोकल कॉपी के विरुद्ध API कॉल किए बिना क्वेरी
```bash
$ h8mail -t targets.txt -bc ../Downloads/BreachCompilation/ -sk
```

###### targets.txt में मिले टारगेट के लिए स्थानीय रूप से हर .gz फ़ाइल खोजें, डिफ़ॉल्ट जाँच छोड़ दें

```bash
$ h8mail -t targets.txt -gz /tmp/Collection1/ -sk
```

###### किसी क्लियरटेक्स्ट डंप में टारगेट खोजें। जाँचने के लिए अगले 10 संबंधित ईमेल टारगेट्स में जोड़ें। कुंजियाँ CLI से पढ़ें

```bash
$ h8mail -t admin@evilcorp.com -lb /tmp/4k_Combo.txt -ch 10 -k "hunterio=ABCDE123"
```
###### यूज़रनेम के लिए क्वेरी। कुंजियाँ CLI से पढ़ें

```bash
$ h8mail -t JSmith89 -q username -k "dehashed_email=user@email.com" "dehashed_key=ABCDE123"
```

###### IP के लिए क्वेरी। सभी संबंधित टारगेट का पीछा करें। कुंजियाँ CLI से पढ़ें


```bash
$ h8mail -t 42.202.0.42 -q ip -c h8mail_config_priv.ini -ch 2 --power-chase
```

###### URL कंटेंट लाएँ (CLI + फ़ाइल)। मिले सभी ईमेल को टारगेट करें


```bash
$ h8mail -u "https://pastebin.com/raw/kQ6WNKqY" "list_of_urls.txt"
```


-----

## :tangerine: धन्यवाद और श्रेय

* [Snusbase](https://snusbase.com/) डेवलपर-फ्रेंडली होने के लिए
* [kodykinzie](https://twitter.com/kodykinzie) h8mail को इंस्टॉल और उपयोग करने पर एक बेहतरीन [परिचय और वॉकथ्रू लेख](https://null-byte.wonderhowto.com/how-to/exploit-recycled-credentials-with-h8mail-break-into-user-accounts-0188600/) और [वीडियो](https://www.youtube.com/watch?v=z8G_vBBHtfA) बनाने के लिए
* [Leak-Lookup](https://leak-lookup.com/) डेवलपर-फ्रेंडली होने के लिए
* [Dehashed](https://dehashed.com/) डेवलपर-फ्रेंडली होने के लिए  
* h8mail का Pypi इंटीग्रेशन audreyr के [CookieCutter PyPackage](https://github.com/audreyr/cookiecutter-pypackage) के काम पर बहुत अधिक आधारित है
* Logo Hatchful by Shopify का उपयोग करके बनाया गया
* [Jake Creps](https://twitter.com/jakecreps) उनकी [h8mail v2 परिचय](https://jakecreps.com/2019/06/21/h8mail/) के लिए  
* [Alejandro Caceres](https://twitter.com/_hyp3ri0n) scylla.so उपलब्ध कराने के लिए। यदि आप कर सकते हैं तो उन्हें [समर्थन](https://www.buymeacoffee.com/Eiw47ImnT) देना न भूलें
* [IntelX](https://intelx.io) डेवलपर-फ्रेंडली होने के लिए
* [Breachdirectory.tk](https://breachdirectory.tk) डेवलपर-फ्रेंडली होने के लिए

:purple_heart: **h8mail इनमें मिल सकता है:**
* [BlackArch Linux](https://blackarch.org/recon.html)
* [Tsurugi DFIR VM](https://tsurugi-linux.org/)
* [CSI Linux](https://csilinux.com)  
* [Trace Labs OSINT VM](https://www.tracelabs.org/trace-labs-osint-vm/)


-----

## :tangerine: संबंधित ओपन सोर्स प्रोजेक्ट
* [WhatBreach](https://github.com/Ekultek/WhatBreach) by Ekultek
* [HashBuster](https://github.com/s0md3v/Hash-Buster) by s0md3v
* [BaseQuery](https://github.com/g666gle/BaseQuery) by g666gle
* [LeakLooker](https://github.com/woj-ciech/LeakLooker) by woj-ciech
* [buster](https://github.com/sham00n/buster) by sham00n
* [Scavenger](https://github.com/rndinfosecguy/Scavenger) by ndinfosecguy
* [pwndb](https://github.com/davidtavarez/pwndb) by davidtavarez


-----

## :tangerine: टिप्पणियाँ

* जो सेवा प्रदाता इंटीग्रेशन चाहते हैं वे मुझे `k at khast3x dot club` पर ईमेल भेज सकते हैं (PGP friendly)
* h8mail को मैं अपने खाली समय में मेंटेन करता हूँ। फ़ीडबैक और अनुभव (war stories) का स्वागत है।
* लाइसेंस BSD 3 clause है
* मेरा कोड मेरी [Keybase](https://keybase.io/ktx) PGP कुंजी से [साइन](https://help.github.com/en/articles/signing-commits) किया गया है। आप इसे इस प्रकार प्राप्त कर सकते हैं:  
```bash
# curl + gpg pro tip: import ktx's keys
curl https://keybase.io/ktx/pgp_keys.asc | gpg --import

# the Keybase app can push to gpg keychain, too
keybase pgp pull ktx
```
___

*यदि आप इस प्रोजेक्ट पर अपडेटेड रहना चाहते हैं:*


<h1 align="center">
  <a href="https://twitter.com/kh4st3x"><img src="https://i.imgur.com/S79Nimd.png" width="420" title="Twitter"></a>
</h1>
