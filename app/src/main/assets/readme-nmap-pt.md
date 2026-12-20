Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

O Nmap é distribuído sob uma licença personalizada, que é baseada na GPLv2 (mas não compatível com ela). A licença do Nmap permite o uso gratuito pelos usuários finais, e também oferecemos uma licença comercial para empresas que desejam redistribuir a tecnologia do Nmap junto com seus produtos. Consulte [Copyright e Licenciamento do Nmap](https://nmap.org/book/man-legal.html) para obter todos os detalhes.

A versão mais recente deste software, bem como os instaladores binários para Windows, macOS e Linux (RPM), estão disponíveis em [Nmap.org](https://nmap.org/download.html)

A documentação completa também está disponível [no site do Nmap.org](https://nmap.org/docs.html).

Perguntas e sugestões podem ser enviadas para
[a lista de e-mails Nmap-dev](https://nmap.org/mailman/listinfo/dev).

Instalação
----------
Idealmente, você deveria poder simplesmente digitar:

    ./configure
    make
    make install

Para notas muito mais detalhadas sobre compilação, instalação e remoção, leia o [Guia de Instalação do Nmap](https://nmap.org/book/install.html) em Nmap.org.

Usando o Nmap
----------
O Nmap tem muitos recursos, mas começar é tão fácil quanto executar `nmap scanme.nmap.org`. Executar o `nmap` sem nenhum parâmetro fornecerá uma lista útil das opções mais comuns, que são discutidas em profundidade em [a página de manual (man page)](https://nmap.org/book/man.html). Usuários que preferem uma interface gráfica podem usar o [front-end Zenmap](https://nmap.org/zenmap/) incluído.

Contribuindo
------------
Informações sobre como relatar bugs e contribuir com o projeto Nmap podem ser encontradas nos arquivos [HACKING](HACKING) e [CONTRIBUTING.md](CONTRIBUTING.md).