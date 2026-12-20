Información General
-------------------

Wireshark es un analizador de tráfico de red, o "sniffer", para Linux, macOS,
\*BSD y otros sistemas operativos Unix y tipo Unix, y para Windows.
Utiliza Qt, una biblioteca de interfaz gráfica de usuario, y libpcap y npcap como
bibliotecas de captura y filtrado de paquetes.

La distribución de Wireshark también incluye TShark, que es un
sniffer orientado a líneas (similar al snoop de Sun o a tcpdump) que utiliza el
mismo código de disección, lectura y escritura de archivos de captura y
filtrado de paquetes que Wireshark, y con editcap, que es un programa para leer archivos
de captura y escribir los paquetes de ese archivo de captura, posiblemente en un
formato de archivo de captura diferente, y con algunos paquetes posiblemente eliminados
de la captura.

El hogar oficial de Wireshark es https://www.wireshark.org.

La distribución más reciente se puede encontrar en el subdirectorio https://www.wireshark.org/download


Instalación
------------

El proyecto Wireshark se compila y prueba regularmente en las siguientes plataformas:

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Hay paquetes de instalación oficiales disponibles para Microsoft Windows y
macOS.

Está disponible como paquete estándar o complementario en muchos sistemas
operativos y distribuciones Linux populares, incluyendo Debian, Ubuntu, Fedora,
CentOS, RHEL, Arch, Gentoo, openSUSE, FreeBSD, DragonFly BSD, NetBSD y
OpenBSD.

Además, está disponible a través de muchos sistemas de empaquetado de
terceros, como pkgsrc, OpenCSW, Homebrew y MacPorts.

Debería funcionar en otros sistemas de tipo Unix sin demasiados problemas.

En algunos casos, la versión actual de Wireshark podría no ser compatible con tu
sistema operativo. Este es el caso de Windows XP, que es compatible con
Wireshark 1.10 y anteriores. En otros casos, el paquete estándar de
Wireshark podría simplemente estar desactualizado. Este es el caso de Solaris y HP-UX.

Se necesita Python 3 para compilar Wireshark. Se requiere AsciiDoctor para construir
la documentación, incluidas las páginas de manual. Se requieren Perl y flex
para generar parte del código fuente.

Por lo tanto, debes instalar Python 3, AsciiDoctor y GNU "flex" (el
"lex" original no funcionará) en los sistemas que carecen de ellos. Es posible que también
necesites instalar Perl.

Las instrucciones de instalación completas se pueden encontrar en el archivo INSTALL y en la
Guía del Desarrollador en https://www.wireshark.org/docs/wsdg_html_chunked/

Consulta también los archivos README._OS_ apropiados para obtener instrucciones de
instalación específicas de cada sistema operativo.

Uso
-----

Para capturar paquetes desde la red, necesitas hacer que el programa
dumpcap sea set-UID a root, o necesitas tener acceso a la
entrada apropiada bajo `/dev` si tu sistema es de este tipo (los sistemas
derivados de BSD, y sistemas como Solaris y HP-UX que admiten DLPI,
normalmente caen en esta categoría).  Aunque podría ser tentador
hacer que los ejecutables Wireshark y TShark sean setuid root, o ejecutarlos como
root, por favor no lo hagas.  El proceso de captura se ha aislado en dumpcap;
este programa simple es menos propenso a contener agujeros de seguridad y, por lo
tanto, es más seguro ejecutarlo como root.

Por favor, consulta la página de manual para obtener una descripción de cada opción de
línea de comandos y cada función de la interfaz.


Múltiples Tipos de Archivos
-------------------

Wireshark puede leer paquetes de varios tipos de archivos diferentes.  Consulta
la página de manual de Wireshark o la Guía del Usuario de Wireshark para obtener una lista de
los formatos de archivo compatibles.

Wireshark puede leer de forma transparente versiones comprimidas de cualquiera de esos archivos si
la biblioteca de compresión requerida estaba disponible cuando se compiló Wireshark.
Los formatos de compresión compatibles actualmente son:

- GZIP
- LZ4
- ZSTD

GZIP y LZ4 (cuando se utilizan bloques independientes, que es lo predeterminado) admiten
búsquedas aleatorias rápidas, lo que ofrece un rendimiento mucho mejor de la GUI en archivos grandes.
Cualquiera de estos formatos de compresión se puede desactivar en tiempo de compilación pasando
la opción correspondiente a cmake, es decir, `cmake -DENABLE_ZLIB=OFF`,
`cmake -DENABLE_LZ4=OFF` o `cmake -DENABLE_ZSTD=OFF`.

Aunque Wireshark puede leer archivos iptrace de AIX, la documentación sobre
el comando iptrace de rastreo de paquetes de AIX es escasa.  El comando `iptrace`
inicia un demonio que debes matar para detener el rastreo. Mediante
experimentación, parece que enviar una señal HUP a ese demonio iptrace
provoca un apagado controlado y se escribe un paquete completo
en el archivo de rastreo. Si se guarda un paquete parcial al final, Wireshark
se quejará al leer ese archivo, pero podrás leer todos
los demás paquetes.  Si esto ocurre, por favor informa a los desarrolladores de Wireshark
en wireshark-dev@wireshark.org; asegúrate de enviarnos una copia de ese archivo de
rastreo si es pequeño y contiene datos no confidenciales.

El soporte para productos Lucent/Ascend está limitado a la salida de rastreo de depuración
generada por las series de productos MAX y Pipeline.  Wireshark puede leer
la salida de los comandos `wandsession`, `wandisplay`, `wannext` y `wdd`.

Wireshark también puede leer la salida de rastreo de volcado de la línea de routers ISDN
"Compact Router" de Toshiba (TR-600 y TR-650). Puedes hacer telnet al router
e iniciar una sesión de volcado con `snoop dump`.

La salida de depuración L2 de CoSine también puede ser leída por Wireshark. Para obtener la salida de
depuración L2, primero entra en el modo diags y luego usa los comandos
`create-pkt-log-profile` y `apply-pkt-lozg-profile` bajo la
categoría layer-2. Para obtener más detalles sobre cómo usar estos comandos,
debes examinar el comando de ayuda con `layer-2 create ?` o `layer-2 apply ?`.

Para usar los rastreos de Lucent/Ascend, Toshiba y CoSine con Wireshark, debes
capturar la salida de rastreo en un archivo en disco.  El rastreo ocurre dentro
del router y el router no tiene forma de guardar el rastreo en un archivo por ti.
Una forma fácil de hacer esto bajo Unix es ejecutar `telnet <ascend> | tee <outfile>`.
O, si tu sistema tiene instalado el comando "script", puedes guardar
una sesión de shell, incluido telnet, en un archivo. Por ejemplo, para registrar en un archivo
llamado tracefile.out:

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~


Resolución de Nombres
---------------

Wireshark intentará usar capacidades de resolución de nombres inversa
al decodificar paquetes IPv4 e IPv6.

Si quieres desactivar la resolución de nombres mientras usas Wireshark, inicia
Wireshark con la opción `-n` para desactivar toda la resolución de nombres (incluida la
resolución de direcciones MAC y de números de puerto TCP/UDP/SMTP a nombres) o
con la opción `-N mt` para desactivar la resolución de nombres para todas las
direcciones de la capa de red (IPv4, IPv6, IPX).

Puedes hacer que esa sea la configuración predeterminada abriendo el diálogo de Preferencias
usando el elemento Preferencias en el menú Editar, seleccionando "Name resolution",
desactivando las opciones de resolución de nombres apropiadas y haciendo clic en "OK".


SNMP
----

Wireshark puede hacer una decodificación básica de paquetes SNMP; también puede usar
la biblioteca libsmi para hacer una decodificación más sofisticada leyendo archivos MIB
y usando la información de esos archivos para mostrar los OID y
los valores de las vinculaciones de variables de una manera más amigable.  CMake determinará
automáticamente si tienes la biblioteca libsmi en tu sistema.  Si
tienes la biblioteca libsmi pero _no_ quieres que Wireshark la use, puedes ejecutar
cmake con la opción `-DENABLE_SMI=OFF`.

Cómo Reportar un Error
-------------------

Wireshark está en desarrollo constante, por lo que es posible que encuentres un error al usarlo. Por favor, reporta los errores en https://gitlab.com/wireshark/wireshark/-/issues.
Asegúrate de incluir en el reporte del error:

1. La información completa de la compilación del elemento "About Wireshark"
   en el menú de Ayuda o la salida de `wireshark -v` para
   errores de Wireshark, y la salida de `tshark -v` para errores de TShark;

2. Si el error ocurrió en Linux, la distribución de Linux que estabas
   usando, y la versión de esa distribución;

3. El comando que usaste para invocar a Wireshark, si ejecutaste
   Wireshark desde la línea de comandos, o TShark, si ejecutaste
   TShark, y la secuencia de operaciones que realizaste que
   provocó que apareciera el error.

Si el error se produce con un archivo de rastreo en particular, por favor asegúrate de
adjuntar al reporte del error un archivo de rastreo junto con la descripción del error.  Si el
archivo de rastreo contiene información confidencial (por ejemplo, contraseñas), entonces por favor
no lo envíes.

Si Wireshark se cerró abruptamente con un 'segmentation violation', 'bus error',
'abort', u otro error que produce un archivo de volcado de núcleo UNIX, puedes
ayudar mucho a los desarrolladores si tienes un depurador instalado.  Un rastreo
de pila se puede obtener usando tu depurador ('gdb' en este ejemplo),
el binario de wireshark y el archivo de núcleo resultante.  Aquí hay un ejemplo de
cómo usar el comando 'backtrace' de gdb para hacerlo.

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

El archivo de volcado de núcleo puede llamarse "wireshark.core" en lugar de "core" en
algunas plataformas (por ejemplo, los sistemas BSD).  Si obtuviste un volcado de núcleo con
TShark en lugar de con Wireshark, usa "tshark" como primer argumento del
depurador; el volcado de núcleo puede llamarse "tshark.core".

Licencia
-------

Wireshark se distribuye bajo la GNU GPLv2. Consulta el archivo COPYING para
obtener el texto completo de la licencia. En caso de duda, el texto completo es la parte
legalmente vinculante. Estas notas son solo para facilitar las cosas a las personas que no
están familiarizadas con la GPLv2.

No hay restricciones sobre su uso. Hay restricciones sobre su distribución
en forma de código fuente o binaria.

La mayor parte de Wireshark está cubierta por una licencia "GPL versión 2 o posterior".
Algunos archivos están cubiertos por licencias diferentes compatibles con
la GPLv2.

Como excepción notable, algunas utilidades distribuidas con el código fuente de Wireshark están
cubiertas por otras licencias que no son en sí mismas directamente compatibles con la
GPLv2. Esto está bien, ya que solo las herramientas en sí tienen esa licencia; la
salida de las herramientas no se considera una obra derivada y, por lo tanto, puede tener
licencia de forma segura para su uso por Wireshark. Una selección incompleta de estas herramientas incluye:
 - la utilidad pidl (tools/pidl) tiene licencia GPLv3+.

Partes de Wireshark pueden compilarse y distribuirse como bibliotecas. Estas
partes siguen estando cubiertas por la GPL, y NO por la Lesser General Public
License ni por ninguna otra licencia.

Si integras todo o parte de Wireshark en tu propia aplicación y
optas por publicarla o liberarla, entonces el trabajo combinado debe liberarse bajo
los términos de la GPLv2.


Aviso Legal
----------

No hay garantía, expresa o implícita, asociada con este producto.
Úsalo bajo tu propio riesgo.


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>
