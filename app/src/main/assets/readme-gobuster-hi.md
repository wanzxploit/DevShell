# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 परिचय

> Go में लिखा गया एक तेज़ और लचीला brute-forcing टूल

**Gobuster** Go में लिखा गया एक हाई-परफ़ॉर्मेंस डायरेक्टरी/फ़ाइल, DNS और वर्चुअल होस्ट brute-forcing टूल है। यह सुरक्षा प्रोफेशनल्स और पेनिट्रेशन टेस्टर्स के लिए तेज़, भरोसेमंद और उपयोग में आसान होने के लिए बनाया गया है।

## ✨ फ़ीचर्स

- 🚀 **हाई परफ़ॉर्मेंस**: कॉन्फ़िगर करने योग्य कंकरेंसी के साथ मल्टी-थ्रेडेड स्कैनिंग
- 🔍 **मल्टीपल मोड्स**: डायरेक्टरी, DNS, वर्चुअल होस्ट, S3, GCS, TFTP और फ़ज़िंग (fuzzing) मोड्स
- 🛡️ **सुरक्षा पर केंद्रित**: पेनिट्रेशन टेस्टिंग और सुरक्षा असेसमेंट के लिए बनाया गया
- 🐳 **Docker सपोर्ट**: Docker कंटेनर के रूप में उपलब्ध
- 🔧 **एक्सटेंसिबल**: पैटर्न-आधारित स्कैनिंग और कस्टम wordlists

## 🎯 Gobuster क्या कर सकता है?

- **वेब डायरेक्टरी/फ़ाइल एन्यूमरेशन**: वेब सर्वर पर छिपी डायरेक्टरीज़ और फ़ाइलों का पता लगाएँ
- **DNS सबडोमेन खोज**: वाइल्डकार्ड सपोर्ट के साथ सबडोमेन खोजें
- **वर्चुअल होस्ट डिटेक्शन**: टारगेट वेब सर्वर पर वर्चुअल होस्ट की पहचान करें
- **क्लाउड स्टोरेज एन्यूमरेशन**: खुले Amazon S3 और Google Cloud Storage बकेट्स खोजें
- **TFTP फ़ाइल खोज**: TFTP सर्वर पर फ़ाइलें खोजें
- **कस्टम फ़ज़िंग**: कस्टमाइज़ेबल पैरामीटर्स के साथ लचीली फ़ज़िंग

## 🚀 क्विक स्टार्ट

```bash
# Install gobuster
go install github.com/OJ/gobuster/v3@latest

# Basic directory enumeration
gobuster dir -u https://example.com -w /path/to/wordlist.txt

# DNS subdomain enumeration
gobuster dns -do example.com -w /path/to/wordlist.txt

# Virtual host discovery
gobuster vhost -u https://example.com -w /path/to/wordlist.txt

# S3 bucket enumeration
gobuster s3 -w /path/to/bucket-names.txt
```

## 📦 इंस्टॉलेशन

### क्विक इंस्टॉल (अनुशंसित)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**आवश्यकताएँ**: Go 1.24 या उससे ऊपर

### वैकल्पिक इंस्टॉलेशन तरीके

#### बाइनरी रिलीज़ का उपयोग करके

प्री-कंपाइल की गई बाइनरीज़ [releases पेज](https://github.com/OJ/gobuster/releases) से डाउनलोड करें।

#### Docker का उपयोग करके

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### सोर्स से बिल्ड करना

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### इंस्टॉलेशन ट्रबलशूटिंग

अगर आपको समस्याएँ आती हैं:

- सुनिश्चित करें कि Go वर्शन 1.24+ इंस्टॉल है: `go version`
- अपने `$GOPATH` और `$GOBIN` एनवायरनमेंट वेरिएबल जाँचें
- सत्यापित करें कि `$GOPATH/bin` आपके `$PATH` में है

## 🎯 उपयोग

Gobuster एक मोड-आधारित दृष्टिकोण अपनाता है। हर मोड किसी विशिष्ट एन्यूमरेशन टास्क के लिए बनाया गया है:

```bash
gobuster [mode] [options]
```

### मदद प्राप्त करना

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 उपलब्ध मोड्स

#### 🌐 डायरेक्टरी मोड (`dir`)

वेब सर्वर पर डायरेक्टरीज़ और फ़ाइलें एन्यूमरेट करें।

**बेसिक उपयोग:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**एडवांस्ड विकल्प:**

```bash
# With file extensions
gobuster dir -u https://example.com -w wordlist.txt -x php,html,js,txt

# With custom headers and cookies
gobuster dir -u https://example.com -w wordlist.txt -H "Authorization: Bearer token" -c "session=value"

# Show response length
gobuster dir -u https://example.com -w wordlist.txt -l

# Filter by status codes
gobuster dir -u https://example.com -w wordlist.txt -s 200,301,302
```

#### 🔍 DNS मोड (`dns`)

DNS रिज़ॉल्यूशन के ज़रिए सबडोमेन खोजें।

**बेसिक उपयोग:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**एडवांस्ड विकल्प:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 वर्चुअल होस्ट मोड (`vhost`)

वेब सर्वर पर वर्चुअल होस्ट खोजें।

**बेसिक उपयोग:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ S3 मोड (`s3`)

Amazon S3 बकेट्स एन्यूमरेट करें।

**बेसिक उपयोग:**

```bash
gobuster s3 -w bucket-names.txt
```

**डीबग आउटपुट के साथ:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ TFTP मोड (`tftp`)

TFTP सर्वर पर फ़ाइलें एन्यूमरेट करें।

**बेसिक उपयोग:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ GCS मोड (`gcs`)

Google Cloud Storage बकेट्स एन्यूमरेट करें।

**बेसिक उपयोग:**

```bash
gobuster gcs -w bucket-names.txt
```

**डीबग आउटपुट के साथ:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 फ़ज़ मोड (`fuzz`)

`FUZZ` कीवर्ड के साथ कस्टम फ़ज़िंग।

**बेसिक उपयोग:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**एडवांस्ड उदाहरण:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 सपोर्ट

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### यह टूल पसंद है? इसका समर्थन करें!

अगर आप पहले से हमारा समर्थन कर रहे हैं, तो आप बहुत बढ़िया हैं। अगर नहीं कर रहे, तो भी कोई बात नहीं! हमारा समर्थन करना चाहते हैं? [एक backer बनें](https://opencollective.com/gobuster#backer)!

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

इस प्रोजेक्ट को दान (donate) की गई सारी राशि चैरिटी को दी जाएगी। चैरिटी दान का एक पूरा लॉग, जैसे-जैसे इनकी प्रक्रिया पूरी होगी, इसी रिपॉज़िटरी में उपलब्ध कराया जाएगा।

## 💡 सामान्य उपयोग के मामले

### वेब एप्लिकेशन सुरक्षा टेस्टिंग

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### DNS रिकॉन (DNS Reconnaissance)

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### क्लाउड स्टोरेज असेसमेंट

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 ट्रबलशूटिंग

### सामान्य समस्याएँ

#### "Permission Denied" या "Access Denied"

- `-t` फ़्लैग के साथ थ्रेड काउंट घटाकर देखें
- `--delay` के साथ रिक्वेस्ट के बीच डिले जोड़ें
- `-a` फ़्लैग के साथ अलग user agent का उपयोग करें

#### "Connection Timeout"

- `--timeout` फ़्लैग के साथ टाइमआउट बढ़ाएँ
- धीमे टारगेट्स के लिए थ्रेड काउंट घटाएँ
- अपने इंटरनेट कनेक्शन की जाँच करें

#### "No Results Found"

- सत्यापित करें कि टारगेट URL एक्सेस करने योग्य है
- अलग-अलग wordlists आज़माएँ
- `-s` फ़्लैग के साथ स्टेटस कोड फ़िल्टरिंग जाँचें

### परफ़ॉर्मेंस संबंधी समस्याएँ

#### धीमी स्कैनिंग

- `-t` फ़्लैग के साथ थ्रेड काउंट बढ़ाएँ (लेकिन सावधानी रखें कि टारगेट पर बहुत ज़्यादा बोझ न डालें)
- छोटी, अधिक टारगेटेड wordlists का उपयोग करें

## 🎯 सर्वोत्तम प्रथाएँ (Best Practices)

### सुरक्षा टेस्टिंग दिशानिर्देश

1. किसी भी टारगेट का टेस्ट करने से पहले **हमेशा उचित अधिकृत अनुमति (authorization) प्राप्त करें**
2. सर्वर पर बहुत ज़्यादा बोझ डालने से बचने के लिए **कम थ्रेड काउंट से शुरुआत करें**
3. टारगेट टेक्नोलॉजी के लिए **उपयुक्त wordlists का उपयोग करें**
4. **रेट लिमिट का सम्मान करें** और ज़रूरत होने पर डिले लागू करें
5. पकड़े जाने से बचने के लिए **अपने नेटवर्क ट्रैफ़िक पर नज़र रखें**

### Wordlist चयन

- **वेब एप्लिकेशन के लिए**: टेक्नोलॉजी-विशिष्ट wordlists का उपयोग करें (PHP, ASP.NET, आदि)
- **API के लिए**: सामान्य API एंडपॉइंट्स और वर्ज़निंग पैटर्न पर ध्यान दें
- **DNS के लिए**: सामान्य पैटर्न वाली सबडोमेन-विशिष्ट wordlists का उपयोग करें
- **क्लाउड स्टोरेज के लिए**: कंपनी/ब्रांड-विशिष्ट पैटर्न का उपयोग करें

### आउटपुट प्रबंधन

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 अतिरिक्त संसाधन

### अनुशंसित Wordlists

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**हैप्पी हैकिंग! 🚀**

_याद रखें: हमेशा ज़िम्मेदारी से और उचित अधिकृत अनुमति (authorization) के साथ टेस्ट करें।_

# बदलाव (Changes)

<details>

<summary>3.8.2</summary>

## 3.8.2

- एक्सपैंडेड मोड को ठीक किया गया ताकि पूरा url फिर से दिखे

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- एक्सपैंडेड मोड में एंट्रीज़ दो बार दिखने की समस्या ठीक की गई

</details>

<details>

<summary>3.8</summary>

## 3.8

- @0xyy66 द्वारा exclude-hostname-length फ़्लैग जोड़ा गया ताकि exclude-length को डायनामिक रूप से एडजस्ट किया जा सके
- Fuzzing क्वेरी पैरामीटर्स ठीक किए गए
- precheck त्रुटियाँ आने पर निष्पादन जारी रखने के लिए `dir` मोड में `--force` फ़्लैग जोड़ा गया

</details>

<details>

<summary>3.7</summary>

## 3.7

- नई cli लाइब्रेरी का उपयोग
- नई cli लाइब्रेरी की वजह से बहुत अधिक शॉर्ट विकल्प
- अधिक उपयोगकर्ता-अनुकूल त्रुटि संदेश
- DNS मोड की सफ़ाई
- dns मोड में `show-cname` को `check-cname` में बदला गया
- `verbose` फ़्लैग हटाया गया और इसकी जगह `debug` लाया गया
- version कमांड अब अधिक जानकारी के लिए कुछ build वेरिएबल भी दिखाता है
- SHA256 HMAC उपयोग करने वाले openssl3 से बने p12s को सपोर्ट करने के लिए दूसरी pkcs12 लाइब्रेरी पर स्विच किया गया
- wordlists में कमेंट्स (# से शुरू होने वाली स्ट्रिंग्स) अब इग्नोर नहीं किए जाते
- vhost मोड में चेतावनी दी जाती है अगर --append-domain स्विच भूला गया हो
- vhost मोड में स्टेटस कोड और लंबाई को एक्सक्लूड करने की अनुमति
- cpu लिमिट्स के साथ docker में उपयोग के लिए automaxprocs जोड़ा गया
- debug सक्रिय होने पर http रिक्वेस्ट्स लॉग की जाती हैं
- fuzz मोड में Host हेडर की फ़ज़िंग की अनुमति
- आउटपुट रीडायरेक्ट होने पर प्रोग्रेस आउटपुट ऑटोमैटिकली डिसेबल हो जाता है
- `--no-progress` के साथ चलाने पर अतिरिक्त विशेष कैरेक्टर्स की समस्या ठीक की गई
- प्रॉक्सी के साथ vhost मोड और http आधारित urls का उपयोग करने पर चेतावनी दी जाती है क्योंकि यह अपेक्षा के अनुसार काम नहीं कर सकता
- http रिक्वेस्ट्स के लिए आउटगोइंग इंटरफ़ेस निर्दिष्ट करने के लिए `interface` और `local-ip` पैरामीटर जोड़े गए
- tls renegotiation के लिए सपोर्ट जोड़ा गया
- @acammack द्वारा पैटर्न्स के साथ प्रोग्रेस ठीक की गई
- @acammack द्वारा बैकअप डिस्कवरी ठीक की गई
- dns सर्वर पर tcp प्रोटोकॉल का सपोर्ट
- URL क्वेरी पैरामीटर्स के लिए सपोर्ट जोड़ा गया

</details>

<details>
<summary>3.6</summary>

## 3.6

- wordlist से x लाइनें छोड़ने के लिए Wordlist ऑफ़सेट पैरामीटर
- dir मोड में url बनाते समय डबल स्लैश की समस्या से बचाव
- `--exclude-length` पर कई मानों और रेंजेस की अनुमति
- dns brute force पर `no-fqdn` पैरामीटर, सिस्टम के सर्च डोमेन के उपयोग को डिसेबल करने के लिए। अगर आपने कुछ सर्च डोमेन कॉन्फ़िगर किए हैं तो इससे रन तेज़ होना चाहिए। [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- स्टेटस कोड और स्टेटस कोड ब्लैकलिस्ट में रेंजेस की अनुमति। उदाहरण: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- TLS1.0 और TLS1.1 सपोर्ट सक्रिय किया गया
- TFTP सर्वर पर फ़ाइलें खोजने के लिए TFTP मोड जोड़ा गया

</details>

<details>
<summary>3.3</summary>

## 3.3

- TLS क्लाइंट सर्टिफ़िकेट / mtls का सपोर्ट
- फ़ाइल से एक्सटेंशन लोड करने का सपोर्ट
- POST body, HTTP हेडर्स और basic auth की फ़ज़िंग का सपोर्ट
- हेडर नामों को कैनोनिकलाइज़ न करने का नया विकल्प

</details>

<details>
<summary>3.2</summary>

## 3.2

- go 1.19 का उपयोग
- contexts का सही तरीके से उपयोग
- wildcard फ़्लैग हटाया गया (DNS मोड को छोड़कर)
- कलर आउटपुट
- टाइमआउट पर रिट्राई
- google cloud बकेट एन्यूमरेशन
- nil reference त्रुटियाँ ठीक की गईं

</details>

<details>
<summary>3.1</summary>

## 3.1

- पब्लिक AWS S3 बकेट्स एन्यूमरेट करना
- फ़ज़िंग मोड
- HTTP मेथड निर्दिष्ट करना
- पैटर्न्स के लिए सपोर्ट जोड़ा गया। अब आप एक फ़ाइल निर्दिष्ट कर सकते हैं जिसमें पैटर्न हों जो हर शब्द पर लागू होते हैं, प्रति लाइन एक। इसमें `{GOBUSTER}` टर्म की हर घटना (occurrence) वर्तमान wordlist आइटम से बदल दी जाएगी। सावधानी से उपयोग करें क्योंकि इससे जारी की जाने वाली रिक्वेस्ट्स की संख्या बहुत बढ़ सकती है।
- शॉर्टहैंड `p` फ़्लैग जो पहले proxy को दिया गया था, अब पैटर्न फ़्लैग का उपयोग करता है

</details>

<details>
<summary>3.0</summary>

## 3.0

- नए CLI विकल्प ताकि मोड्स सख़्ती से अलग हों (`-m` अब हट गया है!)
- परफ़ॉर्मेंस ऑप्टिमाइज़ेशन और बेहतर कनेक्शन हैंडलिंग
- vhost नाम एन्यूमरेट करने की क्षमता
- कस्टम HTTP हेडर्स देने का विकल्प

</details>
