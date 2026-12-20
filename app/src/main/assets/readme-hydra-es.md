
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       Many modules were written by David (dot) Maciejak @ gmail (dot) com
                 BFG code by Jan Dlabal <dlabaljan@gmail.com>

  		    Licenciado bajo AGPLv3 (ver archivo LICENSE)

           Por favor, no lo uses en organizaciones militares o de
                  servicios secretos, ni con fines ilegales.
      (Este es el deseo del autor y no es vinculante. Mucha gente que
       trabaja en estas organizaciones no le importan las leyes ni la
          ética de todos modos. No eres de "los buenos" si ignoras
                            esto.)

         NOTA: No, ¡esto no pretende ser un documento markdown! ¡old school!


Hydra en su estado más actual de GitHub se puede descargar directamente vía Docker:
```
docker pull vanhauser/hydra
```


INTRODUCCIÓN
------------
El número uno de los mayores agujeros de seguridad son las contraseñas, como
demuestra cada estudio de seguridad de contraseñas.
Esta herramienta es un código de prueba de concepto para dar a investigadores y
consultores de seguridad la posibilidad de mostrar lo fácil que sería obtener
acceso no autorizado a un sistema de forma remota.

¡ESTA HERRAMIENTA ES SOLO PARA FINES LEGALES!

Ya existen varias herramientas de hacking de logins disponibles; sin embargo,
ninguna de ellas soporta más de un protocolo para atacar ni soporta
conexiones paralelizadas.

Se probó que compila limpiamente en Linux, Windows/Cygwin, Solaris,
FreeBSD/OpenBSD, QNX (Blackberry 10) y MacOS.

Actualmente, esta herramienta soporta los siguientes protocolos:
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 y v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC y XMPP.

Sin embargo, el motor de módulos para nuevos servicios es muy sencillo, por lo
que no pasará mucho tiempo hasta que se soporten aún más servicios.
¡¡Se agradece enormemente tu ayuda para escribir, mejorar o corregir módulos!! :-)



DÓNDE CONSEGUIRLO
------------
Siempre puedes encontrar la versión de producción/release más reciente de Hydra en su
página de proyecto en https://github.com/vanhauser-thc/thc-hydra/releases
Si te interesa el estado actual del desarrollo, el repositorio público de
desarrollo está en GitHub:
  svn co https://github.com/vanhauser-thc/thc-hydra
 o
  git clone https://github.com/vanhauser-thc/thc-hydra
Usa la versión de desarrollo bajo tu propio riesgo. Contiene nuevas
funcionalidades y nuevos errores. ¡Las cosas podrían no funcionar!

Alternativamente (y más fácil), puedes descargarlo como contenedor Docker:
```
docker pull vanhauser/hydra
```


CÓMO COMPILAR
--------------
Para configurar, compilar e instalar Hydra, simplemente escribe:

```
./configure
make
make install
```

Si quieres el módulo SSH, tienes que configurar libssh (¡no libssh2!) en tu
sistema, consíguelo en https://www.libssh.org; para soporte de ssh v1 también
necesitas añadir la opción "-DWITH_SSH1=On" en la línea de comandos de cmake.
IMPORTANTE: Si compilas en macOS, debes hacer esto - no instales libssh vía Homebrew.

Si usas Ubuntu/Debian, esto instalará las librerías complementarias necesarias
para algunos módulos opcionales (ten en cuenta que algunas podrían no estar
disponibles en tu distribución):

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

Esto habilita todos los módulos y características opcionales excepto Oracle,
SAP R/3, NCP y el protocolo de archivos de Apple - los cuales tendrás que
descargar e instalar desde los sitios web del proveedor.

Para todas las demás variantes de Linux y sistemas basados en BSD, usa el
instalador de software del sistema y busca librerías con nombres similares,
como en el comando de arriba. En todos los demás casos, tendrás que descargar
todas las librerías de código fuente y compilarlas manualmente.



PLATAFORMAS SOPORTADAS
-------------------
- Todas las plataformas UNIX (Linux, *BSD, Solaris, etc.)
- MacOS (básicamente un clon de BSD)
- Windows con Cygwin (tanto IPv4 como IPv6)
- Sistemas móviles basados en Linux, MacOS o QNX (p. ej. Android, iPhone, Blackberry 10, Zaurus, iPaq)



CÓMO USAR
----------
Si solo escribes `hydra`, verás un breve resumen de las opciones importantes
disponibles.
Escribe `./hydra -h` para ver todas las opciones de línea de comandos disponibles.

Ten en cuenta que NO se incluye ningún archivo de logins/contraseñas. Genéralos
tú mismo. Sin embargo, hay una lista de contraseñas por defecto; usa
"dpl4hydra.sh" para generar una lista.

Para usuarios de Linux, hay una GUI GTK disponible; prueba `./xhydra`

Para el uso por línea de comandos, la sintaxis es la siguiente:
 Para atacar un objetivo o una red, puedes usar el nuevo estilo "://":
  hydra [algunas opciones de línea de comandos] PROTOCOLO://OBJETIVO:PUERTO/OPCIONES-DE-MÓDULO
 El modo antiguo también puede usarse para esto y, además, si quieres
 especificar tus objetivos desde un archivo de texto; *debes* usar este:

```
hydra [algunas opciones de línea de comandos] [-s PUERTO] OBJETIVO PROTOCOLO [OPCIONES-DE-MÓDULO]
```

Mediante las opciones de línea de comandos, especificas qué logins probar, qué
contraseñas, si se debe usar SSL, cuántas tareas paralelas se usarán para el
ataque, etc.

PROTOCOLO es el protocolo que quieres usar para atacar; p. ej., ftp, SMTP,
http-get y muchos otros están disponibles
OBJETIVO es el objetivo que quieres atacar
OPCIONES-DE-MÓDULO son valores opcionales que son especiales para cada módulo de PROTOCOLO

PRIMERO - selecciona tu objetivo
 Tienes tres opciones para especificar el objetivo que quieres atacar:
 1. Un único objetivo en la línea de comandos: simplemente pon la dirección IP o DNS
 2. Un rango de red en la línea de comandos: especificación CIDR como "192.168.0.0/24"
 3. Una lista de hosts en un archivo de texto: una línea por entrada (ver abajo)

SEGUNDO - selecciona tu protocolo
 Trata de evitar telnet, ya que no es fiable para detectar un intento de login
correcto o falso.
 Usa un escáner de puertos para ver qué protocolos están habilitados en el objetivo.

TERCERO - comprueba si el módulo tiene parámetros opcionales
  hydra -U PROTOCOLO
  p. ej. hydra -U smtp

CUARTO - el puerto de destino
  Esto es opcional; si no se suministra ningún puerto, se usa el puerto común
por defecto del PROTOCOLO.
  Si especificas usar SSL (opción "-S"), se usa por defecto el puerto común SSL.


Si usas la notación "://", debes usar los corchetes "[" "]" si quieres
suministrar direcciones IPv6 o notaciones CIDR ("192.168.0.0/24") para atacar:
  hydra [algunas opciones de línea de comandos] ftp://[192.168.0.0/24]/
  hydra [algunas opciones de línea de comandos] -6 smtps://[2001:db8::1]/NTLM

Ten en cuenta que todo lo que hace Hydra es solo IPv4!
Si quieres atacar direcciones IPv6, debes añadir la opción de línea de comandos "-6".
¡Todos los ataques serán entonces solo IPv6!

Si quieres suministrar tus objetivos vía un archivo de texto, no puedes usar la
notación ://, sino que debes usar el estilo antiguo y suministrar el protocolo
(y las opciones del módulo):
  hydra [algunas opciones de línea de comandos] -M targets.txt ftp
También puedes suministrar el puerto para cada entrada de objetivo añadiendo
":<puerto>" después de una entrada de objetivo en el archivo, p. ej.:

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

Ten en cuenta que si quieres atacar objetivos IPv6, debes suministrar la opción
-6 y *debes* poner las direcciones IPv6 entre corchetes en el archivo(¡!) así:

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

LOGINS Y CONTRASEÑAS
--------------------
Tienes muchas opciones sobre cómo atacar con logins y contraseñas
Con -l para el login y -p para la contraseña, le dices a Hydra que este es el
único login y/o contraseña a probar.
Con -L para logins y -P para contraseñas, suministras archivos de texto con las
entradas.
p. ej.:

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

Además, puedes probar contraseñas basadas en el login mediante la opción "-e".
La opción "-e" tiene tres parámetros:

```
s - probar el login como contraseña
n - probar una contraseña vacía
r - invertir el login y probarlo como contraseña
```

Si quieres, p. ej., probar "el login como contraseña" y "contraseña vacía",
especificas "-e sn" en la línea de comandos.

Pero hay dos modos más para probar contraseñas además de -p/-P:
Puedes usar un archivo de texto donde un par login y contraseña está separado
por dos puntos, p. ej.:

```
admin:password
test:test
foo:bar
```

Este es un listado de estilo de cuentas por defecto común que también es
generado por el generador de archivos de cuentas por defecto dpl4hydra.sh
suministrado con Hydra.
Usas tal archivo de texto con la opción -C - ten en cuenta que en este modo no
puedes usar las opciones -l/-L/-p/-P (sin embargo -e nsr sí puedes).
Ejemplo:

```
hydra -C default_accounts.txt ftp://localhost/
```

Y finalmente, hay un modo de fuerza bruta con la opción -x (que no puedes usar
con -p/-P/-C):

```
-x longitud_mínima:longitud_máxima:juego_de_caracteres
```

La definición del juego de caracteres es `a` para letras minúsculas, `A` para
letras mayúsculas, `1` para números y para cualquier otra cosa, lo que
suministres es su representación real.
Ejemplos:

```
-x 1:3:a genera contraseñas de longitud 1 a 3 con todas las letras minúsculas
-x 2:5:/ genera contraseñas de longitud 2 a 5 que contienen solo barras
-x 5:8:A1 genera contraseñas de longitud 5 a 8 con mayúsculas y números
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v genera contraseñas de longitud 3 con los 95 caracteres, y con detalle (verbose).
```

Ejemplo:

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

OPCIONES ESPECIALES PARA MÓDULOS
---------------------------
Mediante el tercer parámetro de línea de comandos (SERVICIO DEL OBJETIVO OPCIONAL)
o la opción de línea de comandos -m, puedes pasar una opción a un módulo.
Muchos módulos lo usan; ¡algunos lo requieren!

Para ver la opción especial de un módulo, escribe:

  hydra -U <módulo>

p. ej.

  ./hydra -U http-post-form

Las opciones especiales se pueden pasar vía el parámetro -m, como 3ª opción de
línea de comandos o en el formato servicio://objetivo/opción.

Ejemplos (todos son equivalentes):

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

RESTAURAR UNA SESIÓN ABORTADA/INTERRUMPIDA
------------------------------------
Cuando Hydra es abortado con Control-C, eliminado (killed) o se cae, deja un
archivo "hydra.restore" detrás, que contiene toda la información necesaria para
restaurar la sesión. Este archivo de sesión se escribe cada 5 minutos.
NOTA: el archivo hydra.restore NO puede copiarse a una plataforma diferente
(p. ej. de little endian a big endian, o de Solaris a AIX)

CÓMO ESCANEAR/ROMPER A TRAVÉS DE UN PROXY
------------------------------
La variable de entorno HYDRA_PROXY_HTTP define el proxy web (esto funciona
solo para los servicios HTTP!).
La siguiente sintaxis es válida:

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

El último ejemplo es un archivo de texto que contiene hasta 64 proxies (en el
mismo formato de definición que los otros ejemplos).

Para todos los demás servicios, usa la variable HYDRA_PROXY para escanear/romper.
Usa la misma sintaxis. p. ej.:

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

por ejemplo:

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

CONSEJOS ADICIONALES
----------------
* Ordena tus archivos de contraseñas por probabilidad y usa la opción -u para
  encontrar contraseñas mucho más rápido!
* ¡Haz uniq a tus archivos de diccionario! Esto puede ahorrarte mucho tiempo :-)
    cat words.txt | sort | uniq > dictionary.txt
* Si sabes que el objetivo usa una política de contraseñas (permitiendo a los
  usuarios elegir solo una contraseña con una longitud mínima de 6, que
  contenga al menos una letra y un número, etc.) usa la herramienta
  pw-inspector, que viene junto con el paquete hydra, para reducir la lista de
  contraseñas:
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


SALIDA DE RESULTADOS
--------------

Los resultados se muestran en stdio junto con la otra información. Mediante la
opción de línea de comandos -o, los resultados también pueden escribirse en un
archivo. Usando -b, se puede especificar el formato de la salida. Actualmente,
se soportan:

* `text`   - formato de texto plano
* `jsonv1` - datos JSON usando la versión 1.x del esquema (definido abajo).
* `json`   - datos JSON usando la última versión del esquema; actualmente, solo
             existe la versión 1.

Si se usa salida JSON, el archivo de resultados podría no ser JSON válido si
hay errores graves al arrancar Hydra.


Esquema JSON
-----------
Aquí hay un ejemplo de la salida JSON. Notas sobre algunos de los campos:

* `errormessages` - un array de cero o más cadenas que normalmente se imprimen
   en stderr al final de la ejecución de Hydra. El texto es muy libre.
* `success` - indicación de si Hydra se ejecutó correctamente sin errores
   (**NO** si se detectaron contraseñas). Este parámetro es el valor JSON
   `true` o `false` dependiendo de la finalización.
* `quantityfound` - Cuántas combinaciones de usuario+contraseña se
   descubrieron.
* `jsonoutputversion` - Versión del esquema, 1.00, 1.01, 1.11, 2.00, 2.03,
   etc. Hydra hará que la segunda tupla de la versión sea siempre de dos
   dígitos para facilitar el trabajo a los procesadores posteriores (a
   diferencia de v1.1 vs v1.10). Las versiones a nivel menor son aditivas, por
   lo que 1.02 contendrá más campos que la versión 1.00 y será retrocompatible.
   La versión 2.x romperá algo de la salida de la versión 1.x.

Ejemplo de la versión 1.00:
```
{
    "errormessages": [
        "[ERROR] Error Message of Something",
        "[ERROR] Another Message",
        "These are very free form"
    ],
    "generator": {
        "built": "2021-03-01 14:44:22",
        "commandline": "hydra -b jsonv1 -o results.json ... ...",
        "jsonoutputversion": "1.00",
        "server": "127.0.0.1",
        "service": "http-post-form",
        "software": "Hydra",
        "version": "v8.5"
    },
    "quantityfound": 2,
    "results": [
        {
            "host": "127.0.0.1",
            "login": "bill@example.com",
            "password": "bill",
            "port": 9999,
            "service": "http-post-form"
        },
        {
            "host": "127.0.0.1",
            "login": "joe@example.com",
            "password": "joe",
            "port": 9999,
            "service": "http-post-form"
        }
    ],
    "success": false
}
```


VELOCIDAD
-----
Mediante la característica de paralelización, esta herramienta de crackeo de
contraseñas puede ser muy rápida; sin embargo, depende del protocolo. Los más
rápidos son generalmente POP3 y FTP.
¡Experimenta con la opción de tareas (-t) para acelerar las cosas! Cuanto más
alto - más rápido ;-) (pero demasiado alto - y deshabilita el servicio)



ESTADÍSTICAS
----------
Ejecutado contra un SuSE Linux 7.2 en localhost con un "-C ARCHIVO" que contiene
295 entradas (294 intentos de logins inválidos, 1 válido). Cada prueba se
ejecutó tres veces (solo para "1 tarea" una sola vez) y se anotó el promedio.

```
			P A R A L L E L    T A S K S
SERVICE	1	4	8	16	32	50	64	100	128
------- --------------------------------------------------------------------
telnet	23:20	5:58	2:58	1:34	1:05	0:33	0:45*	0:25*	0:55*
ftp	45:54	11:51	5:54	3:06	1:25	0:58	0:46	0:29	0:32
pop3	92:10	27:16	13:56	6:42	2:55	1:57	1:24	1:14	0:50
imap	31:05	7:41	3:51	1:58	1:01	0:39	0:32	0:25	0:21
```

(*)
Nota: los tiempos de telnet pueden ser MUY diferentes para 64 a 128 tareas!
p. ej. con 128 tareas, ejecutándose cuatro veces, resultaron tiempos entre 28
y 97 segundos!
La razón de esto es desconocida...

intentos por tarea (redondeados hacia arriba):

  295	74	38	19	10	6	5	3	3

intentos posibles por conexión (depende del software y la configuración del servidor):

  telnet	4
	ftp	6
	pop3	1
	imap	3



ERRORES Y CARACTERÍSTICAS
---------------
Hydra:
Envíame un correo a mí o a David si encuentras errores o si has escrito un
módulo nuevo.
vh@thc.org (y pon "antispam" en la línea de asunto)


Deberías usar PGP para cifrar los correos a vh@thc.org :

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
