Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap एक कस्टम लाइसेंस के तहत जारी किया जाता है, जो GPLv2 पर आधारित है (लेकिन उससे
संगत/compatible नहीं है)। Nmap लाइसेंस एंड यूज़र्स को इसका निःशुल्क उपयोग करने की
अनुमति देता है, और हम उन कंपनियों के लिए एक कमर्शियल लाइसेंस भी ऑफ़र करते हैं जो
अपने उत्पादों के साथ Nmap तकनी को पुनर्वितरित (redistribute) करना चाहती हैं। पूरी
जानकारी के लिए [Nmap Copyright and Licensing](https://nmap.org/book/man-legal.html) देखें।

इस सॉफ़्टवेयर का नवीनतम वर्शन, साथ ही Windows, macOS, और Linux (RPM) के लिए
बाइनरी इंस्टॉलर [Nmap.org](https://nmap.org/download.html) से उपलब्ध हैं।

पूरा दस्तावेज़ीकरण [Nmap.org वेबसाइट पर](https://nmap.org/docs.html) भी उपलब्ध है।

प्रश्न और सुझाव [Nmap-dev मेलिंग लिस्ट](https://nmap.org/mailman/listinfo/dev) को भेजे जा सकते हैं।

इंस्टॉलिंग
----------
आदर्श रूप से, आपको बस यह टाइप करने में सक्षम होना चाहिए:

    ./configure
    make
    make install

कम्पाइलेशन, इंस्टॉलेशन, और रिमूवल से संबंधित कहीं अधिक विस्तृत नोट्स के लिए,
Nmap.org पर [Nmap Install Guide](https://nmap.org/book/install.html) पढ़ें।

Nmap का उपयोग
----------
Nmap में बहुत सारे फ़ीचर्स हैं, लेकिन शुरू करना उतना ही आसान है जितना `nmap
scanme.nmap.org` चलाना। बिना किसी पैरामीटर के `nmap` चलाने पर सबसे सामान्य
विकल्पों की एक उपयोगी सूची मिलती है, जिन पर गहराई से चर्चा [मैन पेज
(man page)](https://nmap.org/book/man.html) में की गई है। जो उपयोगकर्ता ग्राफ़िकल
इंटरफ़ेस पसंद करते हैं, वे शामिल [Zenmap फ़्रंट-एंड](https://nmap.org/zenmap/) का उपयोग कर सकते हैं।

योगदान (Contributing)
------------
बग रिपोर्ट दर्ज करने और Nmap प्रोजेक्ट में योगदान देने की जानकारी
[HACKING](HACKING) और [CONTRIBUTING.md](CONTRIBUTING.md) फ़ाइलों में मिल सकती है।