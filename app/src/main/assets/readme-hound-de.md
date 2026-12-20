# hound 🐶
Hound ist ein einfaches und leichtgewichtiges Tool zur Informationssammlung und zum Erfassen exakter GPS-Koordinaten
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# Was ist Hound?
<p>Hound ist ein Tool, das mithilfe eines PHP-Servers die exakten GPS-Koordinaten eines Zielgeräts aus der Ferne erfassen kann und zudem grundlegende Informationen über das System und den ISP abgreifen kann. Dieses Tool kann bei der Informationssammlung sehr hilfreich sein. Du kannst folgende Informationen über das Zielgerät erhalten:</p>
<ul>
  <li>Längengrad</li>
  <li>Breitengrad</li>
  <li>Gerätemodell</li>
  <li>Betriebssystem</li>
  <li>Anzahl der CPU-Kerne</li>
  <li>Bildschirmauflösung</li>
  <li>User-Agent</li>
  <li>Öffentliche IP-Adresse</li>
  <li>Browsername</li>
  <li>ISP-Informationen</li>
</ul>

## Funktionen
  <p>Das Tool bietet eine breite Palette an Funktionen, darunter:</p>
    <ul>
  <li>Erfassen der exakten GPS-Position</li>
  <li>Automatisierte Datensammlung</li>
   <li>Benutzerfreundliche Oberfläche</li>
</ul>

## Dieses Tool wurde getestet auf:
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## Installation und Voraussetzungen
<p>Dieses Tool benötigt PHP für den Webserver sowie wget und unzip zum Herunterladen und Entpacken von cloudflare. Führe zunächst den folgenden Befehl in deinem Terminal aus:</p>

```
apt-get -y install php unzip git wget
```

## Installation (Kali Linux/Termux):

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## Änderungsprotokoll:
Version: 0.2: Ngrok entfernt und den Cloudflared-Tunnel aktualisiert

### Video-Demo
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### Für weitere Videos abonniere den <a href="http://youtube.com/techchipnet">TechChip-YouTube-Kanal</a>
<p>Hound wurde erstellt, um bei Penetrationstests zu helfen, und übernimmt keine Verantwortung für Missbrauch oder illegale Zwecke.</p>
Danksagung - Chatbot-Vorlage : Masud Rana