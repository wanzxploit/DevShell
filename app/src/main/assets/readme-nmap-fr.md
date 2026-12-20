Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap est distribué sous une licence personnalisée, qui est basée sur la GPLv2
(mais n'en est pas compatible). La licence Nmap autorise une utilisation
gratuite par les utilisateurs finaux, et nous proposons également une licence
commerciale aux entreprises qui souhaitent redistribuer la technologie Nmap
avec leurs produits. Consultez [Copyright et licence de Nmap](https://nmap.org/book/man-legal.html)
pour tous les détails.

La dernière version de ce logiciel ainsi que les installateurs binaires pour
Windows, macOS et Linux (RPM) sont disponibles sur
[Nmap.org](https://nmap.org/download.html)

La documentation complète est également disponible
[sur le site Nmap.org](https://nmap.org/docs.html).

Les questions et suggestions peuvent être envoyées à
[la liste de diffusion Nmap-dev](https://nmap.org/mailman/listinfo/dev).

Installation
----------
Idéalement, vous devriez pouvoir simplement taper :

    ./configure
    make
    make install

Pour des notes bien plus détaillées sur la compilation, l'installation et la
suppression, lisez le [Guide d'installation de Nmap](https://nmap.org/book/install.html)
sur Nmap.org.

Utilisation de Nmap
----------
Nmap possède de nombreuses fonctionnalités, mais il est très simple de
commencer : il suffit de lancer `nmap scanme.nmap.org`. L'exécution de `nmap`
sans aucun paramètre affiche une liste utile des options les plus courantes,
qui sont abordées en détail dans [la page de manuel](https://nmap.org/book/man.html).
Les utilisateurs qui préfèrent une interface graphique peuvent utiliser
[le front-end Zenmap](https://nmap.org/zenmap/) inclus.

Contribuer
------------
Les informations sur le signalement de bugs et la contribution au projet Nmap
se trouvent dans les fichiers [HACKING](HACKING) et [CONTRIBUTING.md](CONTRIBUTING.md).