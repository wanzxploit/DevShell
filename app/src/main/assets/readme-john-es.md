[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

Esta es la versión "jumbo" mejorada por la comunidad de John the Ripper.
Contiene una gran cantidad de código, documentación y datos aportados por los
desarrolladores de jumbo y por la comunidad de usuarios.  Es fácil añadir
código nuevo a jumbo, y los requisitos de calidad son bajos, aunque últimamente
hemos empezado a someter todas las contribuciones a bastantes pruebas automatizadas.
Esto significa que obtienes mucha funcionalidad que no es necesariamente
"madura", lo que a su vez significa que los errores en este código son de esperarse.

La página principal de John the Ripper es:

https://www.openwall.com/john/

Si tienes algún comentario sobre esta versión o sobre JtR en general, por favor
únete a la lista de correo john-users y publica ahí:

https://www.openwall.com/lists/john-users/

Para contribuciones a John the Ripper jumbo, por favor usa los pull requests en
GitHub:

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

A continuación se incluye la documentación básica del núcleo de John the Ripper.

---

##	Crackeador de contraseñas John the Ripper.

John the Ripper es un crackeador de contraseñas rápido, disponible actualmente
para muchas variantes de Unix, macOS, Windows, DOS, BeOS y OpenVMS (esta última
requiere un parche aportado).  Su propósito principal es detectar contraseñas
Unix débiles.  Además de varios tipos de hashes de contraseñas crypt(3) que se
encuentran con mayor frecuencia en varias variantes de Unix, se admiten de fábrica
los hashes Kerberos/AFS y LM de Windows, así como los tripcodes basados en DES, más
cientos de hashes y cifrados adicionales en las versiones "-jumbo".


##	Cómo instalar.

Consulta [INSTALL](doc/INSTALL) para obtener información sobre cómo instalar John en tu sistema.


##	Cómo usar.

Para ejecutar John, necesitas proporcionarle algunos archivos de contraseñas y,
opcionalmente, especificar un modo de crackeo, así, usando el orden predeterminado
de los modos y asumiendo que "passwd" es una copia de tu archivo de contraseñas:

	john passwd

o, para restringirlo solo al modo de lista de palabras (wordlist), pero permitiendo el uso
de reglas de transformación de palabras (mangling rules):

	john --wordlist=password.lst --rules passwd

Las contraseñas crackeadas se imprimirán en la terminal y se guardarán en el
archivo llamado $JOHN/john.pot (en la documentación y en el
archivo de configuración de John, "$JOHN" se refiere al "directorio de
inicio" de John; qué directorio es en realidad depende de cómo instalaste
John).  El archivo $JOHN/john.pot también se usa para no cargar los hashes
de contraseñas que ya crackeaste cuando ejecutes John la próxima vez.

Para recuperar las contraseñas crackeadas, ejecuta:

	john --show passwd

Mientras crackea, puedes presionar cualquier tecla para ver el estado, o 'q' o Ctrl-C para
abortar la sesión guardando su estado en un archivo ($JOHN/john.rec por
predeterminado).  Si presionas Ctrl-C por segunda vez antes de que John haya
tenido la oportunidad de completar el manejo de tu primer Ctrl-C, John abortará
inmediatamente sin guardar.  De forma predeterminada, el estado también se guarda cada
10 minutos para permitir la recuperación en caso de un fallo.

Para continuar una sesión interrumpida, ejecuta:

	john --restore

Estas son solo las cosas más esenciales que puedes hacer con John.  Para
obtener una lista completa de las opciones de línea de comandos y ejemplos de uso
más complicados, debes consultar OPTIONS y EXAMPLES, respectivamente.

Ten en cuenta que las distribuciones "binarias" (precompiladas) de John pueden
incluir ejecutables alternativos en lugar de solo "john".  Es posible que necesites
elegir el ejecutable que mejor se adapte a tu sistema, por ejemplo "john-omp" para
aprovechar múltiples CPU y/o núcleos de CPU.


##	Características.

John the Ripper está diseñado para ser a la vez rico en funciones y rápido.  Combina
varios modos de crackeo en un solo programa y es totalmente
configurable para tus necesidades particulares (incluso puedes definir un
modo de crackeo personalizado usando el compilador integrado que admite un subconjunto de C).
Además, John está disponible para varias plataformas diferentes, lo que te permite
usar el mismo crackeador en todas partes (incluso puedes continuar una
sesión de crackeo que iniciaste en otra plataforma).

De fábrica, John admite (y autodetecta) los siguientes tipos de hashes Unix
crypt(3): basado en DES tradicional, "bigcrypt", basado en DES extendido de BSDI,
basado en MD5 de FreeBSD (también usado en Linux y en Cisco IOS), y
basado en Blowfish de OpenBSD (ahora también usado en algunas distribuciones de Linux y
admitido por las versiones recientes de Solaris).  También se admiten de fábrica
los hashes Kerberos/AFS y LM de Windows (basados en DES), así como los
tripcodes basados en DES.

Cuando se ejecuta en distribuciones de Linux con glibc 2.7+, John 1.7.6+
además admite (y autodetecta) los hashes SHA-crypt (que son
realmente usados por las versiones recientes de Fedora y Ubuntu), con
paralelización OpenMP opcional (requiere GCC 4.2+, hay que habilitarlo explícitamente
en tiempo de compilación descomentando la línea OMPFLAGS apropiada cerca
del principio del Makefile).

De manera similar, cuando se ejecuta en versiones recientes de Solaris, John 1.7.6+
admite y autodetecta los hashes SHA-crypt y SunMD5, también con
paralelización OpenMP opcional (requiere GCC 4.2+ o una versión reciente de Sun Studio,
hay que habilitarlo explícitamente en tiempo de compilación descomentando la
línea OMPFLAGS apropiada cerca del principio del Makefile y en tiempo de ejecución
estableciendo la variable de entorno OMP_NUM_THREADS al número
deseado de hilos).

Las versiones "-jumbo" añaden soporte para cientos de tipos adicionales de hashes
y cifrados, incluidas implementaciones integradas rápidas de SHA-crypt y SunMD5,
los hashes de contraseñas NTLM de Windows (basados en MD4), varios hashes de contraseñas
de usuario de macOS y Mac OS X, hashes rápidos como raw MD5, SHA-1, SHA-256 y
SHA-512 (que muchas "aplicaciones web" han usado erróneamente históricamente para
contraseñas), varios otros hashes de contraseñas de "aplicaciones web", varios hashes de contraseñas
de servidores SQL y LDAP, y muchos otros tipos de hashes, así
como muchas cosas que no son hashes, como claves privadas SSH, archivos skeykeys de S/Key,
TGTs de Kerberos, sistemas de archivos cifrados como los archivos .dmg de macOS y
"sparse bundles", archivos comprimidos cifrados como ZIP (PKZIP clásico y
WinZip/AES), RAR y 7z, archivos de documentos cifrados como PDF y
Microsoft Office, y estos son solo algunos ejemplos.  Para cargar algunos de
estos archivos más grandes para crackearlos, primero se debe usar el programa *2john
incluido correspondiente, y luego alimentar su salida a JtR -jumbo.


##	Interfaz Gráfica de Usuario (GUI).

Existe una GUI oficial para John the Ripper: Johnny.

A pesar de que Johnny está orientado al núcleo de JtR, se supone que toda la funcionalidad
básica funciona en todas las versiones, incluida la jumbo.

Johnny es un programa separado, por lo que necesitas tener John the Ripper
instalado para poder usarlo.

Más información sobre Johnny y sus versiones está en la wiki:

https://openwall.info/wiki/john/johnny


##	Documentación.

El resto de la documentación se encuentra en archivos separados, listados aquí en
el orden de lectura recomendado:

* [INSTALL](doc/INSTALL) - instrucciones de instalación
* [OPTIONS](doc/OPTIONS) - opciones de línea de comandos y utilidades adicionales
* [MODES](doc/MODES) - modos de crackeo: qué son
* [CONFIG](doc/CONFIG) (*) - cómo personalizar
* [RULES](doc/RULES) (*) - sintaxis de las reglas de wordlist
* [EXTERNAL](doc/EXTERNAL) (*) - definición de un modo externo
* [EXAMPLES](doc/EXAMPLES) - ejemplos de uso - muy recomendado
* [FAQ](doc/FAQ) - adivina
* [CHANGES](doc/CHANGES) (*) - historial de cambios
* [CONTACT](doc/CONTACT) (*) - cómo contactar al autor o de otro modo obtener soporte
* [CREDITS](doc/CREDITS) (*) - créditos
* [LICENSE](doc/LICENSE) - derechos de autor y términos de licencia
* [COPYING](doc/COPYING) - GNU GPL versión 2, referenciada por LICENSE arriba

(*) la mayoría de los usuarios pueden saltarse estas con seguridad.

Hay muchos archivos de documentación adicionales en el directorio "doc"
de jumbo, que también te interesará explorar.

¡Feliz lectura!
