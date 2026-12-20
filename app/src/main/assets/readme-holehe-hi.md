# **Holehe OSINT - ईमेल से रजिस्टर्ड अकाउंट्स तक**
👋 नमस्ते! किसी भी प्रोफेशनल सवाल या कोलैबोरेशन के लिए कृपया मुझसे इस पते पर संपर्क करें:
megadose@protonmail.com

📧 बातचीत के लिए बेहतर होगा कि आप अपना प्रोफेशनल ईमेल ही इस्तेमाल करें। बात को छोटा और साफ़ रखें, और पूरी बातचीत अंग्रेज़ी में ही रखें!

![](https://files.catbox.moe/5we2ya.png)
![PyPI](https://img.shields.io/pypi/v/holehe) ![PyPI - Week](https://img.shields.io/pypi/dw/holehe) ![PyPI - Downloads](https://static.pepy.tech/badge/holehe) ![PyPI - License](https://img.shields.io/pypi/l/holehe)

# [Holehe ऑनलाइन वर्शन](https://osint.industries/)

## **सारांश**

*ईमेल से रजिस्टर्ड अकाउंट्स को कुशलता से खोजना।*

Holehe यह जाँचता है कि कोई ईमेल twitter, instagram, imgur और इससे भी अधिक 120+ साइटों पर किसी अकाउंट से जुड़ा है या नहीं।

+ भूले हुए पासवर्ड (forgotten password) फ़ंक्शन का उपयोग करके जानकारी प्राप्त करता है।
+ **[टारगेट ईमेल को कोई अलर्ट नहीं भेजता।](https://github.com/megadose/holehe/issues/12)**
+ [Python 3](https://www.python.org/downloads/release/python-370/) पर चलता है।
## 🛠️ इंस्टॉलेशन

### PyPI के साथ

```pip3 install holehe```

### Github के साथ

```bash
git clone https://github.com/megadose/holehe.git
cd holehe/
python3 setup.py install
```

### Docker के साथ

```bash
docker build . -t my-holehe-image
docker run my-holehe-image holehe test@gmail.com
```

## क्विक स्टार्ट

Holehe को CLI से चलाया जा सकता है और मौजूदा python एप्लिकेशन्स में जल्दी से एम्बेड किया जा सकता है।
### 📚 CLI उदाहरण

```bash
holehe test@gmail.com
```
### 📈 Python उदाहरण

```python
import trio
import httpx

from holehe.modules.social_media.snapchat import snapchat


async def main():
    email = "test@gmail.com"
    out = []
    client = httpx.AsyncClient()

    await snapchat(email, client, out)

    print(out)
    await client.aclose()

trio.run(main)
```
![](https://github.com/megadose/gif-demo/raw/master/holehe-demo.gif)
## मॉड्यूल आउटपुट

हर मॉड्यूल के लिए डेटा एक स्टैंडर्ड डिक्शनरी में लौटाया जाता है, जिसका फ़ॉर्मैट नीचे दिए गए json-समकक्ष (json-equivalent) फ़ॉर्मैट जैसा होता है:
```json
{
  "name": "example",
  "rateLimit": false,
  "exists": true,
  "emailrecovery": "ex****e@gmail.com",
  "phoneNumber": "0*******78",
  "others": null
}
```

- rateLitmit : इससे आपको पता चलता है कि आप पर रेट-लिमिट (rate-limit) लगाया गया है या नहीं।
- exists : उस सर्विस पर इस ईमेल का कोई अकाउंट मौजूद है या नहीं।
- emailrecovery : कभी-कभी आंशिक रूप से छिपाई गई (obfuscated) रिकवरी ईमेल लौटाई जाती है।
- phoneNumber : कभी-कभी आंशिक रूप से छिपाए गए (obfuscated) रिकवरी फ़ोन नंबर लौटाए जाते हैं।
- others : कोई भी अतिरिक्त जानकारी।


रेट लिमिट लगा है? अपना IP बदलें।


## Maltego Transform : [Holehe Maltego](https://github.com/megadose/holehe-maltego)

## धन्यवाद :

- [navlys](https://twitter.com/navlys_/)
- [Chris](https://twitter.com/chris_kirsch)
- [socialscan](https://pypi.org/project/socialscan/)
- [UhOh365](https://github.com/Raikia/UhOh365)
- [soxoj](https://github.com/soxoj)
- [mxrch](https://github.com/mxrch) (और लोगो के लिए भी)
- [novitae](https://github.com/novitae)

## दान (Donations)

BTC दान के लिए : 1FHDM49QfZX6pJmhjLE5tB2K6CaTLMZpXZ

## 📝 लाइसेंस

[GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.fr.html)

यह केवल शैक्षिक (educational) उद्देश्यों के लिए बनाया गया है।

## मॉड्यूल्स
| नाम                | डोमेन                                 | विधि            | बार-बार रेट लिमिट |
| ------------------- | -------------------------------------- | ----------------- | ------------------- |
| aboutme             | about.me                               | रजिस्टर          | ✘               |
| adobe               | adobe.com                              | पासवर्ड रिकवरी | ✘               |
| amazon              | amazon.com                             | लॉगिन             | ✘               |
| amocrm              | amocrm.com                             | रजिस्टर          | ✘               |
| anydo               | any.do                                 | लॉगिन             | ✔               |
| archive             | archive.org                            | रजिस्टर          | ✘               |
| armurerieauxerre    | armurerie-auxerre.com                  | रजिस्टर          | ✘               |
| atlassian           | atlassian.com                          | रजिस्टर          | ✘               |
| axonaut             | axonaut.com                            | रजिस्टर          | ✘               |
| babeshows           | babeshows.co.uk                        | रजिस्टर          | ✘               |
| badeggsonline       | badeggsonline.com                      | रजिस्टर          | ✘               |
| biosmods            | bios-mods.com                          | रजिस्टर          | ✘               |
| biotechnologyforums | biotechnologyforums.com                | रजिस्टर          | ✘               |
| bitmoji             | bitmoji.com                            | लॉगिन             | ✘               |
| blablacar           | blablacar.com                          | रजिस्टर          | ✔               |
| blackworldforum     | blackworldforum.com                    | रजिस्टर          | ✔               |
| blip                | blip.fm                                | रजिस्टर          | ✔               |
| blitzortung         | forum.blitzortung.org                  | रजिस्टर          | ✘               |
| bluegrassrivals     | bluegrassrivals.com                    | रजिस्टर          | ✘               |
| bodybuilding        | bodybuilding.com                       | रजिस्टर          | ✘               |
| buymeacoffee        | buymeacoffee.com                       | रजिस्टर          | ✔               |
| cambridgemt         | discussion.cambridge-mt.com            | रजिस्टर          | ✘               |
| caringbridge        | caringbridge.org                       | रजिस्टर          | ✘               |
| chinaphonearena     | chinaphonearena.com                    | रजिस्टर          | ✘               |
| clashfarmer         | clashfarmer.com                        | रजिस्टर          | ✔               |
| codecademy          | codecademy.com                         | रजिस्टर          | ✔               |
| codeigniter         | forum.codeigniter.com                  | रजिस्टर          | ✘               |
| codepen             | codepen.io                             | रजिस्टर          | ✘               |
| coroflot            | coroflot.com                           | रजिस्टर          | ✘               |
| cpaelites           | cpaelites.com                          | रजिस्टर          | ✘               |
| cpahero             | cpahero.com                            | रजिस्टर          | ✘               |
| cracked_to          | cracked.to                             | रजिस्टर          | ✔               |
| crevado             | crevado.com                            | रजिस्टर          | ✔               |
| deliveroo           | deliveroo.com                          | रजिस्टर          | ✔               |
| demonforums         | demonforums.net                        | रजिस्टर          | ✔               |
| devrant             | devrant.com                            | रजिस्टर          | ✘               |
| diigo               | diigo.com                              | रजिस्टर          | ✘               |
| discord             | discord.com                            | रजिस्टर          | ✘               |
| docker              | docker.com                             | रजिस्टर          | ✘               |
| dominosfr           | dominos.fr                             | रजिस्टर          | ✔               |
| ebay                | ebay.com                               | लॉगिन             | ✔               |
| ello                | ello.co                                | रजिस्टर          | ✘               |
| envato              | envato.com                             | रजिस्टर          | ✘               |
| eventbrite          | eventbrite.com                         | लॉगिन             | ✘               |
| evernote            | evernote.com                           | लॉगिन             | ✘               |
| fanpop              | fanpop.com                             | रजिस्टर          | ✘               |
| firefox             | firefox.com                            | रजिस्टर          | ✘               |
| flickr              | flickr.com                             | लॉगिन             | ✘               |
| freelancer          | freelancer.com                         | रजिस्टर          | ✘               |
| freiberg            | drachenhort.user.stunet.tu-freiberg.de | रजिस्टर          | ✘               |
| garmin              | garmin.com                             | रजिस्टर          | ✔               |
| github              | github.com                             | रजिस्टर          | ✘               |
| google              | google.com                             | रजिस्टर          | ✔               |
| gravatar            | gravatar.com                           | अन्य             | ✘               |
| hubspot             | hubspot.com                            | लॉगिन             | ✘               |
| imgur               | imgur.com                              | रजिस्टर          | ✔               |
| insightly           | insightly.com                          | लॉगिन             | ✘               |
| instagram           | instagram.com                          | रजिस्टर          | ✔               |
| issuu               | issuu.com                              | रजिस्टर          | ✘               |
| koditv              | forum.kodi.tv                          | रजिस्टर          | ✘               |
| komoot              | komoot.com                             | रजिस्टर          | ✔               |
| laposte             | laposte.fr                             | रजिस्टर          | ✘               |
| lastfm              | last.fm                                | रजिस्टर          | ✘               |
| lastpass            | lastpass.com                           | रजिस्टर          | ✘               |
| mail_ru             | mail.ru                                | पासवर्ड रिकवरी | ✘               |
| mybb                | community.mybb.com                     | रजिस्टर          | ✘               |
| myspace             | myspace.com                            | रजिस्टर          | ✘               |
| nattyornot          | nattyornotforum.nattyornot.com         | रजिस्टर          | ✘               |
| naturabuy           | naturabuy.fr                           | रजिस्टर          | ✘               |
| ndemiccreations     | forum.ndemiccreations.com              | रजिस्टर          | ✘               |
| nextpvr             | forums.nextpvr.com                     | रजिस्टर          | ✘               |
| nike                | nike.com                               | रजिस्टर          | ✘               |
| nimble              | nimble.com                             | रजिस्टर          | ✘               |
| nocrm               | nocrm.io                               | रजिस्टर          | ✘               |
| nutshell            | nutshell.com                           | रजिस्टर          | ✘               |
| odnoklassniki       | ok.ru                                  | पासवर्ड रिकवरी | ✘               |
| office365           | office365.com                          | अन्य             | ✔               |
| onlinesequencer     | onlinesequencer.net                    | रजिस्टर          | ✘               |
| parler              | parler.com                             | लॉगिन             | ✘               |
| patreon             | patreon.com                            | लॉगिन             | ✔               |
| pinterest           | pinterest.com                          | रजिस्टर          | ✘               |
| pipedrive           | pipedrive.com                          | रजिस्टर          | ✘               |
| plurk               | plurk.com                              | रजिस्टर          | ✘               |
| pornhub             | pornhub.com                            | रजिस्टर          | ✘               |
| protonmail          | protonmail.ch                          | अन्य             | ✘               |
| quora               | quora.com                              | रजिस्टर          | ✘               |
| rambler             | rambler.ru                             | रजिस्टर          | ✘               |
| redtube             | redtube.com                            | रजिस्टर          | ✘               |
| replit              | replit.com                             | रजिस्टर          | ✔               |
| rocketreach         | rocketreach.co                         | रजिस्टर          | ✘               |
| samsung             | samsung.com                            | रजिस्टर          | ✘               |
| seoclerks           | seoclerks.com                          | रजिस्टर          | ✘               |
| sevencups           | 7cups.com                              | रजिस्टर          | ✔               |
| smule               | smule.com                              | रजिस्टर          | ✔               |
| snapchat            | snapchat.com                           | लॉगिन             | ✘               |
| soundcloud          | soundcloud.com                         | रजिस्टर          | ✘               |
| sporcle             | sporcle.com                            | रजिस्टर          | ✘               |
| spotify             | spotify.com                            | रजिस्टर          | ✔               |
| strava              | strava.com                             | रजिस्टर          | ✘               |
| taringa             | taringa.net                            | रजिस्टर          | ✔               |
| teamleader          | teamleader.com                         | रजिस्टर          | ✘               |
| teamtreehouse       | teamtreehouse.com                      | रजिस्टर          | ✘               |
| tellonym            | tellonym.me                            | रजिस्टर          | ✘               |
| thecardboard        | thecardboard.org                       | रजिस्टर          | ✘               |
| therianguide        | forums.therian-guide.com               | रजिस्टर          | ✘               |
| thevapingforum      | thevapingforum.com                     | रजिस्टर          | ✘               |
| tumblr              | tumblr.com                             | रजिस्टर          | ✘               |
| tunefind            | tunefind.com                           | रजिस्टर          | ✔               |
| twitter             | twitter.com                            | रजिस्टर          | ✘               |
| venmo               | venmo.com                              | रजिस्टर          | ✔               |
| vivino              | vivino.com                             | रजिस्टर          | ✘               |
| voxmedia            | voxmedia.com                           | रजिस्टर          | ✘               |
| vrbo                | vrbo.com                               | रजिस्टर          | ✘               |
| vsco                | vsco.co                                | रजिस्टर          | ✘               |
| wattpad             | wattpad.com                            | रजिस्टर          | ✔               |
| wordpress           | wordpress                              | लॉगिन             | ✘               |
| xing                | xing.com                               | रजिस्टर          | ✘               |
| xnxx                | xnxx.com                               | रजिस्टर          | ✔               |
| xvideos             | xvideos.com                            | रजिस्टर          | ✘               |
| yahoo               | yahoo.com                              | लॉगिन             | ✔               |
| zoho                | zoho.com                               | लॉगिन             | ✔               |
