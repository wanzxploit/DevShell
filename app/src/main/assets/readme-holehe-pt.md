# **Holehe OSINT - Email para Contas Registradas**
👋 Olá! Para qualquer consulta profissional ou colaboração, entre em contato comigo pelo e-mail:
megadose@protonmail.com

📧 De preferência, use seu e-mail profissional para correspondência. Vamos manter tudo curto e objetivo, e tudo em inglês!

![](https://files.catbox.moe/5we2ya.png)
![PyPI](https://img.shields.io/pypi/v/holehe) ![PyPI - Week](https://img.shields.io/pypi/dw/holehe) ![PyPI - Downloads](https://static.pepy.tech/badge/holehe) ![PyPI - License](https://img.shields.io/pypi/l/holehe)

# [Versão Online do Holehe](https://osint.industries/)

## **Resumo**

*Encontrando contas registradas a partir de e-mails de forma eficiente.*

O Holehe verifica se um e-mail está vinculado a uma conta em sites como twitter, instagram, imgur e mais de 120 outros.

+ Recupera informações usando a função de senha esquecida.
+ **[Não alerta o e-mail alvo.](https://github.com/megadose/holehe/issues/12)**
+ Executa no [Python 3](https://www.python.org/downloads/release/python-370/).
## 🛠️ Instalação

### Com PyPI

```pip3 install holehe```

### Com Github

```bash
git clone https://github.com/megadose/holehe.git
cd holehe/
python3 setup.py install
```

### Com Docker

```bash
docker build . -t my-holehe-image
docker run my-holehe-image holehe test@gmail.com
```

## Início Rápido

O Holehe pode ser executado pela CLI e incorporado rapidamente em aplicações Python existentes.
### 📚 Exemplo de CLI

```bash
holehe test@gmail.com
```
### 📈 Exemplo em Python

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
## Saída do Módulo

Para cada módulo, os dados são retornados em um dicionário padrão com o seguinte formato equivalente a JSON:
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

- rateLitmit : Permite saber se você foi limitado por taxa (rate-limited).
- exists : Se existe uma conta para o e-mail naquele serviço.
- emailrecovery : Às vezes, e-mails de recuperação parcialmente ofuscados são retornados.
- phoneNumber : Às vezes, números de telefone de recuperação parcialmente ofuscados são retornados.
- others : Qualquer informação extra.


Limite de taxa (rate limit)? Troque o seu IP.


## Transform do Maltego : [Holehe Maltego](https://github.com/megadose/holehe-maltego)

## Agradecimentos a :

- [navlys](https://twitter.com/navlys_/)
- [Chris](https://twitter.com/chris_kirsch)
- [socialscan](https://pypi.org/project/socialscan/)
- [UhOh365](https://github.com/Raikia/UhOh365)
- [soxoj](https://github.com/soxoj)
- [mxrch](https://github.com/mxrch) (e pelo logo)
- [novitae](https://github.com/novitae)

## Doações

Para doações em BTC : 1FHDM49QfZX6pJmhjLE5tB2K6CaTLMZpXZ

## 📝 Licença

[GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.fr.html)

Feito apenas para fins educacionais.

## Módulos
| Nome                | Domínio                                 | Método            | Limite de Taxa Frequente |
| ------------------- | -------------------------------------- | ----------------- | ------------------- |
| aboutme             | about.me                               | registro          | ✘               |
| adobe               | adobe.com                              | recuperação de senha | ✘               |
| amazon              | amazon.com                             | login             | ✘               |
| amocrm              | amocrm.com                             | registro          | ✘               |
| anydo               | any.do                                 | login             | ✔               |
| archive             | archive.org                            | registro          | ✘               |
| armurerieauxerre    | armurerie-auxerre.com                  | registro          | ✘               |
| atlassian           | atlassian.com                          | registro          | ✘               |
| axonaut             | axonaut.com                            | registro          | ✘               |
| babeshows           | babeshows.co.uk                        | registro          | ✘               |
| badeggsonline       | badeggsonline.com                      | registro          | ✘               |
| biosmods            | bios-mods.com                          | registro          | ✘               |
| biotechnologyforums | biotechnologyforums.com                | registro          | ✘               |
| bitmoji             | bitmoji.com                            | login             | ✘               |
| blablacar           | blablacar.com                          | registro          | ✔               |
| blackworldforum     | blackworldforum.com                    | registro          | ✔               |
| blip                | blip.fm                                | registro          | ✔               |
| blitzortung         | forum.blitzortung.org                  | registro          | ✘               |
| bluegrassrivals     | bluegrassrivals.com                    | registro          | ✘               |
| bodybuilding        | bodybuilding.com                       | registro          | ✘               |
| buymeacoffee        | buymeacoffee.com                       | registro          | ✔               |
| cambridgemt         | discussion.cambridge-mt.com            | registro          | ✘               |
| caringbridge        | caringbridge.org                       | registro          | ✘               |
| chinaphonearena     | chinaphonearena.com                    | registro          | ✘               |
| clashfarmer         | clashfarmer.com                        | registro          | ✔               |
| codecademy          | codecademy.com                         | registro          | ✔               |
| codeigniter         | forum.codeigniter.com                  | registro          | ✘               |
| codepen             | codepen.io                             | registro          | ✘               |
| coroflot            | coroflot.com                           | registro          | ✘               |
| cpaelites           | cpaelites.com                          | registro          | ✘               |
| cpahero             | cpahero.com                            | registro          | ✘               |
| cracked_to          | cracked.to                             | registro          | ✔               |
| crevado             | crevado.com                            | registro          | ✔               |
| deliveroo           | deliveroo.com                          | registro          | ✔               |
| demonforums         | demonforums.net                        | registro          | ✔               |
| devrant             | devrant.com                            | registro          | ✘               |
| diigo               | diigo.com                              | registro          | ✘               |
| discord             | discord.com                            | registro          | ✘               |
| docker              | docker.com                             | registro          | ✘               |
| dominosfr           | dominos.fr                             | registro          | ✔               |
| ebay                | ebay.com                               | login             | ✔               |
| ello                | ello.co                                | registro          | ✘               |
| envato              | envato.com                             | registro          | ✘               |
| eventbrite          | eventbrite.com                         | login             | ✘               |
| evernote            | evernote.com                           | login             | ✘               |
| fanpop              | fanpop.com                             | registro          | ✘               |
| firefox             | firefox.com                            | registro          | ✘               |
| flickr              | flickr.com                             | login             | ✘               |
| freelancer          | freelancer.com                         | registro          | ✘               |
| freiberg            | drachenhort.user.stunet.tu-freiberg.de | registro          | ✘               |
| garmin              | garmin.com                             | registro          | ✔               |
| github              | github.com                             | registro          | ✘               |
| google              | google.com                             | registro          | ✔               |
| gravatar            | gravatar.com                           | outro             | ✘               |
| hubspot             | hubspot.com                            | login             | ✘               |
| imgur               | imgur.com                              | registro          | ✔               |
| insightly           | insightly.com                          | login             | ✘               |
| instagram           | instagram.com                          | registro          | ✔               |
| issuu               | issuu.com                              | registro          | ✘               |
| koditv              | forum.kodi.tv                          | registro          | ✘               |
| komoot              | komoot.com                             | registro          | ✔               |
| laposte             | laposte.fr                             | registro          | ✘               |
| lastfm              | last.fm                                | registro          | ✘               |
| lastpass            | lastpass.com                           | registro          | ✘               |
| mail_ru             | mail.ru                                | recuperação de senha | ✘               |
| mybb                | community.mybb.com                     | registro          | ✘               |
| myspace             | myspace.com                            | registro          | ✘               |
| nattyornot          | nattyornotforum.nattyornot.com         | registro          | ✘               |
| naturabuy           | naturabuy.fr                           | registro          | ✘               |
| ndemiccreations     | forum.ndemiccreations.com              | registro          | ✘               |
| nextpvr             | forums.nextpvr.com                     | registro          | ✘               |
| nike                | nike.com                               | registro          | ✘               |
| nimble              | nimble.com                             | registro          | ✘               |
| nocrm               | nocrm.io                               | registro          | ✘               |
| nutshell            | nutshell.com                           | registro          | ✘               |
| odnoklassniki       | ok.ru                                  | recuperação de senha | ✘               |
| office365           | office365.com                          | outro             | ✔               |
| onlinesequencer     | onlinesequencer.net                    | registro          | ✘               |
| parler              | parler.com                             | login             | ✘               |
| patreon             | patreon.com                            | login             | ✔               |
| pinterest           | pinterest.com                          | registro          | ✘               |
| pipedrive           | pipedrive.com                          | registro          | ✘               |
| plurk               | plurk.com                              | registro          | ✘               |
| pornhub             | pornhub.com                            | registro          | ✘               |
| protonmail          | protonmail.ch                          | outro             | ✘               |
| quora               | quora.com                              | registro          | ✘               |
| rambler             | rambler.ru                             | registro          | ✘               |
| redtube             | redtube.com                            | registro          | ✘               |
| replit              | replit.com                             | registro          | ✔               |
| rocketreach         | rocketreach.co                         | registro          | ✘               |
| samsung             | samsung.com                            | registro          | ✘               |
| seoclerks           | seoclerks.com                          | registro          | ✘               |
| sevencups           | 7cups.com                              | registro          | ✔               |
| smule               | smule.com                              | registro          | ✔               |
| snapchat            | snapchat.com                           | login             | ✘               |
| soundcloud          | soundcloud.com                         | registro          | ✘               |
| sporcle             | sporcle.com                            | registro          | ✘               |
| spotify             | spotify.com                            | registro          | ✔               |
| strava              | strava.com                             | registro          | ✘               |
| taringa             | taringa.net                            | registro          | ✔               |
| teamleader          | teamleader.com                         | registro          | ✘               |
| teamtreehouse       | teamtreehouse.com                      | registro          | ✘               |
| tellonym            | tellonym.me                            | registro          | ✘               |
| thecardboard        | thecardboard.org                       | registro          | ✘               |
| therianguide        | forums.therian-guide.com               | registro          | ✘               |
| thevapingforum      | thevapingforum.com                     | registro          | ✘               |
| tumblr              | tumblr.com                             | registro          | ✘               |
| tunefind            | tunefind.com                           | registro          | ✔               |
| twitter             | twitter.com                            | registro          | ✘               |
| venmo               | venmo.com                              | registro          | ✔               |
| vivino              | vivino.com                             | registro          | ✘               |
| voxmedia            | voxmedia.com                           | registro          | ✘               |
| vrbo                | vrbo.com                               | registro          | ✘               |
| vsco                | vsco.co                                | registro          | ✘               |
| wattpad             | wattpad.com                            | registro          | ✔               |
| wordpress           | wordpress                              | login             | ✘               |
| xing                | xing.com                               | registro          | ✘               |
| xnxx                | xnxx.com                               | registro          | ✔               |
| xvideos             | xvideos.com                            | registro          | ✘               |
| yahoo               | yahoo.com                              | login             | ✔               |
| zoho                | zoho.com                               | login             | ✔               |
