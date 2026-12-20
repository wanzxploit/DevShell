
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       Viele Module wurden von David (dot) Maciejak @ gmail (dot) com geschrieben
                 BFG-Code von Jan Dlabal <dlabaljan@gmail.com>

  		    Lizenziert unter AGPLv3 (siehe LICENSE-Datei)

           Bitte nicht in Militär- oder Geheimdienstorganisationen
                        oder für illegale Zwecke einsetzen.
      (Dies ist der Wunsch des Autors und nicht rechtsverbindlich. Viele Menschen,
       die in diesen Organisationen arbeiten, scheren sich ohnehin nicht um
        Gesetze und Ethik. Du gehörst nicht zu den „Guten", wenn du das ignorierst.)

           HINWEIS: Nein, das soll kein Markdown-Dokument sein! Old School!


Hydra im aktuellsten GitHub-Zustand kann direkt über Docker heruntergeladen werden:
```
docker pull vanhauser/hydra
```


EINLEITUNG
------------
Die Nummer eins unter den größten Sicherheitslücken sind Passwörter, wie jede
Sicherheitsstudie zu Passwörtern zeigt.
Dieses Tool ist ein Proof-of-Concept-Code, um Forschern und Sicherheitsberatern
die Möglichkeit zu geben zu zeigen, wie einfach es wäre, sich aus der Ferne
unbefugten Zugang zu einem System zu verschaffen.

DIESES TOOL IST AUSSCHLIESSLICH FÜR LEGALE ZWECKE BESTIMMT!

Es gibt bereits mehrere Login-Hacker-Tools; keines davon unterstützt jedoch
mehr als ein Protokoll zum Angreifen oder parallelisierte Verbindungen.

Es wurde getestet und kompiliert fehlerfrei unter Linux, Windows/Cygwin, Solaris,
FreeBSD/OpenBSD, QNX (Blackberry 10) und MacOS.

Derzeit unterstützt dieses Tool die folgenden Protokolle:
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 und v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC und XMPP.

Die Modul-Engine für neue Dienste ist jedoch sehr einfach, sodass es nicht lange
dauern wird, bis noch weitere Dienste unterstützt werden.
Deine Hilfe beim Schreiben, Verbessern oder Korrigieren von Modulen ist sehr
willkommen!! :-)



WOHER BEZIEHEN
------------
Du findest die neueste Release-/Produktionsversion von Hydra immer auf der
Projektseite unter https://github.com/vanhauser-thc/thc-hydra/releases
Wenn dich der aktuelle Entwicklungsstand interessiert: Das öffentliche
Entwicklungsrepository liegt auf GitHub:
  svn co https://github.com/vanhauser-thc/thc-hydra
 oder
  git clone https://github.com/vanhauser-thc/thc-hydra
Verwende die Entwicklungsversion auf eigenes Risiko. Sie enthält neue Funktionen
und neue Bugs. Unter Umständen funktioniert nicht alles!

Alternativ (und einfacher) kannst du es als Docker-Container beziehen:
```
docker pull vanhauser/hydra
```


WIE KOMPILIEREN
--------------
Um Hydra zu konfigurieren, zu kompilieren und zu installieren, tippe einfach:

```
./configure
make
make install
```

Wenn du das SSH-Modul willst, musst du libssh (nicht libssh2!) auf deinem
System einrichten; du bekommst es unter https://www.libssh.org; für SSH-v1-Unterstützung
musst du zusätzlich die Option "-DWITH_SSH1=On" in die CMake-Kommandozeile aufnehmen.
WICHTIG: Wenn du unter macOS kompilierst, musst du das so machen – installiere libssh nicht über Homebrew.

Wenn du Ubuntu/Debian verwendest, installiert der folgende Befehl die zusätzlichen Bibliotheken,
die für einige optionale Module benötigt werden (beachte, dass manche davon in deiner
Distribution möglicherweise nicht verfügbar sind):

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

Damit sind alle optionalen Module und Funktionen aktiviert – außer Oracle,
SAP R/3, NCP und dem Apple-Filing-Protokoll, die du von den
jeweiligen Hersteller-Websites herunterladen und installieren musst.

Für alle anderen Linux-Derivate und BSD-basierten Systeme verwende den
Software-Installer des Systems und suche nach ähnlich benannten Bibliotheken
wie im Befehl oben. In allen anderen Fällen musst du alle Quellbibliotheken
herunterladen und sie manuell kompilieren.



UNTERSTÜTZTE PLATTFORMEN
-------------------
- Alle UNIX-Plattformen (Linux, *BSD, Solaris usw.)
- MacOS (im Grunde ein BSD-Klon)
- Windows mit Cygwin (sowohl IPv4 als auch IPv6)
- Mobile Systeme auf Basis von Linux, MacOS oder QNX (z. B. Android, iPhone, Blackberry 10, Zaurus, iPaq)



WIE VERWENDEN
----------
Wenn du nur `hydra` eingibst, siehst du eine kurze Zusammenfassung der wichtigsten
verfügbaren Optionen.
Tippe `./hydra -h`, um alle verfügbaren Kommandozeilenoptionen zu sehen.

Beachte, dass KEINE Login-/Passwort-Datei enthalten ist. Erzeuge sie selbst.
Eine Standard-Passwortliste ist jedoch vorhanden; verwende "dpl4hydra.sh", um
eine Liste zu erzeugen.

Für Linux-Benutzer steht eine GTK-GUI zur Verfügung; probiere `./xhydra`

Für die Verwendung über die Kommandozeile lautet die Syntax wie folgt:
 Für den Angriff auf ein Ziel oder ein Netzwerk kannst du den neuen "://"-Stil verwenden:
   hydra [einige Kommandozeilenoptionen] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 Der alte Modus kann dafür ebenfalls verwendet werden; und zusätzlich gilt: Wenn du
 deine Ziele aus einer Textdatei angeben willst, *musst* du diesen verwenden:

```
hydra [einige Kommandozeilenoptionen] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

Über die Kommandozeilenoptionen legst du fest, welche Logins und welche Passwörter
probiert werden sollen, ob SSL verwendet werden soll, wie viele parallele Tasks
für den Angriff verwendet werden sollen usw.

PROTOCOL ist das Protokoll, mit dem du angreifen willst, z. B. ftp, SMTP,
http-get oder viele andere, die verfügbar sind
TARGET ist das Ziel, das du angreifen willst
MODULE-OPTIONS sind optionale Werte, die pro Protokollmodul spezifisch sind

ERSTENS – wähle dein Ziel
  Du hast drei Möglichkeiten, das Ziel anzugeben, das du angreifen willst:
  1. Ein einzelnes Ziel auf der Kommandozeile: gib einfach die IP- oder DNS-Adresse ein
  2. Ein Netzwerkbereich auf der Kommandozeile: CIDR-Angabe wie "192.168.0.0/24"
  3. Eine Liste von Hosts in einer Textdatei: ein Eintrag pro Zeile (siehe unten)

ZWEITENS – wähle dein Protokoll
  Versuche, Telnet zu vermeiden, da es zur Erkennung eines korrekten oder
  falschen Login-Versuchs unzuverlässig ist.
  Verwende einen Portscanner, um zu sehen, welche Protokolle auf dem Ziel aktiv sind.

DRITTENS – prüfe, ob das Modul optionale Parameter hat
  hydra -U PROTOCOL
  z. B. hydra -U smtp

VIERTENS – der Zielport
  Das ist optional; wenn kein Port angegeben wird, wird der übliche Standardport
  für das PROTOCOL verwendet.
  Wenn du SSL angegeben hast (Option "-S"), wird standardmäßig der übliche SSL-Port verwendet.


Wenn du die "://"-Notation verwendest, musst du eckige Klammern "[" "]" setzen, wenn du
IPv6-Adressen oder CIDR-Notationen ("192.168.0.0/24") für den Angriff angeben willst:
  hydra [einige Kommandozeilenoptionen] ftp://[192.168.0.0/24]/
  hydra [einige Kommandozeilenoptionen] -6 smtps://[2001:db8::1]/NTLM

Beachte: Alles, was Hydra tut, ist rein IPv4!
Wenn du IPv6-Adressen angreifen willst, musst du die Kommandozeilenoption "-6" hinzufügen.
Alle Angriffe sind dann rein IPv6!

Wenn du deine Ziele über eine Textdatei angeben willst, kannst du die ://
Notation nicht verwenden, sondern nutze den alten Stil und gib nur das Protokoll
(und die Moduloptionen) an:
  hydra [einige Kommandozeilenoptionen] -M targets.txt ftp
Du kannst den Port für jeden Zieleintrag auch angeben, indem du ":<port>" hinter
einen Zieleintrag in der Datei schreibst, z. B.:

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

Beachte: Wenn du IPv6-Ziele angreifen willst, musst du die Option -6 angeben
und *musst* die IPv6-Adressen in der Datei in eckige Klammern setzen(!), etwa so:

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

LOGINS UND PASSWÖRTER
--------------------
Du hast viele Möglichkeiten, mit Logins und Passwörtern anzugreifen.
Mit -l für den Login und -p für das Passwort teilst du Hydra mit, dass dies
die einzigen zu probierenden Logins und/oder Passwörter sind.
Mit -L für Logins und -P für Passwörter übergibst du Textdateien mit Einträgen.
z. B.:

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

Zusätzlich kannst du über die Option "-e" Passwörter abhängig vom Login probieren.
Die Option "-e" hat drei Parameter:

```
s - den Login als Passwort probieren
n - ein leeres Passwort probieren
r - den Login umkehren und als Passwort probieren
```

Wenn du z. B. „Login als Passwort probieren" und „leeres Passwort probieren"
kombinieren willst, gibst du auf der Kommandozeile "-e sn" an.

Es gibt aber noch zwei weitere Modi zum Durchprobieren von Passwörtern neben -p/-P:
Du kannst eine Textdatei verwenden, in der ein Login-Passwort-Paar durch einen
Doppelpunkt getrennt ist, z. B.:

```
admin:password
test:test
foo:bar
```

Das ist ein gängiges Listenformat für Standardkonten, das auch vom
Standardkonten-Dateigenerator dpl4hydra.sh erzeugt wird, der mit Hydra geliefert wird.
Eine solche Textdatei verwendest du mit der Option -C – beachte, dass du in diesem
Modus die Optionen -l/-L/-p/-P nicht verwenden kannst (-e nsr hingegen schon).
Beispiel:

```
hydra -C default_accounts.txt ftp://localhost/
```

Und schließlich gibt es einen Brute-Force-Modus mit der Option -x (den du nicht
zusammen mit -p/-P/-C verwenden kannst):

```
-x minimum_length:maximum_length:charset
```

Die Zeichensatz-Definition ist `a` für Kleinbuchstaben, `A` für Großbuchstaben,
`1` für Ziffern; für alles andere gibst du deren tatsächliche Darstellung an.
Beispiele:

```
-x 1:3:a generate passwords from length 1 to 3 with all lowercase letters
-x 2:5:/ generate passwords from length 2 to 5 containing only slashes
-x 5:8:A1 generate passwords from length 5 to 8 with uppercase and numbers
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v generates length 3 passwords with all 95 characters, and verbose.
```

Beispiel:

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

SPEZIELLE OPTIONEN FÜR MODULE
---------------------------
Über den dritten Kommandozeilenparameter (TARGET SERVICE OPTIONAL) oder die
Kommandozeilenoption -m kannst du einem Modul eine Option übergeben.
Viele Module nutzen das; einige benötigen es!

Um die Spezialoption eines Moduls zu sehen, tippe:

  hydra -U <module>

z. B.

  ./hydra -U http-post-form

Die Spezialoptionen können über den Parameter -m, als dritte Kommandozeilenoption
oder im Format service://target/option übergeben werden.

Beispiele (alle sind gleichwertig):

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

WIEDERHERSTELLUNG EINER ABGEBROCHENEN/ABGESTÜRZTEN SITZUNG
------------------------------------
Wenn Hydra mit Strg-C abgebrochen, gekillt wird oder abstürzt, hinterlässt es eine
Datei "hydra.restore", die alle nötigen Informationen zur Wiederherstellung der
Sitzung enthält. Diese Sitzungsdatei wird alle 5 Minuten geschrieben.
HINWEIS: Die hydra.restore-Datei kann NICHT auf eine andere Plattform kopiert werden
(z. B. von Little Endian zu Big Endian oder von Solaris zu AIX)

WIE ÜBER EINEN PROXY SCANNEN/CRACKEN
------------------------------
Die Umgebungsvariable HYDRA_PROXY_HTTP definiert den Web-Proxy (das funktioniert
nur bei den HTTP-Diensten!).
Die folgende Syntax ist gültig:

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

Das letzte Beispiel ist eine Textdatei mit bis zu 64 Proxys (in derselben
Formatdefinition wie bei den anderen Beispielen).

Für alle anderen Dienste verwende die Variable HYDRA_PROXY zum Scannen/Cracken.
Sie verwendet dieselbe Syntax. z. B.:

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

zum Beispiel:

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

ZUSÄTZLICHE HINWEISE
----------------
* Sortiere deine Passwortdateien nach Wahrscheinlichkeit und verwende die Option
  -u, um Passwörter deutlich schneller zu finden!
* Bereinige deine Wörterbuchdateien mit uniq! Das kann dir eine Menge Zeit sparen :-)
    cat words.txt | sort | uniq > dictionary.txt
* Wenn du weißt, dass das Ziel eine Passwortrichtlinie verwendet (Benutzer dürfen
  nur ein Passwort mit einer Mindestlänge von 6 wählen, das mindestens einen
  Buchstaben und eine Ziffer enthält usw.), benutze das Tool pw-inspector, das
  mit dem Hydra-Paket geliefert wird, um die Passwortliste zu verkleinern:
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


AUSGABE DER ERGEBNISSE
--------------

Die Ergebnisse werden zusammen mit den übrigen Informationen auf stdio ausgegeben.
Über die Kommandozeilenoption -o können die Ergebnisse zusätzlich in eine Datei
geschrieben werden. Mit -b lässt sich das Format der Ausgabe festlegen.
Derzeit werden folgende unterstützt:

* `text`   - reines Textformat
* `jsonv1` - JSON-Daten gemäß Version 1.x des Schemas (unten definiert).
* `json`   - JSON-Daten gemäß der neuesten Version des Schemas; derzeit gibt es
             nur Version 1.

Bei JSON-Ausgabe kann die Ergebnisdatei ungültiges JSON sein, wenn beim Start
von Hydra schwere Fehler auftreten.


JSON-Schema
-----------
Hier ist ein Beispiel der JSON-Ausgabe. Anmerkungen zu einigen Feldern:

* `errormessages` - ein Array aus null oder mehr Zeichenketten, die normalerweise
   am Ende eines Hydra-Laufs auf stderr ausgegeben werden. Der Text ist sehr frei formatiert.
* `success` - Angabe, ob Hydra fehlerfrei gelaufen ist (**NICHT**, ob
   Passwörter gefunden wurden). Dieser Parameter ist je nach Abschluss entweder
   der JSON-Wert `true` oder `false`.
* `quantityfound` - Wie viele Benutzername+Passwort-Kombinationen gefunden wurden.
* `jsonoutputversion` - Version des Schemas, 1.00, 1.01, 1.11, 2.00,
   2.03 usw. Hydra macht den zweiten Teil der Version immer zweistellig, um
   nachgelagerten Verarbeitern das Leben zu erleichtern (im Unterschied zu v1.1 vs.
   v1.10). Die kleineren Versionsstufen sind additiv, d. h. 1.02 enthält mehr
   Felder als Version 1.00 und ist rückwärtskompatibel. Version 2.x wird
   etwas aus der 1.x-Ausgabe brechen.

Beispiel für Version 1.00:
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


GESCHWINDIGKEIT
-----
Durch die Parallelisierungsfähigkeit kann dieses Passwort-Cracker-Tool sehr
schnell sein; das hängt jedoch vom Protokoll ab. Am schnellsten sind in der Regel
POP3 und FTP.
Experimentiere mit der Task-Option (-t), um alles zu beschleunigen! Je höher –
desto schneller ;-) (aber zu hoch – und der Dienst fällt aus)



STATISTIK
---------
Gegen ein SuSE Linux 7.2 auf localhost mit einer "-C FILE" mit
295 Einträgen (294 Versuche ungültige Logins, 1 gültiger) ausgeführt. Jeder Test
wurde dreimal durchgeführt (nur für „1 Task" genau einmal) und der Durchschnitt notiert.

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
Hinweis: Die Telnet-Zeiten können bei 64 bis 128 Tasks SEHR unterschiedlich ausfallen!
z. B. ergaben bei 128 Tasks vier Läufe Zeiten zwischen 28 und 97 Sekunden!
Die Ursache dafür ist unbekannt...

Vermutungen pro Task (aufgerundet):

  295	74	38	19	10	6	5	3	3

Mögliche Vermutungen pro Verbindung (hängt von der Server-Software und deren Konfiguration ab):

  telnet	4
	ftp	6
	pop3	1
	imap	3



BUGS & FEATURES
---------------
Hydra:
Schreib mir oder David eine E-Mail, wenn du Bugs findest oder ein neues Modul geschrieben hast.
vh@thc.org (und schreibe „antispam" in die Betreffzeile)


Du solltest E-Mails an vh@thc.org mit PGP verschlüsseln:

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
