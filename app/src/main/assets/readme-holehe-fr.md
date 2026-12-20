# **Holehe OSINT - E-mails vers comptes enregistrés**
👋 Bonjour ! Pour toute demande professionnelle ou collaboration, veuillez me contacter à l'adresse :
megadose@protonmail.com

📧 De préférence, utilisez votre e-mail professionnel pour la correspondance. Restons brefs et efficaces, et le tout en anglais !

![](https://files.catbox.moe/5we2ya.png)
![PyPI](https://img.shields.io/pypi/v/holehe) ![PyPI - Week](https://img.shields.io/pypi/dw/holehe) ![PyPI - Downloads](https://static.pepy.tech/badge/holehe) ![PyPI - License](https://img.shields.io/pypi/l/holehe)

# [Version en ligne de Holehe](https://osint.industries/)

## **Résumé**

*Trouver efficacement les comptes enregistrés à partir d'e-mails.*

Holehe vérifie si un e-mail est associé à un compte sur des sites comme twitter, instagram, imgur et plus de 120 autres.

+ Récupère des informations en utilisant la fonction de mot de passe oublié.
+ **[Ne prévient pas l'e-mail cible.](https://github.com/megadose/holehe/issues/12)**
+ Fonctionne sur [Python 3](https://www.python.org/downloads/release/python-370/).
## 🛠️ Installation

### Avec PyPI

```pip3 install holehe```

### Avec Github

```bash
git clone https://github.com/megadose/holehe.git
cd holehe/
python3 setup.py install
```

### Avec Docker

```bash
docker build . -t my-holehe-image
docker run my-holehe-image holehe test@gmail.com
```

## Démarrage rapide

Holehe peut être exécuté depuis la CLI et intégré rapidement dans des applications Python existantes.
### 📚 Exemple en CLI

```bash
holehe test@gmail.com
```
### 📈 Exemple en Python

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
## Sortie des modules

Pour chaque module, les données sont renvoyées dans un dictionnaire standard au format json équivalent suivant :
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

- rateLitmit : Vous indique si vous avez été soumis à une limite de requêtes (rate limit).
- exists : Si un compte existe pour cet e-mail sur ce service.
- emailrecovery : Parfois, des e-mails de récupération partiellement masqués sont renvoyés.
- phoneNumber : Parfois, des numéros de téléphone de récupération partiellement masqués sont renvoyés.
- others : Toute information supplémentaire.


Limite de requêtes ? Changez d'adresse IP.


## Transform Maltego : [Holehe Maltego](https://github.com/megadose/holehe-maltego)

## Remerciements à :

- [navlys](https://twitter.com/navlys_/)
- [Chris](https://twitter.com/chris_kirsch)
- [socialscan](https://pypi.org/project/socialscan/)
- [UhOh365](https://github.com/Raikia/UhOh365)
- [soxoj](https://github.com/soxoj)
- [mxrch](https://github.com/mxrch) (et pour le logo)
- [novitae](https://github.com/novitae)

## Dons

Pour les dons en BTC : 1FHDM49QfZX6pJmhjLE5tB2K6CaTLMZpXZ

## 📝 Licence

[GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.fr.html)

Conçu à des fins éducatives uniquement.

## Modules
| Nom                | Domaine                                 | Méthode            | Limite de requêtes fréquente |
| ------------------- | -------------------------------------- | ----------------- | ------------------- |
| aboutme             | about.me                               | inscription          | ✘               |
| adobe               | adobe.com                              | récupération de mot de passe | ✘               |
| amazon              | amazon.com                             | connexion             | ✘               |
| amocrm              | amocrm.com                             | inscription          | ✘               |
| anydo               | any.do                                 | connexion             | ✔               |
| archive             | archive.org                            | inscription          | ✘               |
| armurerieauxerre    | armurerie-auxerre.com                  | inscription          | ✘               |
| atlassian           | atlassian.com                          | inscription          | ✘               |
| axonaut             | axonaut.com                            | inscription          | ✘               |
| babeshows           | babeshows.co.uk                        | inscription          | ✘               |
| badeggsonline       | badeggsonline.com                      | inscription          | ✘               |
| biosmods            | bios-mods.com                          | inscription          | ✘               |
| biotechnologyforums | biotechnologyforums.com                | inscription          | ✘               |
| bitmoji             | bitmoji.com                            | connexion             | ✘               |
| blablacar           | blablacar.com                          | inscription          | ✔               |
| blackworldforum     | blackworldforum.com                    | inscription          | ✔               |
| blip                | blip.fm                                | inscription          | ✔               |
| blitzortung         | forum.blitzortung.org                  | inscription          | ✘               |
| bluegrassrivals     | bluegrassrivals.com                    | inscription          | ✘               |
| bodybuilding        | bodybuilding.com                       | inscription          | ✘               |
| buymeacoffee        | buymeacoffee.com                       | inscription          | ✔               |
| cambridgemt         | discussion.cambridge-mt.com            | inscription          | ✘               |
| caringbridge        | caringbridge.org                       | inscription          | ✘               |
| chinaphonearena     | chinaphonearena.com                    | inscription          | ✘               |
| clashfarmer         | clashfarmer.com                        | inscription          | ✔               |
| codecademy          | codecademy.com                         | inscription          | ✔               |
| codeigniter         | forum.codeigniter.com                  | inscription          | ✘               |
| codepen             | codepen.io                             | inscription          | ✘               |
| coroflot            | coroflot.com                           | inscription          | ✘               |
| cpaelites           | cpaelites.com                          | inscription          | ✘               |
| cpahero             | cpahero.com                            | inscription          | ✘               |
| cracked_to          | cracked.to                             | inscription          | ✔               |
| crevado             | crevado.com                            | inscription          | ✔               |
| deliveroo           | deliveroo.com                          | inscription          | ✔               |
| demonforums         | demonforums.net                        | inscription          | ✔               |
| devrant             | devrant.com                            | inscription          | ✘               |
| diigo               | diigo.com                              | inscription          | ✘               |
| discord             | discord.com                            | inscription          | ✘               |
| docker              | docker.com                             | inscription          | ✘               |
| dominosfr           | dominos.fr                             | inscription          | ✔               |
| ebay                | ebay.com                               | connexion             | ✔               |
| ello                | ello.co                                | inscription          | ✘               |
| envato              | envato.com                             | inscription          | ✘               |
| eventbrite          | eventbrite.com                         | connexion             | ✘               |
| evernote            | evernote.com                           | connexion             | ✘               |
| fanpop              | fanpop.com                             | inscription          | ✘               |
| firefox             | firefox.com                            | inscription          | ✘               |
| flickr              | flickr.com                             | connexion             | ✘               |
| freelancer          | freelancer.com                         | inscription          | ✘               |
| freiberg            | drachenhort.user.stunet.tu-freiberg.de | inscription          | ✘               |
| garmin              | garmin.com                             | inscription          | ✔               |
| github              | github.com                             | inscription          | ✘               |
| google              | google.com                             | inscription          | ✔               |
| gravatar            | gravatar.com                           | autre             | ✘               |
| hubspot             | hubspot.com                            | connexion             | ✘               |
| imgur               | imgur.com                              | inscription          | ✔               |
| insightly           | insightly.com                          | connexion             | ✘               |
| instagram           | instagram.com                          | inscription          | ✔               |
| issuu               | issuu.com                              | inscription          | ✘               |
| koditv              | forum.kodi.tv                          | inscription          | ✘               |
| komoot              | komoot.com                             | inscription          | ✔               |
| laposte             | laposte.fr                             | inscription          | ✘               |
| lastfm              | last.fm                                | inscription          | ✘               |
| lastpass            | lastpass.com                           | inscription          | ✘               |
| mail_ru             | mail.ru                                | récupération de mot de passe | ✘               |
| mybb                | community.mybb.com                     | inscription          | ✘               |
| myspace             | myspace.com                            | inscription          | ✘               |
| nattyornot          | nattyornotforum.nattyornot.com         | inscription          | ✘               |
| naturabuy           | naturabuy.fr                           | inscription          | ✘               |
| ndemiccreations     | forum.ndemiccreations.com              | inscription          | ✘               |
| nextpvr             | forums.nextpvr.com                     | inscription          | ✘               |
| nike                | nike.com                               | inscription          | ✘               |
| nimble              | nimble.com                             | inscription          | ✘               |
| nocrm               | nocrm.io                               | inscription          | ✘               |
| nutshell            | nutshell.com                           | inscription          | ✘               |
| odnoklassniki       | ok.ru                                  | récupération de mot de passe | ✘               |
| office365           | office365.com                          | autre             | ✔               |
| onlinesequencer     | onlinesequencer.net                    | inscription          | ✘               |
| parler              | parler.com                             | connexion             | ✘               |
| patreon             | patreon.com                            | connexion             | ✔               |
| pinterest           | pinterest.com                          | inscription          | ✘               |
| pipedrive           | pipedrive.com                          | inscription          | ✘               |
| plurk               | plurk.com                              | inscription          | ✘               |
| pornhub             | pornhub.com                            | inscription          | ✘               |
| protonmail          | protonmail.ch                          | autre             | ✘               |
| quora               | quora.com                              | inscription          | ✘               |
| rambler             | rambler.ru                             | inscription          | ✘               |
| redtube             | redtube.com                            | inscription          | ✘               |
| replit              | replit.com                             | inscription          | ✔               |
| rocketreach         | rocketreach.co                         | inscription          | ✘               |
| samsung             | samsung.com                            | inscription          | ✘               |
| seoclerks           | seoclerks.com                          | inscription          | ✘               |
| sevencups           | 7cups.com                              | inscription          | ✔               |
| smule               | smule.com                              | inscription          | ✔               |
| snapchat            | snapchat.com                           | connexion             | ✘               |
| soundcloud          | soundcloud.com                         | inscription          | ✘               |
| sporcle             | sporcle.com                            | inscription          | ✘               |
| spotify             | spotify.com                            | inscription          | ✔               |
| strava              | strava.com                             | inscription          | ✘               |
| taringa             | taringa.net                            | inscription          | ✔               |
| teamleader          | teamleader.com                         | inscription          | ✘               |
| teamtreehouse       | teamtreehouse.com                      | inscription          | ✘               |
| tellonym            | tellonym.me                            | inscription          | ✘               |
| thecardboard        | thecardboard.org                       | inscription          | ✘               |
| therianguide        | forums.therian-guide.com               | inscription          | ✘               |
| thevapingforum      | thevapingforum.com                     | inscription          | ✘               |
| tumblr              | tumblr.com                             | inscription          | ✘               |
| tunefind            | tunefind.com                           | inscription          | ✔               |
| twitter             | twitter.com                            | inscription          | ✘               |
| venmo               | venmo.com                              | inscription          | ✔               |
| vivino              | vivino.com                             | inscription          | ✘               |
| voxmedia            | voxmedia.com                           | inscription          | ✘               |
| vrbo                | vrbo.com                               | inscription          | ✘               |
| vsco                | vsco.co                                | inscription          | ✘               |
| wattpad             | wattpad.com                            | inscription          | ✔               |
| wordpress           | wordpress                              | connexion             | ✘               |
| xing                | xing.com                               | inscription          | ✘               |
| xnxx                | xnxx.com                               | inscription          | ✔               |
| xvideos             | xvideos.com                            | inscription          | ✘               |
| yahoo               | yahoo.com                              | connexion             | ✔               |
| zoho                | zoho.com                               | connexion             | ✔               |
