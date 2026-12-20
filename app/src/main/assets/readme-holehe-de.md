# **Holehe OSINT - E-Mail zu registrierten Konten**
👋 Hallo! Für professionelle Anfragen oder Kooperationen erreiche mich bitte unter:
megadose@protonmail.com

📧 Verwende für die Korrespondenz vorzugsweise deine geschäftliche E-Mail. Halten wir es kurz und knapp – und alles auf Englisch!

![](https://files.catbox.moe/5we2ya.png)
![PyPI](https://img.shields.io/pypi/v/holehe) ![PyPI - Week](https://img.shields.io/pypi/dw/holehe) ![PyPI - Downloads](https://static.pepy.tech/badge/holehe) ![PyPI - License](https://img.shields.io/pypi/l/holehe)

# [Holehe Online-Version](https://osint.industries/)

## **Überblick**

*Effizientes Auffinden registrierter Konten anhand von E-Mails.*

Holehe prüft, ob eine E-Mail an ein Konto auf Seiten wie Twitter, Instagram, Imgur und mehr als 120 weiteren gebunden ist.

+ Ruft Informationen über die Funktion „Passwort vergessen" ab.
+ **[Benachrichtigt die Ziel-E-Mail nicht.](https://github.com/megadose/holehe/issues/12)**
+ Läuft auf [Python 3](https://www.python.org/downloads/release/python-370/).
## 🛠️ Installation

### Mit PyPI

```pip3 install holehe```

### Mit Github

```bash
git clone https://github.com/megadose/holehe.git
cd holehe/
python3 setup.py install
```

### Mit Docker

```bash
docker build . -t my-holehe-image
docker run my-holehe-image holehe test@gmail.com
```

## Schnellstart

Holehe kann über die CLI ausgeführt und schnell in bestehende Python-Anwendungen eingebettet werden.
### 📚 CLI-Beispiel

```bash
holehe test@gmail.com
```
### 📈 Python-Beispiel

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
## Modul-Ausgabe

Für jedes Modul werden die Daten in einem Standard-Dictionary mit dem folgenden JSON-äquivalenten Format zurückgegeben:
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

- rateLitmit : Zeigt dir an, ob du ein Rate-Limit erreicht hast.
- exists : Ob für die E-Mail auf diesem Dienst ein Konto existiert.
- emailrecovery : Manchmal werden teilweise verschleierte Wiederherstellungs-E-Mails zurückgegeben.
- phoneNumber : Manchmal werden teilweise verschleierte Wiederherstellungs-Telefonnummern zurückgegeben.
- others : Jegliche zusätzliche Info.


Rate-Limit? Wechsle deine IP.


## Maltego Transform : [Holehe Maltego](https://github.com/megadose/holehe-maltego)

## Danke an :

- [navlys](https://twitter.com/navlys_/)
- [Chris](https://twitter.com/chris_kirsch)
- [socialscan](https://pypi.org/project/socialscan/)
- [UhOh365](https://github.com/Raikia/UhOh365)
- [soxoj](https://github.com/soxoj)
- [mxrch](https://github.com/mxrch) (und für das Logo)
- [novitae](https://github.com/novitae)

## Spenden

Für BTC-Spenden : 1FHDM49QfZX6pJmhjLE5tB2K6CaTLMZpXZ

## 📝 Lizenz

[GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.fr.html)

Ausschließlich zu Bildungszwecken entwickelt.

## Module
| Name                | Domain                                 | Methode            | Häufiges Rate Limit |
| ------------------- | -------------------------------------- | ----------------- | ------------------- |
| aboutme             | about.me                               | Registrierung          | ✘               |
| adobe               | adobe.com                              | Passwort-Wiederherstellung | ✘               |
| amazon              | amazon.com                             | Login             | ✘               |
| amocrm              | amocrm.com                             | Registrierung          | ✘               |
| anydo               | any.do                                 | Login             | ✔               |
| archive             | archive.org                            | Registrierung          | ✘               |
| armurerieauxerre    | armurerie-auxerre.com                  | Registrierung          | ✘               |
| atlassian           | atlassian.com                          | Registrierung          | ✘               |
| axonaut             | axonaut.com                            | Registrierung          | ✘               |
| babeshows           | babeshows.co.uk                        | Registrierung          | ✘               |
| badeggsonline       | badeggsonline.com                      | Registrierung          | ✘               |
| biosmods            | bios-mods.com                          | Registrierung          | ✘               |
| biotechnologyforums | biotechnologyforums.com                | Registrierung          | ✘               |
| bitmoji             | bitmoji.com                            | Login             | ✘               |
| blablacar           | blablacar.com                          | Registrierung          | ✔               |
| blackworldforum     | blackworldforum.com                    | Registrierung          | ✔               |
| blip                | blip.fm                                | Registrierung          | ✔               |
| blitzortung         | forum.blitzortung.org                  | Registrierung          | ✘               |
| bluegrassrivals     | bluegrassrivals.com                    | Registrierung          | ✘               |
| bodybuilding        | bodybuilding.com                       | Registrierung          | ✘               |
| buymeacoffee        | buymeacoffee.com                       | Registrierung          | ✔               |
| cambridgemt         | discussion.cambridge-mt.com            | Registrierung          | ✘               |
| caringbridge        | caringbridge.org                       | Registrierung          | ✘               |
| chinaphonearena     | chinaphonearena.com                    | Registrierung          | ✘               |
| clashfarmer         | clashfarmer.com                        | Registrierung          | ✔               |
| codecademy          | codecademy.com                         | Registrierung          | ✔               |
| codeigniter         | forum.codeigniter.com                  | Registrierung          | ✘               |
| codepen             | codepen.io                             | Registrierung          | ✘               |
| coroflot            | coroflot.com                           | Registrierung          | ✘               |
| cpaelites           | cpaelites.com                          | Registrierung          | ✘               |
| cpahero             | cpahero.com                            | Registrierung          | ✘               |
| cracked_to          | cracked.to                             | Registrierung          | ✔               |
| crevado             | crevado.com                            | Registrierung          | ✔               |
| deliveroo           | deliveroo.com                          | Registrierung          | ✔               |
| demonforums         | demonforums.net                        | Registrierung          | ✔               |
| devrant             | devrant.com                            | Registrierung          | ✘               |
| diigo               | diigo.com                              | Registrierung          | ✘               |
| discord             | discord.com                            | Registrierung          | ✘               |
| docker              | docker.com                             | Registrierung          | ✘               |
| dominosfr           | dominos.fr                             | Registrierung          | ✔               |
| ebay                | ebay.com                               | Login             | ✔               |
| ello                | ello.co                                | Registrierung          | ✘               |
| envato              | envato.com                             | Registrierung          | ✘               |
| eventbrite          | eventbrite.com                         | Login             | ✘               |
| evernote            | evernote.com                           | Login             | ✘               |
| fanpop              | fanpop.com                             | Registrierung          | ✘               |
| firefox             | firefox.com                            | Registrierung          | ✘               |
| flickr              | flickr.com                             | Login             | ✘               |
| freelancer          | freelancer.com                         | Registrierung          | ✘               |
| freiberg            | drachenhort.user.stunet.tu-freiberg.de | Registrierung          | ✘               |
| garmin              | garmin.com                             | Registrierung          | ✔               |
| github              | github.com                             | Registrierung          | ✘               |
| google              | google.com                             | Registrierung          | ✔               |
| gravatar            | gravatar.com                           | Sonstige             | ✘               |
| hubspot             | hubspot.com                            | Login             | ✘               |
| imgur               | imgur.com                              | Registrierung          | ✔               |
| insightly           | insightly.com                          | Login             | ✘               |
| instagram           | instagram.com                          | Registrierung          | ✔               |
| issuu               | issuu.com                              | Registrierung          | ✘               |
| koditv              | forum.kodi.tv                          | Registrierung          | ✘               |
| komoot              | komoot.com                             | Registrierung          | ✔               |
| laposte             | laposte.fr                             | Registrierung          | ✘               |
| lastfm              | last.fm                                | Registrierung          | ✘               |
| lastpass            | lastpass.com                           | Registrierung          | ✘               |
| mail_ru             | mail.ru                                | Passwort-Wiederherstellung | ✘               |
| mybb                | community.mybb.com                     | Registrierung          | ✘               |
| myspace             | myspace.com                            | Registrierung          | ✘               |
| nattyornot          | nattyornotforum.nattyornot.com         | Registrierung          | ✘               |
| naturabuy           | naturabuy.fr                           | Registrierung          | ✘               |
| ndemiccreations     | forum.ndemiccreations.com              | Registrierung          | ✘               |
| nextpvr             | forums.nextpvr.com                     | Registrierung          | ✘               |
| nike                | nike.com                               | Registrierung          | ✘               |
| nimble              | nimble.com                             | Registrierung          | ✘               |
| nocrm               | nocrm.io                               | Registrierung          | ✘               |
| nutshell            | nutshell.com                           | Registrierung          | ✘               |
| odnoklassniki       | ok.ru                                  | Passwort-Wiederherstellung | ✘               |
| office365           | office365.com                          | Sonstige             | ✔               |
| onlinesequencer     | onlinesequencer.net                    | Registrierung          | ✘               |
| parler              | parler.com                             | Login             | ✘               |
| patreon             | patreon.com                            | Login             | ✔               |
| pinterest           | pinterest.com                          | Registrierung          | ✘               |
| pipedrive           | pipedrive.com                          | Registrierung          | ✘               |
| plurk               | plurk.com                              | Registrierung          | ✘               |
| pornhub             | pornhub.com                            | Registrierung          | ✘               |
| protonmail          | protonmail.ch                          | Sonstige             | ✘               |
| quora               | quora.com                              | Registrierung          | ✘               |
| rambler             | rambler.ru                             | Registrierung          | ✘               |
| redtube             | redtube.com                            | Registrierung          | ✘               |
| replit              | replit.com                             | Registrierung          | ✔               |
| rocketreach         | rocketreach.co                         | Registrierung          | ✘               |
| samsung             | samsung.com                            | Registrierung          | ✘               |
| seoclerks           | seoclerks.com                          | Registrierung          | ✘               |
| sevencups           | 7cups.com                              | Registrierung          | ✔               |
| smule               | smule.com                              | Registrierung          | ✔               |
| snapchat            | snapchat.com                           | Login             | ✘               |
| soundcloud          | soundcloud.com                         | Registrierung          | ✘               |
| sporcle             | sporcle.com                            | Registrierung          | ✘               |
| spotify             | spotify.com                            | Registrierung          | ✔               |
| strava              | strava.com                             | Registrierung          | ✘               |
| taringa             | taringa.net                            | Registrierung          | ✔               |
| teamleader          | teamleader.com                         | Registrierung          | ✘               |
| teamtreehouse       | teamtreehouse.com                      | Registrierung          | ✘               |
| tellonym            | tellonym.me                            | Registrierung          | ✘               |
| thecardboard        | thecardboard.org                       | Registrierung          | ✘               |
| therianguide        | forums.therian-guide.com               | Registrierung          | ✘               |
| thevapingforum      | thevapingforum.com                     | Registrierung          | ✘               |
| tumblr              | tumblr.com                             | Registrierung          | ✘               |
| tunefind            | tunefind.com                           | Registrierung          | ✔               |
| twitter             | twitter.com                            | Registrierung          | ✘               |
| venmo               | venmo.com                              | Registrierung          | ✔               |
| vivino              | vivino.com                             | Registrierung          | ✘               |
| voxmedia            | voxmedia.com                           | Registrierung          | ✘               |
| vrbo                | vrbo.com                               | Registrierung          | ✘               |
| vsco                | vsco.co                                | Registrierung          | ✘               |
| wattpad             | wattpad.com                            | Registrierung          | ✔               |
| wordpress           | wordpress                              | Login             | ✘               |
| xing                | xing.com                               | Registrierung          | ✘               |
| xnxx                | xnxx.com                               | Registrierung          | ✔               |
| xvideos             | xvideos.com                            | Registrierung          | ✘               |
| yahoo               | yahoo.com                              | Login             | ✔               |
| zoho                | zoho.com                               | Login             | ✔               |
