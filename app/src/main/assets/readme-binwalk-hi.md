# Binwalk v3

यह Binwalk फ़र्मवेयर (firmware) एनालिसिस टूल का अपडेटेड वर्शन है, जिसे गति और सटीकता के लिए Rust में फिर से लिखा गया है।

![binwalk v3](images/binwalk_animated.svg)

## यह क्या करता है?

Binwalk किसी अन्य फ़ाइल के अंदर एम्बेड (embedded) की गई फ़ाइलों और डेटा को पहचान सकता है, और चाहें तो उन्हें एक्सट्रैक्ट भी कर सकता है।

हालाँकि इसका मुख्य फ़ोकस फ़र्मवेयर एनालिसिस है, लेकिन यह फ़ाइलों और डेटा टाइप्स की [विस्तृत श्रृंखला](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures) को सपोर्ट करता है।

[एंट्रॉपी एनालिसिस (entropy analysis)](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs) के माध्यम से, यह अज्ञात कम्प्रेशन या एन्क्रिप्शन को पहचानने में भी मदद कर सकता है!

Binwalk को कस्टमाइज़ किया जा सकता है और आपके अपने Rust प्रोजेक्ट्स में [इंटीग्रेट](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) किया जा सकता है।

## इसे कैसे पाएँ?

Binwalk और सभी डिपेंडेंसीज़ को इंस्टॉल करने का सबसे आसान तरीका है [एक Docker इमेज बनाना](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image)।

Binwalk को Rust पैकेज मैनेजर के माध्यम से भी [इंस्टॉल](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) किया जा सकता है।

या, आप [सोर्स से कम्पाइल](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source) कर सकते हैं!

## इसे कैसे उपयोग करें?

उपयोग _**सरल**_ है, एनालिसिस _**तेज़**_ है, और परिणाम _**विस्तृत**_ हैं:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

अधिक एडवांस्ड विकल्पों के लिए `--help` का उपयोग करें, या [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) देखें!