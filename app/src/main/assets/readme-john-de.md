[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

Dies ist die durch die Community erweiterte „Jumbo"-Version von John the Ripper.
Sie enthält viel Code, Dokumentation und Daten, die von Jumbo-Entwicklern
und der Nutzergemeinschaft beigetragen wurden. Es ist einfach, neuen Code zu
Jumbo hinzuzufügen, und die Qualitätsanforderungen sind niedrig, obwohl wir in
letzter Zeit begonnen haben, alle Beiträge einer ordentlichen automatisierten
Testung zu unterziehen. Das bedeutet, dass Sie eine Menge Funktionalität
bekommen, die nicht zwangsläufig „ausgereift" ist, was wiederum bedeutet, dass
Fehler in diesem Code zu erwarten sind.

Die Homepage von John the Ripper ist:

https://www.openwall.com/john/

Wenn Sie Kommentare zu dieser Veröffentlichung oder zu JtR im Allgemeinen haben,
treten Sie bitte der john-users-Mailingliste bei und schreiben Sie dort:

https://www.openwall.com/lists/john-users/

Für Beiträge zu John the Ripper jumbo nutzen Sie bitte Pull Requests auf
GitHub:

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

Nachfolgend ist die grundlegende John-the-Ripper-Core-Dokumentation enthalten.

---

##	John the Ripper Passwort-Cracker.

John the Ripper ist ein schneller Passwort-Cracker, derzeit verfügbar für
viele Unix-Varianten, macOS, Windows, DOS, BeOS und OpenVMS (letzteres
erfordert einen beigetragenen Patch). Sein Hauptzweck ist das Aufspüren schwacher
Unix-Passwörter. Neben mehreren crypt(3)-Passwort-Hash-Typen, die am häufigsten
auf verschiedenen Unix-Varianten vorkommen, werden ab Werk unterstützt:
Kerberos/AFS- und Windows-LM-Hashes sowie DES-basierte Tripcodes, plus
hunderte zusätzliche Hashes und Chiffren in „-jumbo"-Versionen.


##	Installation.

Informationen zur Installation von John auf Ihrem System finden Sie in [INSTALL](doc/INSTALL).


##	Verwendung.

Um John zu starten, müssen Sie ihm einige Passwortdateien übergeben und
optional einen Cracking-Modus angeben, etwa so, unter Verwendung der Standardreihenfolge
der Modi und unter der Annahme, dass „passwd" eine Kopie Ihrer Passwortdatei ist:

	john passwd

oder, um ihn auf den Wortlisten-Modus zu beschränken, aber die Verwendung
von Wortverbiegungsregeln zu erlauben:

	john --wordlist=password.lst --rules passwd

Geknackte Passwörter werden auf dem Terminal ausgegeben und in der
Datei namens $JOHN/john.pot gespeichert (in der Dokumentation und in der
Konfigurationsdatei von John bezieht sich „$JOHN" auf Johns „Home-Verzeichnis";
welches Verzeichnis das tatsächlich ist, hängt davon ab, wie Sie John
installiert haben). Die Datei $JOHN/john.pot wird auch verwendet, um Passwort-Hashes,
die Sie bereits geknackt haben, bei der nächsten Ausführung von John nicht erneut zu laden.

Um die geknackten Passwörter abzurufen, führen Sie aus:

	john --show passwd

Während des Crackens können Sie eine beliebige Taste für Status drücken, oder 'q' oder Strg-C,
um die Sitzung abzubrechen, wobei ihr Zustand in einer Datei gespeichert wird ($JOHN/john.rec standardmäßig). Wenn Sie ein zweites Mal Strg-C drücken,
bevor John Gelegenheit hatte, Ihr erstes Strg-C vollständig zu verarbeiten,
bricht John sofort ab, ohne zu speichern. Standardmäßig wird der Zustand auch
alle 10 Minuten gespeichert, um eine Wiederherstellung bei einem Absturz zu ermöglichen.

Um eine unterbrochene Sitzung fortzusetzen, führen Sie aus:

	john --restore

Dies sind nur die grundlegendsten Dinge, die Sie mit John tun können. Für
eine vollständige Liste der Kommandozeilen-Optionen und für kompliziertere Verwendungs-
beispiele sollten Sie OPTIONS bzw. EXAMPLES konsultieren.

Bitte beachten Sie, dass „binäre" (vorkompilierte) Distributionen von John
alternative Programme anstelle von nur „john" enthalten können. Sie müssen
möglicherweise das Programm wählen, das am besten zu Ihrem System passt, z. B. „john-omp",
um mehrere CPUs und/oder CPU-Kerne auszunutzen.


##	Funktionen.

John the Ripper ist so konzipiert, dass es sowohl funktionsreich als auch schnell ist. Es
kombiniert mehrere Cracking-Modi in einem Programm und ist vollständig
konfigurierbar für Ihre speziellen Bedürfnisse (Sie können sogar einen benutzerdefinierten
Cracking-Modus mit dem integrierten Compiler definieren, der eine Teilmenge von C unterstützt).
Außerdem ist John für mehrere verschiedene Plattformen verfügbar, was es
Ihnen ermöglicht, denselben Cracker überall zu verwenden (Sie können sogar eine
Cracking-Sitzung fortsetzen, die Sie auf einer anderen Plattform gestartet haben).

Ab Werk unterstützt John (und erkennt automatisch) die folgenden Unix-
crypt(3)-Hash-Typen: traditionell DES-basiert, „bigcrypt", BSDI erweitert
DES-basiert, FreeBSD MD5-basiert (auch verwendet auf Linux und in Cisco IOS) und
OpenBSD Blowfish-basiert (inzwischen auch verwendet auf einigen Linux-Distributionen und
unterstützt von neueren Versionen von Solaris). Ebenfalls ab Werk unterstützt
werden Kerberos/AFS- und Windows-LM-Hashes (DES-basiert) sowie DES-basierte
Tripcodes.

Auf Linux-Distributionen mit glibc 2.7+ unterstützt John 1.7.6+
zusätzlich (und erkennt automatisch) SHA-crypt-Hashes (die tatsächlich
von neueren Versionen von Fedora und Ubuntu verwendet werden), mit optionaler
OpenMP-Parallelisierung (erfordert GCC 4.2+, muss zur Compile-Zeit explizit
aktiviert werden, indem die entsprechende OMPFLAGS-Zeile nahe
dem Anfang des Makefiles entkommentiert wird).

Ebenso unterstützt John 1.7.6+ auf neueren Versionen von Solaris
SHA-crypt- und SunMD5-Hashes (und erkennt sie automatisch), ebenfalls mit
optionalem OpenMP (erfordert GCC 4.2+ oder ein neues Sun Studio,
muss zur Compile-Zeit explizit aktiviert werden, indem die
entsprechende OMPFLAGS-Zeile nahe dem Anfang des Makefiles entkommentiert wird, und zur Laufzeit
durch Setzen der Umgebungsvariable OMP_NUM_THREADS auf die gewünschte
Anzahl von Threads).

„-jumbo"-Versionen fügen Unterstützung für hunderte zusätzliche Hash- und
Chiffren-Typen hinzu, darunter schnelle integrierte Implementierungen von SHA-crypt und SunMD5,
Windows-NTLM-(MD4-basierte)-Passwort-Hashes, verschiedene macOS- und Mac OS X-
Benutzer-Passwort-Hashes, schnelle Hashes wie raw MD5, SHA-1, SHA-256 und
SHA-512 (die viele „Webanwendungen" historisch fälschlicherweise für
Passwörter missbrauchen), verschiedene weitere „Webanwendungs"-Passwort-Hashes, verschiedene SQL-
und LDAP-Server-Passwort-Hashes und viele andere Hash-Typen sowie
viele Nicht-Hashes wie private SSH-Schlüssel, S/Key-skeykeys-Dateien,
Kerberos-TGTs, verschlüsselte Dateisysteme wie macOS-.dmg-Dateien und
„Sparse Bundles", verschlüsselte Archive wie ZIP (klassisches PKZIP und
WinZip/AES), RAR und 7z, verschlüsselte Dokumentdateien wie PDF und
Microsoft Office – und das sind nur einige Beispiele. Um einige dieser
größeren Dateien zum Cracken zu laden, sollte zuerst das entsprechende mitgelieferte *2john-Programm
verwendet und dann seine Ausgabe in JtR -jumbo eingespeist werden.


##	Grafische Benutzeroberfläche (GUI).

Es gibt eine offizielle GUI für John the Ripper: Johnny.

Obwohl Johnny auf den JtR-Core ausgerichtet ist, soll die gesamte grundlegende
Funktionalität in allen Versionen funktionieren, einschließlich jumbo.

Johnny ist ein separates Programm, daher müssen Sie John the Ripper
installiert haben, um es zu verwenden.

Weitere Informationen über Johnny und seine Veröffentlichungen finden Sie im Wiki:

https://openwall.info/wiki/john/johnny


##	Dokumentation.

Der Rest der Dokumentation befindet sich in separaten Dateien, aufgeführt hier in
der empfohlenen Lesereihenfolge:

* [INSTALL](doc/INSTALL) - Installationsanweisungen
* [OPTIONS](doc/OPTIONS) - Kommandozeilen-Optionen und zusätzliche Hilfsprogramme
* [MODES](doc/MODES) - Cracking-Modi: was sie sind
* [CONFIG](doc/CONFIG) (*) - wie man anpasst
* [RULES](doc/RULES) (*) - Syntax der Wortlisten-Regeln
* [EXTERNAL](doc/EXTERNAL) (*) - Definition eines externen Modus
* [EXAMPLES](doc/EXAMPLES) - Verwendungsbeispiele - wärmstens empfohlen
* [FAQ](doc/FAQ) - rate mal
* [CHANGES](doc/CHANGES) (*) - Änderungshistorie
* [CONTACT](doc/CONTACT) (*) - wie man den Autor kontaktiert oder anderweitig Unterstützung erhält
* [CREDITS](doc/CREDITS) (*) - Danksagungen
* [LICENSE](doc/LICENSE) - Urheberrechte und Lizenzbedingungen
* [COPYING](doc/COPYING) - GNU GPL Version 2, wie von der obigen LICENSE referenziert

(*) die meisten Nutzer können diese gefahrlos überspringen.

Es gibt viele weitere Dokumentationsdateien im „doc"-Verzeichnis von jumbo,
die Sie ebenfalls erkunden sollten.

Viel Spaß beim Lesen!
