<!-- DevShell: यह सेक्शन opencode के असली README से ऊपर रखा गया है -->
## 📱 DevShell (Android / proot) में — पहले यह पढ़ें

**इंस्टॉल और अपडेट opencode के अंदर से न करें।** DevShell प्लगइन बटन का उपयोग करें:

| जो आप करना चाहते हैं | DevShell में सही तरीका |
|---|---|
| अभी तक इंस्टॉल नहीं है | प्लगइन पेज पर **इंस्टॉल** बटन — npm के माध्यम से स्वचालित रूप से इंस्टॉल होता है। सफलता के बाद, स्थिति **इंस्टॉल्ड** हो जाती है और बटन **रन** में बदल जाता है |
| नए वर्शन पर अपडेट | प्लगइन पेज पर **अपडेट** बटन (उस समय opencode चल नहीं रहा होता) |
| opencode हटाएँ | प्लगइन पेज पर **अनइंस्टॉल** बटन |
| चलाने के लिए | **रन** बटन |

### opencode के अंदर `/update` क्यों न करें?

1. **RAM**: opencode खुद ही लगभग 0.5 GB खा रहा होता है। `/update` के समय वह
   लगभग 200 MB का बाइनरी डाउनलोड करता है **जबकि वह अभी भी चल रहा होता है** →
   Android की मेमोरी ख़त्म हो जाती है और वह **ऐप को बंद कर देता है**
   (यही "बार-बार बंद होना" है)।
2. **नेटवर्क**: अपडेटर का डाउनलोड GitHub से होता है — वह पथ ISP द्वारा
   थ्रॉटल (throttle) किया जाता है (यहाँ npm बहुत तेज़ है, लगभग 7 MB/s बनाम GitHub)।
3. **proot**: अपडेटर द्वारा लॉन्च की गई हर सहायक प्रक्रिया पर
   fork/exec का 37–97 ms का शुल्क चुकता है — डाउनलोड + सत्यापन भारी महसूस होता है।

नीचे दिया गया *इंस्टॉलेशन* सेक्शन **PC के लिए opencode का असली README** है
(Linux/macOS डेस्कटॉप पर curl/brew/npm)। DevShell में, प्लगइन बटन आपके लिए
यह सब कर देते हैं।

---

<p align="center">
  <a href="https://opencode.ai">
    <picture>
      <source srcset=".github/assets/logo-ornate-dark.svg" media="(prefers-color-scheme: dark)">
      <source srcset=".github/assets/logo-ornate-light.svg" media="(prefers-color-scheme: light)">
      <img src=".github/assets/logo-ornate-light.svg" alt="OpenCode logo">
    </picture>
  </a>
</p>
<p align="center">ओपन सोर्स AI कोडिंग एजेंट।</p>
<p align="center">
  <a href="https://opencode.ai/discord"><img alt="Discord" src="https://img.shields.io/discord/1391832426048651334?style=flat-square&label=discord" /></a>
  <a href="https://www.npmjs.com/package/@opencode/cli"><img alt="npm" src="https://img.shields.io/npm/v/@opencode/cli?style=flat-square" /></a>
  <a href="https://github.com/anomalyco/opencode/actions/workflows/release.yml"><img alt="Build status" src="https://img.shields.io/github/actions/workflow/status/anomalyco/opencode/release.yml?style=flat-square&branch=dev" /></a>
</p>

<p align="center">
  <a href="README.md">English</a> |
  <a href="README.zh.md">简体中文</a> |
  <a href="README.zht.md">繁體中文</a> |
  <a href="README.ko.md">한국어</a> |
  <a href="README.de.md">Deutsch</a> |
  <a href="README.es.md">Español</a> |
  <a href="README.fr.md">Français</a> |
  <a href="README.it.md">Italiano</a> |
  <a href="README.da.md">Dansk</a> |
  <a href="README.ja.md">日本語</a> |
  <a href="README.pl.md">Polski</a> |
  <a href="README.ru.md">Русский</a> |
  <a href="README.bs.md">Bosanski</a> |
  <a href="README.ar.md">العربية</a> |
  <a href="README.no.md">Norsk</a> |
  <a href="README.br.md">Português (Brasil)</a> |
  <a href="README.th.md">ไทย</a> |
  <a href="README.tr.md">Türkçe</a> |
  <a href="README.uk.md">Українська</a> |
  <a href="README.bn.md">বাংলা</a> |
  <a href="README.gr.md">Ελληνικά</a> |
  <a href="README.vi.md">Tiếng Việt</a>
</p>

[![OpenCode Terminal UI](services/site/public/v1/docs/assets/lander/screenshot.png)](https://opencode.ai)

---

### इंस्टॉलेशन

```bash
# YOLO
curl -fsSL https://opencode.ai/v2/install | bash

# Package managers
npm i -g @opencode/cli@latest      # or bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS and Linux (recommended, always up to date)
brew install opencode              # macOS and Linux (official brew formula, updated less)
sudo pacman -S opencode            # Arch Linux (Stable)
paru -S opencode-beta              # Arch Linux (Latest from AUR)
mise use -g opencode               # Any OS
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> इंस्टॉल करने से पहले 0.1.x से पुराने वर्शन हटा दें।

### डेस्कटॉप ऐप (BETA)

OpenCode डेस्कटॉप ऐप्लिकेशन के रूप में भी उपलब्ध है। इसे [opencode.ai/download](https://opencode.ai/download) से डाउनलोड करें।

| प्लेटफ़ॉर्म             | डाउनलोड                            |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm`, या `.AppImage`     |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### इंस्टॉलेशन डायरेक्टरी

इंस्टॉल स्क्रिप्ट OpenCode को `$HOME/.opencode/bin` में इंस्टॉल करती है।

### एजेंट (Agents)

OpenCode में दो बिल्ट-इन एजेंट शामिल हैं जिनके बीच आप `Tab` कुंजी से स्विच कर सकते हैं।

- **build** - डिफ़ॉल्ट, पूर्ण-एक्सेस (full-access) एजेंट, डेवलपमेंट कार्य के लिए
- **plan** - विश्लेषण और कोड एक्सप्लोरेशन के लिए केवल-पढ़ने (read-only) वाला एजेंट
  - डिफ़ॉल्ट रूप से फ़ाइल संपादन को अस्वीकार करता है
  - bash कमांड चलाने से पहले अनुमति माँगता है
  - अपरिचित कोडबेस देखने या बदलावों की योजना बनाने के लिए आदर्श

इसके साथ ही जटिल खोजों और बहु-चरणीय कार्यों के लिए एक **general** सबएजेंट भी शामिल है।
इसे आंतरिक रूप से उपयोग किया जाता है और संदेशों में `@general` का उपयोग करके बुलाया जा सकता है।

[एजेंट्स](https://opencode.ai/docs/agents) के बारे में और जानें।

### डॉक्यूमेंटेशन

OpenCode को कॉन्फ़िगर करने के तरीके के बारे में अधिक जानकारी के लिए, [**हमारे डॉक्स देखें**](https://opencode.ai/docs)।

### योगदान (Contributing)

यदि आप OpenCode में योगदान देने में रुचि रखते हैं, तो कृपया पुल रिक्वेस्ट (pull request) सबमिट करने से पहले हमारे [योगदान दस्तावेज़](./CONTRIBUTING.md) पढ़ें।

### OpenCode पर निर्माण

यदि आप ऐसे प्रोजेक्ट पर काम कर रहे हैं जो OpenCode से संबंधित है और अपने नाम के हिस्से के रूप में "opencode" का उपयोग करता है, जैसे "opencode-dashboard" या "opencode-mobile", तो कृपया अपने README में एक नोट जोड़ें जिससे स्पष्ट हो कि यह OpenCode टीम द्वारा नहीं बनाया गया है और न ही हमसे किसी भी तरह जुड़ा है।

---

**हमारे समुदाय से जुड़ें** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)