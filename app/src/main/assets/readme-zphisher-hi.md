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

<p align="center"><b>शुरुआती लोगों के लिए अनुकूल, 30+ टेम्पलेट्स वाला स्वचालित फ़िशिंग टूल।</b></p>

##

<h3><p align="center">अस्वीकरण (Disclaimer)</p></h3>

<i><b>Zphisher</b> से जुड़ी कोई भी कार्रवाई या गतिविधि पूरी तरह आपकी अपनी ज़िम्मेदारी है। इस टूलकिट के दुरुपयोग के परिणामस्वरूप संबंधित व्यक्तियों पर <b>आपराधिक आरोप</b> लगाए जा सकते हैं। यदि कोई व्यक्ति इस टूलकिट का दुरुपयोग करके कानून तोड़ता है और उस पर आपराधिक आरोप लगाए जाते हैं, तो उस स्थिति में <b>योगदानकर्ताओं को कोई ज़िम्मेदार नहीं ठहराया जाएगा</b>।

<b>इस टूलकिट में ऐसी सामग्री शामिल है जो सोशल मीडिया के लिए संभावित रूप से हानिकारक या ख़तरनाक हो सकती है</b>। इसे ग़लत तरीके से एक्सेस करने, उपयोग करने या किसी भी अन्य ग़लत तरीके से इस्तेमाल करने से पहले अपने राज्य/देश के कानूनों को देखें।

<b>यह टूल केवल शैक्षिक (educational) उद्देश्यों के लिए बनाया गया है</b>। यहाँ मौजूद किसी भी चीज़ से कानून तोड़ने की कोशिश न करें। <b>अगर आपका यही इरादा है, तो यहाँ से चले जाएँ</b>!

यह केवल यह दिखाता है कि "फ़िशिंग कैसे काम करती है"। <b>किसी और के सोशल मीडिया तक अनधिकृत पहुँच पाने के लिए इस जानकारी का दुरुपयोग न करें</b>। हालाँकि, आप इसे अपने स्वयं के जोखिम (risk) पर आज़मा सकते हैं।</i>

##

### विशेषताएँ (Features)

- नवीनतम और अपडेट किए गए लॉगिन पेज।
- शुरुआती लोगों के लिए अनुकूल
- कई टनलिंग विकल्प
  - Localhost
  - Cloudflared
  - LocalXpose
- Mask URL समर्थन
- Docker समर्थन

##

### इंस्टॉलेशन

- बस, इस रिपॉज़िटरी को क्लोन करें -
  ```
  git clone --depth=1 https://github.com/htr-tech/zphisher.git
  ```

- अब क्लोन किए गए डायरेक्टरी में जाएँ और `zphisher.sh` चलाएँ -
  ```
  $ cd zphisher
  $ bash zphisher.sh
  ```

- पहली बार लॉन्च करने पर, यह डिपेंडेंसीज़ इंस्टॉल कर लेगा और बस। ***Zphisher*** इंस्टॉल हो गया।

##

### इंस्टॉलेशन (Termux)
आप tur-repo का उपयोग करके Termux में zphisher आसानी से इंस्टॉल कर सकते हैं
```
$ pkg install tur-repo
$ pkg install zphisher
$ zphisher
```
### एक नोट :
***Termux हैकिंग को हतोत्साहित करता है*** .. इसलिए किसी भी termux डिस्कशन ग्रुप में *zphisher* से संबंधित किसी भी चीज़ पर चर्चा कभी न करें। अधिक जानकारी के लिए देखें : [wiki](https://wiki.termux.com/wiki/Hacking)

##

<p align="left">
  <a href="https://shell.cloud.google.com/cloudshell/open?cloudshell_git_repo=https://github.com/htr-tech/zphisher.git&tutorial=README.md" target="_blank"><img src="https://gstatic.com/cloudssh/images/open-btn.svg"></a>
</p>

##

### ".deb" फ़ाइल के माध्यम से इंस्टॉलेशन

- [**Latest Release**](https://github.com/htr-tech/zphisher/releases/latest) से `.deb` फ़ाइलें डाउनलोड करें
- यदि आप ***termux*** का उपयोग कर रहे हैं तो `*_termux.deb` डाउनलोड करें

- `.deb` फ़ाइल को निष्पादित करके इंस्टॉल करें
  ```
  apt install <your path to deb file>
  ```
  या
  ```
  $ dpkg -i <your path to deb file>
  $ apt install -f
  ```

##

### Docker पर चलाएँ

- Docker Image Mirror:
  - **DockerHub** :
    ```
    docker pull htrtech/zphisher
    ```
  - **GHCR** :
    ```
    docker pull ghcr.io/htr-tech/zphisher:latest
    ```

- रैपर स्क्रिप्ट [**run-docker.sh**](https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh) का उपयोग करके

  ```
  $ curl -LO https://raw.githubusercontent.com/htr-tech/zphisher/master/run-docker.sh
  $ bash run-docker.sh
  ```
- अस्थायी (Temporary) कंटेनर

  ```
  docker run --rm -ti htrtech/zphisher
  ```
  - `auth` डायरेक्टरी को माउंट करना न भूलें।

##

<details>
  <summary><h3>डिपेंडेंसीज़ (Dependencies)</h3></summary>

<b>Zphisher</b> को ठीक से चलने के लिए निम्नलिखित प्रोग्रामों की आवश्यकता होती है -
- `git`
- `curl`
- `php`

> जब आप **Zphisher** को पहली बार चलाएँगे तो सभी डिपेंडेंसीज़ अपने आप इंस्टॉल हो जाएँगी।
</details>

<details>
  <summary><h3>जिन पर टेस्ट किया गया</h3></summary>

- **Ubuntu**
- **Debian**
- **Arch**
- **Manjaro**
- **Fedora**
- **Termux**
</details>

##

<h3 align="center"><i>:: Workflow ::</i></h3>
<p align="center">
<img src=".github/misc/workflow.gif"/>
</p>

##

### मुझे यहाँ खोजें:
<p align="left">
  <a href="https://tahmidrayat.is-a.dev" target="_blank"><img src="https://img.shields.io/badge/Socials-grey?style=for-the-badge&logo=linktree"></a>
  <a href="https://github.com/htr-tech" target="_blank"><img src="https://img.shields.io/badge/Github-blue?style=for-the-badge&logo=github"></a>
</p>


### *सभी योगदानकर्ताओं का धन्यवाद*:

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