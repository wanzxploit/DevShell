# hound 🐶
Hound जानकारी इकट्ठा (information gathering) करने और सटीक GPS निर्देशांक (coordinates) कैप्चर करने का एक सरल और हल्का टूल है
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# Hound क्या है?
<p>Hound एक ऐसा टूल है जो PHP सर्वर का उपयोग करके किसी टारगेट डिवाइस के सटीक GPS निर्देशांक रिमोट रूप से कैप्चर कर सकता है, और साथ ही सिस्टम तथा ISP के बारे में बुनियादी जानकारी भी प्राप्त कर सकता है। यह टूल जानकारी इकट्ठा करने में बहुत उपयोगी हो सकता है। आप टारगेट डिवाइस की निम्नलिखित जानकारी प्राप्त कर सकते हैं</p>
<ul>
  <li>Longitude (देशांतर)</li>
  <li>Latitude (अक्षांश)</li>
  <li>Device Model (डिवाइस मॉडल)</li>
  <li>Operating System (ऑपरेटिंग सिस्टम)</li>
  <li>CPU कोर की संख्या</li>
  <li>Screen Resolution (स्क्रीन रेज़ोल्यूशन)</li>
  <li>User agent</li>
  <li>Public IP Address (सार्वजनिक IP पता)</li>
  <li>Browser Name (ब्राउज़र का नाम)</li>
  <li>ISP Information (ISP जानकारी)</li>
</ul>

## विशेषताएँ (Features)
  <p>यह टूल कई तरह की विशेषताएँ और कार्यक्षमताएँ प्रदान करता है, जिनमें शामिल हैं:</p>
    <ul>
  <li>सटीक GPS स्थान कैप्चर करना</li>
  <li>स्वचालित डेटा संग्रहण</li>
   <li>उपयोगकर्ता के अनुकूल इंटरफ़ेस</li>
</ul>

## यह टूल इन पर टेस्ट किया गया :
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## इंस्टॉलिंग और आवश्यकताएँ
<p>इस टूल को वेबसर्वर के लिए PHP, तथा cloudflared को डाउनलोड और एक्सट्रैक्ट करने के लिए wget और unzip की आवश्यकता है। सबसे पहले अपने टर्मिनल पर निम्नलिखित कमांड चलाएँ</p>

```
apt-get -y install php unzip git wget
```

## इंस्टॉलेशन (Kali Linux/Termux):

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## बदलाव लॉग (Change log):
Version: 0.2: Ngrok हटाया गया और cloudflared टनल अपडेट किया गया

### वीडियो डेमो
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### और वीडियो के लिए सब्सक्राइब करें <a href="http://youtube.com/techchipnet">TechChip YouTube Channel</a>
<p>Hound पेनिट्रेशन टेस्टिंग में मदद के लिए बनाया गया है और किसी भी दुरुपयोग या अवैध उद्देश्य के लिए यह ज़िम्मेदार नहीं है।</p>
श्रेय - Chatbot template : Masud Rana