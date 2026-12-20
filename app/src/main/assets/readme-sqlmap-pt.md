# sqlmap

[![.github/workflows/tests.yml](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml/badge.svg)](https://github.com/sqlmapproject/sqlmap/actions/workflows/tests.yml) [![Python 2.7|3.x](https://img.shields.io/badge/python-2.7|3.x-yellow.svg)](https://www.python.org/) [![License](https://img.shields.io/badge/license-GPLv2-red.svg)](https://raw.githubusercontent.com/sqlmapproject/sqlmap/master/LICENSE) [![x](https://img.shields.io/badge/x-@sqlmap-blue.svg)](https://x.com/sqlmap)

O sqlmap é uma ferramenta de teste de penetração de código aberto que automatiza o processo de detecção e exploração de falhas de SQL injection, bem como o takeover de servidores de banco de dados. Ele vem com um poderoso motor de detecção, muitos recursos de nicho para o testador de penetração definitivo, e uma ampla gama de opções (switches), incluindo fingerprinting de banco de dados, extração de dados do banco, acesso ao sistema de arquivos subjacente e execução de comandos no sistema operacional por meio de conexões out-of-band.

Capturas de tela
----

![Screenshot](https://raw.github.com/wiki/sqlmapproject/sqlmap/images/sqlmap_screenshot.png)

Você pode visitar a [coleção de capturas de tela](https://github.com/sqlmapproject/sqlmap/wiki/Screenshots) que demonstram alguns dos recursos no wiki.

Instalação
----

Você pode baixar o tarball mais recente clicando [aqui](https://github.com/sqlmapproject/sqlmap/tarball/master) ou o zipball mais recente clicando [aqui](https://github.com/sqlmapproject/sqlmap/zipball/master).

De preferência, você pode baixar o sqlmap clonando o repositório [Git](https://github.com/sqlmapproject/sqlmap):

    git clone --depth 1 https://github.com/sqlmapproject/sqlmap.git sqlmap-dev

O sqlmap funciona de imediato (out of the box) com as versões **2.7** e **3.x** do [Python](https://www.python.org/download/) em qualquer plataforma.

Uso
----

Para obter uma lista de opções e switches básicos, use:

    python sqlmap.py -h

Para obter uma lista de todas as opções e switches, use:

    python sqlmap.py -hh

Você pode encontrar um exemplo de execução [aqui](https://asciinema.org/a/46601).
Para ter uma visão geral das capacidades do sqlmap, uma lista dos recursos suportados e uma descrição de todas as opções e switches, junto com exemplos, é recomendável consultar o [manual do usuário](https://github.com/sqlmapproject/sqlmap/wiki/Usage).

Links
----

* Página inicial: https://sqlmap.org
* Download: [.tar.gz](https://github.com/sqlmapproject/sqlmap/tarball/master) ou [.zip](https://github.com/sqlmapproject/sqlmap/zipball/master)
* Feed RSS de commits: https://github.com/sqlmapproject/sqlmap/commits/master.atom
* Rastreador de issues: https://github.com/sqlmapproject/sqlmap/issues
* Manual do usuário: https://github.com/sqlmapproject/sqlmap/wiki
* Perguntas Frequentes (FAQ): https://github.com/sqlmapproject/sqlmap/wiki/FAQ
* X: [@sqlmap](https://x.com/sqlmap)
* Demonstrações: [https://www.youtube.com/user/inquisb/videos](https://www.youtube.com/user/inquisb/videos)
* Playground: https://sekumart.sekuripy.hr
* Pesquisa: https://www.sekuripy.hr/labs/sqlmap/#research
* Capturas de tela: https://github.com/sqlmapproject/sqlmap/wiki/Screenshots

Traduções
----

* [Árabe](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ar-AR.md)
* [Bengali](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bn-BD.md)
* [Búlgaro](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-bg-BG.md)
* [Chinês](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-zh-CN.md)
* [Croata](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-hr-HR.md)
* [Holandês](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-nl-NL.md)
* [Francês](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fr-FR.md)
* [Georgiano](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ka-GE.md)
* [Alemão](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-de-DE.md)
* [Grego](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-gr-GR.md)
* [Híndi](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-in-HI.md)
* [Indonésio](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-id-ID.md)
* [Italiano](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-it-IT.md)
* [Japonês](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ja-JP.md)
* [Coreano](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ko-KR.md)
* [Curdo (Central)](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ckb-KU.md)
* [Persa](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-fa-IR.md)
* [Polonês](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pl-PL.md)
* [Português](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-pt-BR.md)
* [Russo](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-ru-RU.md)
* [Sérvio](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-rs-RS.md)
* [Eslovaco](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-sk-SK.md)
* [Espanhol](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-es-MX.md)
* [Turco](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-tr-TR.md)
* [Ucraniano](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-uk-UA.md)
* [Vietnamita](https://github.com/sqlmapproject/sqlmap/blob/master/doc/translations/README-vi-VN.md)