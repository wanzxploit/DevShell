
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       कई मॉड्यूल David (dot) Maciejak @ gmail (dot) com द्वारा लिखे गए हैं
                 BFG कोड Jan Dlabal <dlabaljan@gmail.com> द्वारा

   		    AGPLv3 के अंतर्गत लाइसेंस प्राप्त (LICENSE फ़ाइल देखें)

           कृपया इसका उपयोग सैन्य या गुप्तचर संस्थाओं में, या
                          अवैध उद्देश्यों के लिए न करें।
      (यह लेखक की इच्छा है और यह बाध्यकारी नहीं है। वैसे भी इन संस्थाओं
       में काम करने वाले बहुत से लोग कानून और नैतिकता की परवाह नहीं करते।
            अगर आप इसे नज़रअंदाज़ करते हैं, तो आप "अच्छों" में से नहीं हैं।)

           नोट: नहीं, यह एक markdown दस्तावेज़ बनाने के लिए नहीं है! old school!


GitHub पर उपलब्ध सबसे नए स्टेट में Hydra को Docker के ज़रिए सीधे डाउनलोड किया जा सकता है:
```
docker pull vanhauser/hydra
```


परिचय (INTRODUCTION)
------------
हर पासवर्ड सुरक्षा अध्ययन यही दिखाता है कि सबसे बड़े सुरक्षा छिद्रों (security holes) में नंबर एक पासवर्ड ही होते हैं।
यह टूल एक proof-of-concept कोड है, जो शोधकर्ताओं और सुरक्षा कंसल्टेंट्स को यह दिखाने का
मौका देता है कि किसी सिस्टम तक रिमोट से अनधिकृत (unauthorized) एक्सेस हासिल करना कितना आसान हो सकता है।

यह टूल केवल वैध (LEGAL) उद्देश्यों के लिए है!

बाज़ार में पहले से कई लॉगिन हैकर टूल मौजूद हैं; हालाँकि, उनमें से कोई भी अटैक के लिए
एक से अधिक प्रोटोकॉल को सपोर्ट नहीं करता या parallelized
connects को सपोर्ट नहीं करता।

इसे Linux, Windows/Cygwin, Solaris,
FreeBSD/OpenBSD, QNX (Blackberry 10), और MacOS पर बिना त्रुटि के कंपाइल होने के लिए टेस्ट किया गया है।

वर्तमान में, यह टूल निम्नलिखित प्रोटोकॉल को सपोर्ट करता है:
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 और v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC और XMPP.

हालाँकि, नई सर्विसेज़ के लिए मॉड्यूल इंजन बहुत आसान है, इसलिए इसमें
ज़्यादा समय नहीं लगेगा कि इससे भी अधिक सर्विसेज़ सपोर्ट हो जाएँ।
मॉड्यूल लिखने, बेहतर बनाने या ठीक करने में आपकी मदद की बहुत सराहना की जाएगी!! :-)



कहाँ से प्राप्त करें (WHERE TO GET)
------------
Hydra का नवीनतम रिलीज़/प्रोडक्शन वर्शन आपको हमेशा इसके प्रोजेक्ट पेज
https://github.com/vanhauser-thc/thc-hydra/releases पर मिल जाएगा।
अगर आप वर्तमान डेवलपमेंट स्टेट में रुचि रखते हैं, तो सार्वजनिक डेवलपमेंट
रिपॉज़िटरी GitHub पर है:
  svn co https://github.com/vanhauser-thc/thc-hydra
 या
  git clone https://github.com/vanhauser-thc/thc-hydra
डेवलपमेंट वर्शन का उपयोग अपने जोखिम पर करें। इसमें नए फ़ीचर्स और
नए बग भी होते हैं। चीज़ें काम नहीं भी कर सकती हैं!

वैकल्पिक रूप से (और आसान तरीके से), आप इसे Docker कंटेनर के रूप में पुल (pull) कर सकते हैं:
```
docker pull vanhauser/hydra
```


कैसे कंपाइल करें (HOW TO COMPILE)
--------------
Hydra को कॉन्फ़िगर करने, कंपाइल करने और इंस्टॉल करने के लिए बस यह टाइप करें:

```
./configure
make
make install
```

अगर आप SSH मॉड्यूल चाहते हैं, तो आपको अपने सिस्टम पर libssh (libssh2 नहीं!)
सेट अप करना होगा; इसे https://www.libssh.org से प्राप्त करें। ssh v1 सपोर्ट के लिए आपको
cmake कमांड लाइन में "-DWITH_SSH1=On" विकल्प भी जोड़ना होगा।
महत्वपूर्ण: अगर आप macOS पर कंपाइल कर रहे हैं, तो आपको यह ज़रूर करना है - libssh को Homebrew के ज़रिए इंस्टॉल न करें।

अगर आप Ubuntu/Debian का उपयोग करते हैं, तो नीचे दिया गया कमांड कुछ वैकल्पिक मॉड्यूल्स
के लिए ज़रूरी सहायक लाइब्रेरीज़ इंस्टॉल करेगा (ध्यान रखें कि कुछ आपके डिस्ट्रिब्यूशन पर उपलब्ध नहीं हो सकते):

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

इससे Oracle,
SAP R/3, NCP, और Apple filing protocol को छोड़कर सभी वैकल्पिक मॉड्यूल्स और फ़ीचर्स सक्रिय हो जाते हैं — इन्हें आपको वेंडर की वेबसाइटों से
डाउनलोड और इंस्टॉल करना होगा।

अन्य सभी Linux डेरिवेटिव्स और BSD-आधारित सिस्टम के लिए, सिस्टम के
सॉफ़्टवेयर इंस्टॉलर का उपयोग करें और ऊपर दिए गए कमांड की तरह समान नामों वाली लाइब्रेरीज़ खोजें। अन्य सभी मामलों में, आपको सभी सोर्स लाइब्रेरीज़
डाउनलोड करके उन्हें मैन्युअल रूप से कंपाइल करना होगा।



सपोर्टेड प्लेटफ़ॉर्म (SUPPORTED PLATFORMS)
-------------------
- सभी UNIX प्लेटफ़ॉर्म (Linux, *BSD, Solaris, आदि)
- MacOS (मूल रूप से एक BSD क्लोन)
- Cygwin के साथ Windows (IPv4 और IPv6 दोनों)
- Linux, MacOS, या QNX आधारित मोबाइल सिस्टम (जैसे Android, iPhone, Blackberry 10, Zaurus, iPaq)



कैसे उपयोग करें (HOW TO USE)
----------
अगर आप बस `hydra` एंटर करते हैं, तो आपको उपलब्ध महत्वपूर्ण
विकल्पों का एक छोटा सारांश दिखाई देगा।
सभी उपलब्ध कमांड लाइन विकल्प देखने के लिए `./hydra -h` टाइप करें।

ध्यान रखें कि कोई लॉगिन/पासवर्ड फ़ाइल इसमें शामिल नहीं है। आप इन्हें स्वयं बनाएँ।
हालाँकि, एक डिफ़ॉल्ट पासवर्ड लिस्ट मौजूद है; लिस्ट बनाने के लिए "dpl4hydra.sh" का उपयोग करें।

Linux उपयोगकर्ताओं के लिए एक GTK GUI उपलब्ध है; `./xhydra` आज़माएँ

कमांड लाइन उपयोग के लिए सिंटैक्स इस प्रकार है:
 एक टारगेट या नेटवर्क पर अटैक करने के लिए, आप नए "://" स्टाइल का उपयोग कर सकते हैं:
  hydra [some command line options] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 पुराने मोड का उपयोग भी इनके लिए किया जा सकता है, और अतिरिक्त रूप से, अगर आप
 टारगेट्स को किसी टेक्स्ट फ़ाइल से निर्दिष्ट करना चाहते हैं, तो आपको यही उपयोग करना *होगा*:

```
hydra [some command line options] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

कमांड लाइन विकल्पों के ज़रिए, आप निर्दिष्ट करते हैं कि कौन से लॉगिन आज़माने हैं, कौन से पासवर्ड,
SSL का उपयोग करना है या नहीं, अटैक के लिए कितने parallel tasks उपयोग करने हैं, आदि।

PROTOCOL वह प्रोटोकॉल है जिसका उपयोग आप अटैक के लिए करना चाहते हैं, जैसे ftp, SMTP,
http-get या अन्य बहुत से उपलब्ध हैं।
TARGET वह टारगेट है जिस पर आप अटैक करना चाहते हैं।
MODULE-OPTIONS वैकल्पिक मान हैं जो प्रत्येक PROTOCOL मॉड्यूल के लिए विशेष होते हैं।

सबसे पहले (FIRST) - अपना टारगेट चुनें
 जिस टारगेट पर आप अटैक करना चाहते हैं, उसे निर्दिष्ट करने के तीन विकल्प आपके पास हैं:
 1. कमांड लाइन पर एक सिंगल टारगेट: बस IP या DNS एड्रेस डालें
 2. कमांड लाइन पर एक नेटवर्क रेंज: "192.168.0.0/24" जैसी CIDR स्पेसिफिकेशन
 3. टेक्स्ट फ़ाइल में होस्ट्स की एक लिस्ट: प्रति एंट्री एक लाइन (नीचे देखें)

दूसरा (SECOND) - अपना प्रोटोकॉल चुनें
 telnet से बचने की कोशिश करें, क्योंकि सही या गलत लॉगिन प्रयास का पता लगाने में यह अविश्वसनीय है।
 पोर्ट स्कैन (port scan) करके देखें कि टारगेट पर कौन से प्रोटोकॉल सक्रिय हैं।

तीसरा (THIRD) - जाँचें कि मॉड्यूल में वैकल्पिक पैरामीटर्स हैं या नहीं
 hydra -U PROTOCOL
 जैसे hydra -U smtp

चौथा (FOURTH) - डेस्टिनेशन पोर्ट
 यह वैकल्पिक है; अगर कोई पोर्ट दिया नहीं गया है, तो
 PROTOCOL का डिफ़ॉल्ट कॉमन पोर्ट उपयोग होता है।
 अगर आप SSL का उपयोग निर्दिष्ट करते हैं ("-S" विकल्प), तो डिफ़ॉल्ट रूप से SSL का कॉमन पोर्ट उपयोग होता है।


अगर आप "://" नोटेशन का उपयोग करते हैं, तो IPv6 एड्रेस या CIDR ("192.168.0.0/24") नोटेशन से अटैक करने के लिए
आपको "[" "]" ब्रैकेट्स का उपयोग करना होगा:
  hydra [some command line options] ftp://[192.168.0.0/24]/
  hydra [some command line options] -6 smtps://[2001:db8::1]/NTLM

ध्यान रखें कि Hydra जो कुछ भी करता है, वह IPv4 के लिए ही होता है!
अगर आप IPv6 एड्रेस पर अटैक करना चाहते हैं, तो आपको "-6" कमांड लाइन विकल्प जोड़ना होगा।
तब सभी अटैक केवल IPv6 के लिए होंगे!

अगर आप अपने टारगेट्स किसी टेक्स्ट फ़ाइल के ज़रिए देना चाहते हैं, तो आप ://
नोटेशन का उपयोग नहीं कर सकते, बल्कि पुराने स्टाइल का उपयोग करें और बस प्रोटोकॉल (और मॉड्यूल विकल्प) दें:
  hydra [some command line options] -M targets.txt ftp
आप फ़ाइल में किसी टारगेट एंट्री के बाद ":<port>" जोड़कर
प्रत्येक टारगेट एंट्री के लिए पोर्ट भी दे सकते हैं, जैसे:

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

ध्यान रखें कि अगर आप IPv6 टारगेट्स पर अटैक करना चाहते हैं, तो आपको -6 विकल्प देना होगा
और फ़ाइल में IPv6 एड्रेस को ब्रैकेट्स में रखना *ज़रूरी* है(!), जैसे:

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

लॉगिन और पासवर्ड (LOGINS AND PASSWORDS)
--------------------
लॉगिन और पासवर्ड के साथ अटैक करने के लिए आपके पास बहुत सारे विकल्प हैं।
-l का उपयोग लॉगिन के लिए और -p का उपयोग पासवर्ड के लिए करके, आप Hydra को बताते हैं कि यही एकमात्र
लॉगिन और/या पासवर्ड है जिसे आज़माना है।
-L का उपयोग लॉगिन्स के लिए और -P का उपयोग पासवर्ड्स के लिए करके, आप एंट्रीज़ वाली टेक्स्ट फ़ाइलें देते हैं।
जैसे:

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

अतिरिक्त रूप से, आप "-e" विकल्प के ज़रिए लॉगिन के आधार पर पासवर्ड आज़मा सकते हैं।
"-e" विकल्प के तीन पैरामीटर हैं:

```
s - लॉगिन को ही पासवर्ड के रूप में आज़माएँ
n - खाली पासवर्ड आज़माएँ
r - लॉगिन को उल्टा (reverse) करके पासवर्ड के रूप में आज़माएँ
```

अगर आप चाहें, जैसे कि "लॉगिन को पासवर्ड के रूप में आज़माएँ" और "खाली पासवर्ड" दोनों, तो
कमांड लाइन पर "-e sn" निर्दिष्ट करें।

लेकिन -p/-P के अलावा पासवर्ड आज़माने के दो और मोड भी हैं:
आप एक टेक्स्ट फ़ाइल का उपयोग कर सकते हैं जिसमें लॉगिन और पासवर्ड की जोड़ी कोलन (:) से अलग हो, जैसे:

```
admin:password
test:test
foo:bar
```

यह एक सामान्य डिफ़ॉल्ट अकाउंट स्टाइल की लिस्टिंग है, जो Hydra के साथ दी गई dpl4hydra.sh डिफ़ॉल्ट अकाउंट फ़ाइल जनरेटर से भी बनाई जाती है।
आप ऐसी टेक्स्ट फ़ाइल का उपयोग -C विकल्प के साथ करते हैं - ध्यान दें कि इस मोड में आप
-l/-L/-p/-P विकल्पों का उपयोग नहीं कर सकते (हालाँकि -e nsr कर सकते हैं)।
उदाहरण:

```
hydra -C default_accounts.txt ftp://localhost/
```

और अंत में, -x विकल्प के साथ एक brute-force मोड है (जिसे आप
-p/-P/-C के साथ उपयोग नहीं कर सकते):

```
-x minimum_length:maximum_length:charset
```

charset की परिभाषा है: `a` छोटे अक्षरों (lowercase letters) के लिए, `A` बड़े अक्षरों (uppercase letters) के लिए,
`1` संख्याओं के लिए, और इनके अलावा किसी भी अन्य चीज़ के लिए आप जो देते हैं वही उसका वास्तविक रूप (real representation) है।
उदाहरण:

```
-x 1:3:a लंबाई 1 से 3 तक के पासवर्ड जनरेट करें, सभी lowercase अक्षरों के साथ
-x 2:5:/ लंबाई 2 से 5 तक के पासवर्ड जनरेट करें, केवल स्लैश (slashes) वाले
-x 5:8:A1 लंबाई 5 से 8 तक के पासवर्ड जनरेट करें, uppercase और संख्याओं के साथ
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v लंबाई 3 के पासवर्ड जनरेट करें, सभी 95 कैरेक्टर्स के साथ, और verbose मोड में।
```

उदाहरण:

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

मॉड्यूल्स के लिए विशेष विकल्प (SPECIAL OPTIONS FOR MODULES)
---------------------------
तीसरे कमांड लाइन पैरामीटर (TARGET SERVICE OPTIONAL) या -m
कमांड लाइन विकल्प के ज़रिए, आप किसी मॉड्यूल को एक विकल्प पास कर सकते हैं।
बहुत से मॉड्यूल इसका उपयोग करते हैं; कुछ को इसकी ज़रूरत भी होती है!

किसी मॉड्यूल का विशेष विकल्प देखने के लिए, टाइप करें:

  hydra -U <module>

जैसे

  ./hydra -U http-post-form

विशेष विकल्प -m पैरामीटर के ज़रिए, तीसरे कमांड लाइन
विकल्प के रूप में, या service://target/option फ़ॉर्मैट में पास किए जा सकते हैं।

उदाहरण (ये सभी समान हैं):

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

बाधित/क्रैश हुए सेशन को पुनर्स्थापित करना (RESTORING AN ABORTED/CRASHED SESSION)
------------------------------------
जब Hydra को Control-C से बाधित (abort) किया जाता है, किल किया जाता है, या वह क्रैश हो जाता है, तो यह एक
"hydra.restore" फ़ाइल छोड़ जाता है, जिसमें सेशन को पुनर्स्थापित (restore) करने की सारी ज़रूरी जानकारी होती है। यह सेशन फ़ाइल हर 5 मिनट में लिखी जाती है।
नोट: hydra.restore फ़ाइल को किसी दूसरे प्लेटफ़ॉर्म पर कॉपी नहीं किया जा सकता (जैसे
little endian से big endian, या Solaris से AIX)

प्रॉक्सी के ज़रिए स्कैन/क्रैक कैसे करें (HOW TO SCAN/CRACK OVER A PROXY)
------------------------------
एनवायरनमेंट वेरिएबल HYDRA_PROXY_HTTP वेब प्रॉक्सी को परिभाषित करता है (यह
केवल HTTP सर्विसेज़ के लिए काम करता है!)।
निम्नलिखित सिंटैक्स वैध है:

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

आखिरी उदाहरण एक टेक्स्ट फ़ाइल है जिसमें 64 तक प्रॉक्सी होती हैं (उसी
फ़ॉर्मैट परिभाषा में जैसा अन्य उदाहरणों में है)।

अन्य सभी सर्विसेज़ के लिए, स्कैन/क्रैक के लिए HYDRA_PROXY वेरिएबल का उपयोग करें।
यह उसी सिंटैक्स का उपयोग करता है। जैसे:

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

उदाहरण के लिए:

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

अतिरिक्त संकेत (ADDITIONAL HINTS)
----------------
* अपनी पासवर्ड फ़ाइलों को संभावना (likelihood) के आधार पर सॉर्ट करें और -u विकल्प का उपयोग करके
  पासवर्ड बहुत तेज़ी से खोजें!
* अपनी डिक्शनरी फ़ाइलों को uniq करें! इससे आपका बहुत समय बच सकता है :-)
    cat words.txt | sort | uniq > dictionary.txt
* अगर आप जानते हैं कि टारगेट कोई पासवर्ड पॉलिसी लागू कर रहा है (उपयोगकर्ताओं को केवल
  न्यूनतम 6 अक्षरों की लंबाई वाला पासवर्ड चुनने की अनुमति, जिसमें कम से कम एक
  अक्षर और एक संख्या हो, आदि), तो hydra पैकेज के साथ आने वाले pw-inspector टूल का उपयोग करें ताकि पासवर्ड लिस्ट को छोटा किया जा सके:
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


परिणामों का आउटपुट (RESULTS OUTPUT)
--------------

परिणाम अन्य जानकारी के साथ stdio पर आउटपुट किए जाते हैं। -o
कमांड लाइन विकल्प के ज़रिए, परिणामों को एक फ़ाइल में भी लिखा जा सकता है। -b का उपयोग करके,
आउटपुट का फ़ॉर्मैट निर्दिष्ट किया जा सकता है। वर्तमान में, ये सपोर्टेड हैं:

* `text`   - प्लेन टेक्स्ट फ़ॉर्मैट
* `jsonv1` - स्कीमा के वर्शन 1.x का उपयोग करते हुए JSON डेटा (नीचे परिभाषित)।
* `json`   - स्कीमा के नवीनतम वर्शन का उपयोग करते हुए JSON डेटा; वर्तमान में,
             केवल वर्शन 1 है।

अगर JSON आउटपुट का उपयोग किया जा रहा है, तो Hydra को बूट करने में गंभीर त्रुटियाँ होने पर
परिणाम फ़ाइल वैध JSON नहीं हो सकती।


JSON Schema
-----------
यहाँ JSON आउटपुट का एक उदाहरण दिया गया है। कुछ फ़ील्ड्स पर टिप्पणियाँ:

* `errormessages` - शून्य या अधिक स्ट्रिंग्स की एक ऐरे (array), जो सामान्यतः Hydra के चलने के अंत में
   stderr पर प्रिंट होती हैं। यह टेक्स्ट बहुत फ्री-फ़ॉर्म (free-form) होता है।
* `success` - यह बताता है कि Hydra बिना त्रुटि के सही ढंग से चला या नहीं (**यह नहीं** कि
   पासवर्ड पाए गए या नहीं)। यह पैरामीटर पूर्ण होने के आधार पर JSON मान `true`
   या `false` होता है।
* `quantityfound` - कितने username+password कॉम्बिनेशन पाए गए।
* `jsonoutputversion` - स्कीमा का वर्शन, 1.00, 1.01, 1.11, 2.00,
   2.03, आदि। Hydra वर्शन के दूसरे टपल (tuple) को हमेशा दो अंकों का बनाएगा ताकि
   डाउनस्ट्रीम प्रोसेसरों के लिए आसानी रहे (v1.1 बनाम v1.10 की तुलना में)। माइनर-स्तर के वर्शन वृद्धिकारी (additive) होते हैं, इसलिए 1.02 में वर्शन 1.00 से अधिक
   फ़ील्ड्स होंगे और यह बैकवर्ड कंपैटिबल होगा। वर्शन 2.x वर्शन 1.x के आउटपुट से कुछ
   तोड़ देगा (break करेगा)।

वर्शन 1.00 उदाहरण:
```
{
    "errormessages": [
        "[ERROR] Error Message of Something",
        "[ERROR] Another Message",
        "These are very free form"
    ],
    "generator": {
        "built": "2021-03-01 14:44:22",
        "commandline": "hydra -b jsonv1 -o results.json ... ...",
        "jsonoutputversion": "1.00",
        "server": "127.0.0.1",
        "service": "http-post-form",
        "software": "Hydra",
        "version": "v8.5"
    },
    "quantityfound": 2,
    "results": [
        {
            "host": "127.0.0.1",
            "login": "bill@example.com",
            "password": "bill",
            "port": 9999,
            "service": "http-post-form"
        },
        {
            "host": "127.0.0.1",
            "login": "joe@example.com",
            "password": "joe",
            "port": 9999,
            "service": "http-post-form"
        }
    ],
    "success": false
}
```


गति (SPEED)
-----
parallelizing फ़ीचर के ज़रिए, यह पासवर्ड क्रैकर टूल बहुत तेज़ हो
सकता है; हालाँकि, यह प्रोटोकॉल पर निर्भर करता है। सबसे तेज़ सामान्यतः POP3
और FTP हैं।
चीज़ों को तेज़ करने के लिए task विकल्प (-t) के साथ प्रयोग करें! जितना अधिक - उतना
तेज़ ;-) (लेकिन बहुत अधिक होने पर - यह सर्विस को अक्षम (disable) कर देता है)



सांख्यिकी (STATISTICS)
----------
localhost पर SuSE Linux 7.2 के खिलाफ, 295 एंट्रीज़ वाली "-C FILE" के साथ
चलाया गया (294 प्रयास अवैध लॉगिन, 1 वैध)। हर टेस्ट तीन बार चलाया गया
(केवल "1 task" के लिए एक बार), और औसत नोट किया गया।

```
			P A R A L L E L    T A S K S
SERVICE	1	4	8	16	32	50	64	100	128
------- --------------------------------------------------------------------
telnet	23:20	5:58	2:58	1:34	1:05	0:33	0:45*	0:25*	0:55*
ftp	45:54	11:51	5:54	3:06	1:25	0:58	0:46	0:29	0:32
pop3	92:10	27:16	13:56	6:42	2:55	1:57	1:24	1:14	0:50
imap	31:05	7:41	3:51	1:58	1:01	0:39	0:32	0:25	0:21
```

(*)
नोट: 64 से 128 tasks के लिए telnet के समय बहुत अलग-अलग हो सकते हैं! जैसे
128 tasks के साथ, चार बार चलाने पर, समय 28 से 97 सेकंड के बीच आया!
इसका कारण अज्ञात है...

प्रति task अनुमान (guesses per task) (ऊपर की ओर राउंड किए गए):

  295	74	38	19	10	6	5	3	3

प्रति connect संभावित अनुमान (guesses possible per connect) (सर्वर सॉफ़्टवेयर और कॉन्फ़िग पर निर्भर):

  telnet	4
	ftp	6
	pop3	1
	imap	3



बग और फ़ीचर्स (BUGS & FEATURES)
---------------
Hydra:
अगर आपको बग मिलते हैं या आपने कोई नया मॉड्यूल लिखा है, तो मुझे (Email) या David को ईमेल करें।
vh@thc.org (और विषय (subject) लाइन में "antispam" डालें)


vh@thc.org को ईमेल भेजने के लिए आपको PGP का उपयोग करना चाहिए:

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
