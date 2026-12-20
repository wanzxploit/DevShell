# sqlmap

[![.github/workflows/tests.yml](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml/badge.svg)](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml) [![Python 2.7|3.x](https://img.shields.io/badge/python-2.7|3.x-yellow.svg)](https://www.python.org/) [![License](https://img.shields.io/badge/license-GPLv2-red.svg)](https://raw.githubusercontent.com/sqlmapproject/sqlmap/master/LICENSE) [![x](https://img.shields.io/badge/x-@sqlmap-blue.svg)](https://x.com/sqlmap)

sqlmap एक ओपन सोर्स पेनिट्रेशन टेस्टिंग टूल है जो SQL इंजेक्शन (SQL injection) कमियों का पता लगाने और उनका शोषण (exploit) करने, तथा डेटाबेस सर्वर पर कब्ज़ा करने की प्रक्रिया को स्वचालित करता है। इसमें एक शक्तिशाली डिटेक्शन इंजन, बेहतरीन पेनिट्रेशन टेस्टर के लिए कई ख़ास (niche) फ़ीचर्स, और स्विचेस (switches) की एक विस्तृत श्रृंखला शामिल है — जिनमें डेटाबेस फ़िंगरप्रिंटिंग, डेटाबेस से डेटा प्राप्त करना, अंतर्निहित फ़ाइल सिस्टम तक पहुँच, और out-of-band कनेक्शन के माध्यम से ऑपरेटिंग सिस्टम पर कमांड निष्पादित करना शामिल है।

स्क्रीनशॉट्स (Screenshots)
----

![Screenshot](https://raw.github.com/wiki/sqlmapproject/sqlmap/images/sqlmap_screenshot.png)

आप [स्क्रीनशॉट्स का संग्रह](https://github.com/sqlmapproject/sqlmap/wiki/Screenshots) देख सकते हैं जो wiki पर कुछ फ़ीचर्स का प्रदर्शन करते हैं।

इंस्टॉलेशन
----

आप [यहाँ](https://github.com/sqlmapproject/sqlmap/tarball/master) क्लिक करके नवीनतम tarball डाउनलोड कर सकते हैं या [यहाँ](https://github.com/sqlmapproject/sqlmap/zipball/master) क्लिक करके नवीनतम zipball डाउनलोड कर सकते हैं।

बेहतर यह है कि आप [Git](https://github.com/sqlmapproject/sqlmap) रिपॉज़िटरी को क्लोन करके sqlmap डाउनलोड करें:

    git clone --depth 1 https://github.com/sqlmapproject/sqlmap.git sqlmap-dev

sqlmap किसी भी प्लेटफ़ॉर्म पर [Python](https://www.python.org/download/) वर्शन **2.7** और **3.x** के साथ बिना किसी अतिरिक्त सेटअप (out of the box) काम करता है।

उपयोग (Usage)
----

बुनियादी विकल्पों और स्विचेस की सूची पाने के लिए:

    python sqlmap.py -h

सभी विकल्पों और स्विचेस की सूची पाने के लिए:

    python sqlmap.py -hh

आप एक नमूना रन (sample run) [यहाँ](https://asciinema.org/a/46601) देख सकते हैं।
sqlmap की क्षमताओं का अवलोकन, समर्थित फ़ीचर्स की सूची, और सभी विकल्पों व स्विचेस का विवरण उदाहरणों सहित पाने के लिए, आपको [यूज़र मैनुअल](https://github.com/sqlmapproject/sqlmap/wiki/Usage) देखने की सलाह दी जाती है।

लिंक्स
----

* Homepage: https://sqlmap.org
* Download: [.tar.gz](https://github.com/sqlmapproject/sqlmap/tarball/master) या [.zip](https://github.com/sqlmapproject/sqlmap/zipball/master)
* Commits RSS feed: https://github.com/sqlmapproject/sqlmap/commits/master.atom
* Issue tracker: https://github.com/sqlmapproject/sqlmap/issues
* यूज़र मैनुअल: https://github.com/sqlmapproject/sqlmap/wiki
* सामान्य प्रश्न (FAQ): https://github.com/sqlmapproject/sqlmap/wiki/FAQ
* X: [@sqlmap](https://x.com/sqlmap)
* डेमो: [https://www.youtube.com/user/inquisb/videos](https://www.youtube.com/user/inquisb/videos)
* Playground: https://sekumart.sekuripy.hr
* रिसर्च: https://www.sekuripy.hr/labs/sqlmap/#research
* स्क्रीनशॉट्स: https://github.com/sqlmapproject/sqlmap/wiki/Screenshots

अनुवाद (Translations)
----

* [अरबी (Arabic)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ar-AR.md)
* [बांग्ला (Bengali)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bn-BD.md)
* [बुल्गारियाई (Bulgarian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bg-BG.md)
* [चीनी (Chinese)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-zh-CN.md)
* [क्रोएशियाई (Croatian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-hr-HR.md)
* [डच (Dutch)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-nl-NL.md)
* [फ़्रेंच (French)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fr-FR.md)
* [जॉर्जियाई (Georgian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ka-GE.md)
* [जर्मन (German)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-de-DE.md)
* [ग्रीक (Greek)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-gr-GR.md)
* [हिन्दी (Hindi)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-in-HI.md)
* [इंडोनेशियाई (Indonesian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-id-ID.md)
* [इटालियन (Italian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-it-IT.md)
* [जापानी (Japanese)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ja-JP.md)
* [कोरियाई (Korean)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ko-KR.md)
* [कुर्दिश (Kurdish, Central)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ckb-KU.md)
* [फ़ारसी (Persian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fa-IR.md)
* [पोलिश (Polish)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pl-PL.md)
* [पुर्तगाली (Portuguese)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pt-BR.md)
* [रूसी (Russian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ru-RU.md)
* [सर्बियाई (Serbian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-rs-RS.md)
* [स्लोवाक (Slovak)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-sk-SK.md)
* [स्पेनिश (Spanish)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-es-MX.md)
* [तुर्की (Turkish)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-tr-TR.md)
* [यूक्रेनियन (Ukrainian)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-uk-UA.md)
* [वियतनामी (Vietnamese)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-vi-VN.md)