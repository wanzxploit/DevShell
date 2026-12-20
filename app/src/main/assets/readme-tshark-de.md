Allgemeine Informationen
-------------------

Wireshark ist ein Netzwerkverkehrsanalyse-Programm, oder „Sniffer", für Linux, macOS,
\*BSD und andere Unix- und Unix-artige Betriebssysteme sowie für Windows.
Es verwendet Qt, eine grafische Benutzeroberflächen-Bibliothek, sowie libpcap und npcap als
Bibliotheken für Paketerfassung und -filterung.

Die Wireshark-Distribution enthält außerdem TShark, einen
zeilenorientierten Sniffer (ähnlich Suns snoop oder tcpdump), der denselben
Dissektions-, Capture-Datei-Lese- und Schreib- sowie Paketfilter-Code
wie Wireshark verwendet, sowie editcap, ein Programm zum Einlesen von
Capture-Dateien, das die Pakete dieser Capture-Datei schreibt, ggf. in einem
anderen Capture-Datei-Format, wobei einige Pakete auch aus der Capture
entfernt sein können.

Das offizielle Zuhause von Wireshark ist https://www.wireshark.org.

Die neueste Distribution befindet sich im Unterverzeichnis https://www.wireshark.org/download


Installation
------------

Das Wireshark-Projekt wird regelmäßig auf den folgenden Plattformen gebaut und getestet:

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Offizielle Installationspakete sind für Microsoft Windows und
macOS verfügbar.

Es ist als Standard- oder Zusatzpaket für viele beliebte
Betriebssysteme und Linux-Distributionen verfügbar, darunter Debian, Ubuntu, Fedora,
CentOS, RHEL, Arch, Gentoo, openSUSE, FreeBSD, DragonFly BSD, NetBSD und
OpenBSD.

Darüber hinaus ist es über viele Paketverwaltungssysteme von Drittanbietern
verfügbar, wie pkgsrc, OpenCSW, Homebrew und MacPorts.

Es sollte auf anderen Unix-artigen Systemen ohne große Schwierigkeiten laufen.

In einigen Fällen unterstützt die aktuelle Version von Wireshark möglicherweise nicht
Ihr Betriebssystem. Dies gilt für Windows XP, das von
Wireshark 1.10 und früher unterstützt wird. In anderen Fällen ist das Standardpaket für
Wireshark möglicherweise schlicht alt. Dies gilt für Solaris und HP-UX.

Python 3 wird benötigt, um Wireshark zu bauen. AsciiDoctor ist erforderlich, um
die Dokumentation einschließlich der Man-Pages zu bauen. Perl und flex werden
benötigt, um einen Teil des Quellcodes zu generieren.

Sie müssen daher Python 3, AsciiDoctor und GNU „flex" installieren (das
unveränderte „lex" funktioniert nicht) auf Systemen, denen diese fehlen. Eventuell
müssen Sie auch Perl installieren.

Vollständige Installationsanweisungen finden Sie in der Datei INSTALL und im
Entwicklerhandbuch unter https://www.wireshark.org/docs/wsdg_html_chunked/

Siehe auch die jeweiligen README._OS_-Dateien für betriebssystemspezifische
Installationsanweisungen.

Verwendung
-----

Um Pakete aus dem Netzwerk zu erfassen, müssen Sie das
dumpcap-Programm set-UID root machen oder Sie benötigen Zugriff auf den
entsprechenden Eintrag unter `/dev`, sofern Ihr System dies vorsieht (von BSD
abgeleitete Systeme sowie Systeme wie Solaris und HP-UX, die DLPI
unterstützen, fallen typischerweise in diese Kategorie). Auch wenn es verlockend sein mag,
die Wireshark- und TShark-Programme setuid root zu machen oder sie als
root auszuführen: Bitte tun Sie es nicht. Der Erfassungsprozess wurde in dumpcap isoliert;
dieses einfache Programm enthält weniger wahrscheinlich Sicherheitslücken und ist daher
sicherer, als root ausgeführt zu werden.

Bitte konsultieren Sie die Man-Seite für eine Beschreibung jeder
Kommandozeilen-Option und Schnittstellenfunktion.


Mehrere Dateitypen
-------------------

Wireshark kann Pakete aus einer Reihe verschiedener Dateitypen lesen. Eine Liste der
unterstützten Dateiformate finden Sie auf der Wireshark-Man-Seite oder im
Wireshark-Benutzerhandbuch.

Wireshark kann komprimierte Versionen dieser Dateien transparent lesen, wenn
die erforderliche Kompressionsbibliothek beim Kompilieren von Wireshark verfügbar war.
Derzeit unterstützte Kompressionsformate sind:

- GZIP
- LZ4
- ZSTD

GZIP und LZ4 (bei Verwendung unabhängiger Blöcke, was der Standard ist) unterstützen
schnelles wahlfreies Suchen, was auf großen Dateien eine deutlich bessere GUI-Leistung bietet.
Jedes dieser Kompressionsformate kann zur Compile-Zeit deaktiviert werden, indem
die entsprechende Option an cmake übergeben wird, d. h. `cmake -DENABLE_ZLIB=OFF`,
`cmake -DENABLE_LZ4=OFF` oder `cmake -DENABLE_ZSTD=OFF`.

Obwohl Wireshark AIX-iptrace-Dateien lesen kann, ist die Dokumentation zum
AIX-Befehl iptrace zum Aufzeichnen von Paketen spärlich. Der Befehl `iptrace`
startet einen Daemon, den Sie beenden müssen, um die Aufzeichnung zu stoppen. Durch
Experimentieren zeigte sich, dass das Senden eines HUP-Signals an diesen iptrace-Daemon
ein sauberes Herunterfahren bewirkt und ein vollständiges Paket in die
Trace-Datei geschrieben wird. Wird am Ende ein unvollständiges Paket gespeichert, wird
Wireshark beim Lesen dieser Datei meckern, aber Sie werden alle
anderen Pakete lesen können. Falls dies auftritt, teilen Sie es den Wireshark-Entwicklern
bitte unter wireshark-dev@wireshark.org mit; senden Sie uns unbedingt eine Kopie dieser Trace-Datei, wenn sie klein ist und keine sensiblen Daten enthält.

Die Unterstützung für Lucent/Ascend-Produkte beschränkt sich auf die Debug-Trace-Ausgabe,
die von den Produkten der Reihen MAX und Pipeline erzeugt wird. Wireshark kann die
Ausgabe der Befehle `wandsession`, `wandisplay`, `wannext` und `wdd`
lesen.

Wireshark kann auch die Dump-Trace-Ausgabe der ISDN-Router-Serie „Compact Router" von Toshiba lesen
(TR-600 und TR-650). Sie können sich per Telnet mit dem Router verbinden
und mit `snoop dump` eine Dump-Sitzung starten.

CoSine-L2-Debug-Ausgabe kann ebenfalls von Wireshark gelesen werden. Um die L2-Debug-Ausgabe
zu erhalten, wechseln Sie zunächst in den Diags-Modus und verwenden Sie dann die Befehle
`create-pkt-log-profile` und `apply-pkt-lozg-profile` unter
der Kategorie layer-2. Für weitere Details zur Verwendung dieser Befehle
sollten Sie den Hilfebefehl mit `layer-2 create ?` oder `layer-2 apply ?` untersuchen.

Um die Lucent/Ascend-, Toshiba- und CoSine-Traces mit Wireshark zu verwenden, müssen Sie
die Trace-Ausgabe in eine Datei auf der Festplatte erfassen. Die Aufzeichnung findet innerhalb
des Routers statt, und der Router kann die Aufzeichnung nicht für Sie in einer Datei speichern.
Eine einfache Möglichkeit, dies unter Unix zu tun, ist das Ausführen von `telnet <ascend> | tee <outfile>`.
Oder, falls auf Ihrem System der Befehl „script" installiert ist, können Sie
eine Shell-Sitzung, einschließlich Telnet, in einer Datei speichern. Um beispielsweise in eine Datei
namens tracefile.out zu protokollieren:

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~


Namensauflösung
---------------

Wireshark versucht, bei der Dekodierung von IPv4- und IPv6-Paketen
die Fähigkeiten zur umgekehrten Namensauflösung zu nutzen.

Wenn Sie die Namensauflösung bei der Verwendung von Wireshark deaktivieren möchten, starten
Sie Wireshark mit der Option `-n`, um jegliche Namensauflösung auszuschalten (einschließlich
der Auflösung von MAC-Adressen und TCP/UDP/SMTP-Portnummern in Namen), oder
mit der Option `-N mt`, um die Namensauflösung für alle
Adressen der Netzwerkschicht (IPv4, IPv6, IPX) zu deaktivieren.

Sie können dies zur Standardeinstellung machen, indem Sie den Einstellungsdialog über den
Punkt „Einstellungen" im Menü „Bearbeiten" öffnen, „Namensauflösung" auswählen,
die entsprechenden Optionen für die Namensauflösung ausschalten und auf „OK" klicken.


SNMP
----

Wireshark kann eine grundlegende Dekodierung von SNMP-Paketen vornehmen; es kann auch
die Bibliothek libsmi für eine ausgefeiltere Dekodierung nutzen, indem es MIB-Dateien
liest und die Informationen aus diesen Dateien verwendet, um OIDs und
Werte von Variablenbindungen benutzerfreundlicher anzuzeigen. CMake ermittelt automatisch,
ob Sie die Bibliothek libsmi auf Ihrem System haben. Wenn Sie
die Bibliothek libsmi haben, aber _nicht_ möchten, dass Wireshark sie verwendet, können Sie
cmake mit der Option `-DENABLE_SMI=OFF` ausführen.

Fehler melden
-------------------

Wireshark befindet sich in ständiger Entwicklung, daher ist es möglich, dass Sie
bei der Verwendung auf einen Fehler stoßen. Bitte melden Sie Fehler unter https://gitlab.com/wireshark/wireshark/-/issues.
Geben Sie unbedingt in den Bug-Report ein:

1. Die vollständigen Build-Informationen aus dem Punkt „About Wireshark"
   im Hilfe-Menü oder die Ausgabe von `wireshark -v` für
   Wireshark-Fehler und die Ausgabe von `tshark -v` für TShark-Fehler;

2. Falls der Fehler unter Linux auftrat, die von Ihnen verwendete
   Linux-Distribution und die Version dieser Distribution;

3. Den Befehl, mit dem Sie Wireshark aufgerufen haben, falls Sie
   Wireshark von der Kommandozeile aus ausgeführt haben, bzw. TShark, falls Sie
   TShark ausgeführt haben, sowie die Reihenfolge der Operationen, die Sie ausgeführt haben und
   die das Auftreten des Fehlers verursacht hat.

Wird der Fehler durch eine bestimmte Trace-Datei ausgelöst, fügen Sie dem
Bug-Report bitte unbedingt eine Trace-Datei zusammen mit Ihrer Fehlerbeschreibung bei. Enthält die
Trace-Datei sensible Informationen (z. B. Passwörter), senden
Sie sie bitte nicht.

Falls Wireshark bei Ihnen mit einem „segmentation violation", „bus error",
„abort" oder einem anderen Fehler abgestürzt ist, der eine UNIX-Core-Dump-Datei erzeugt, können
Sie den Entwicklern sehr helfen, wenn Sie einen Debugger installiert haben. Ein Stack-Trace
kann mit Ihrem Debugger (in diesem Beispiel „gdb"), der
Wireshark-Binärdatei und der resultierenden Core-Datei gewonnen werden. Hier ein Beispiel,
wie man dazu den gdb-Befehl „backtrace" verwendet.

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

Die Core-Dump-Datei kann auf manchen Plattformen (z. B. BSD-Systemen) „wireshark.core" statt „core" heißen.
Haben Sie einen Core-Dump mit
TShark statt Wireshark erhalten, verwenden Sie „tshark" als erstes Argument für
den Debugger; der Core-Dump kann „tshark.core" heißen.

Lizenz
-------

Wireshark wird unter der GNU GPLv2 verbreitet. Den vollständigen Lizenztext finden Sie
in der Datei COPYING. Im Zweifelsfall ist der vollständige Text der rechtlich
verbindliche Teil. Diese Hinweise sollen es nur Personen erleichtern, die mit der
GPLv2 nicht vertraut sind.

Für die Nutzung bestehen keine Einschränkungen. Einschränkungen bestehen für die Verbreitung
in Quell- oder Binärform.

Die meisten Teile von Wireshark sind durch eine Lizenz der Art „GPL Version 2 oder später" abgedeckt.
Einige Dateien sind durch andere Lizenzen abgedeckt, die mit
der GPLv2 kompatibel sind.

Als bemerkenswerte Ausnahme sind einige mit dem Wireshark-Quellcode verbreitete Hilfsprogramme
durch andere Lizenzen abgedeckt, die selbst nicht direkt mit der
GPLv2 kompatibel sind. Das ist in Ordnung, da nur die Tools selbst auf diese Weise lizenziert sind, die
Ausgabe der Tools nicht als abgeleitetes Werk gilt und daher sicher
für Wiresharks Verwendung lizenziert werden kann. Eine unvollständige Auswahl dieser Tools umfasst:
 - das Hilfsprogramm pidl (tools/pidl) ist unter der GPLv3+ lizenziert.

Teile von Wireshark können als Bibliotheken gebaut und verbreitet werden. Diese
Teile sind weiterhin durch die GPL abgedeckt, und NICHT durch die Lesser General Public
License oder eine andere Lizenz.

Wenn Sie Wireshark ganz oder teilweise in Ihre eigene Anwendung integrieren und
sich entscheiden, sie zu veröffentlichen oder freizugeben, dann muss das kombinierte Werk unter
den Bedingungen der GPLv2 veröffentlicht werden.


Haftungsausschluss
----------

Mit diesem Produkt ist keine Garantie verbunden, weder ausdrücklich noch stillschweigend.
Benutzung auf eigene Gefahr.


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>
