Nmap [![Build Status](https://github.com/nmap/nmap/actions/workflows/build.yml/badge.svg)](https://github.com/nmap/nmap/actions/workflows/build.yml)
====

Nmap se distribuye bajo una licencia personalizada, que está basada en (pero no es
compatible con) la GPLv2. La licencia de Nmap permite el uso gratuito por parte de
los usuarios finales, y también ofrecemos una licencia comercial para las empresas
que deseen redistribuir la tecnología de Nmap con sus productos. Consulta
[Derechos de autor y licencias de Nmap](https://nmap.org/book/man-legal.html)
para ver todos los detalles.

La última versión de este software, así como los instaladores binarios para Windows,
macOS y Linux (RPM), están disponibles en
[Nmap.org](https://nmap.org/download.html)

También está disponible la documentación completa
[en el sitio web de Nmap.org](https://nmap.org/docs.html).

Las preguntas y sugerencias pueden enviarse a
[la lista de correo Nmap-dev](https://nmap.org/mailman/listinfo/dev).

Instalación
----------
Idealmente, deberías poder simplemente escribir:

    ./configure
    make
    make install

Para notas mucho más detalladas sobre la compilación, la instalación y la desinstalación, lee la
[Guía de instalación de Nmap](https://nmap.org/book/install.html) en Nmap.org.

Uso de Nmap
----------
Nmap tiene muchas características, pero empezar es tan fácil como ejecutar `nmap
scanme.nmap.org`. Ejecutar `nmap` sin ningún parámetro mostrará una lista útil
de las opciones más comunes, que se analizan en profundidad en [la página
del manual](https://nmap.org/book/man.html). Los usuarios que prefieran una interfaz
gráfica pueden usar el [front-end Zenmap](https://nmap.org/zenmap/) incluido.

Contribuir
----------
La información sobre cómo reportar errores y contribuir al proyecto Nmap se puede
encontrar en los archivos [HACKING](HACKING) y [CONTRIBUTING.md](CONTRIBUTING.md).