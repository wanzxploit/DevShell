# hound 🐶
Hound est un outil simple et léger de collecte d'informations qui capture les coordonnées GPS exactes
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# Qu'est-ce que Hound ?
<p>Hound est un outil capable de capturer à distance les coordonnées GPS exactes d'un appareil cible à l'aide d'un serveur PHP, et peut également récupérer des informations de base sur le système et le FAI. Cet outil peut être très utile dans la collecte d'informations. Vous pouvez obtenir les informations suivantes sur l'appareil cible</p>
<ul>
  <li>Longitude</li>
  <li>Latitude</li>
  <li>Modèle de l'appareil</li>
  <li>Système d'exploitation</li>
  <li>Nombre de cœurs CPU</li>
  <li>Résolution d'écran</li>
  <li>User agent</li>
  <li>Adresse IP publique</li>
  <li>Nom du navigateur</li>
  <li>Informations sur le FAI</li>
</ul>

## Fonctionnalités
  <p>L'outil offre un large éventail de fonctionnalités, notamment :</p>
    <ul>
  <li>Capture de la position GPS exacte</li>
  <li>Collecte automatisée des données</li>
   <li>Interface conviviale</li>
</ul>

## Cet outil a été testé sur :
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## Installation et prérequis
<p>Cet outil nécessite PHP pour le serveur web, wget et unzip pour télécharger et extraire cloudflare. Exécutez d'abord la commande suivante dans votre terminal</p>

```
apt-get -y install php unzip git wget
```

## Installation (Kali Linux/Termux) :

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## Journal des modifications :
Version : 0.2 : Suppression de Ngrok et mise à jour du tunnel cloudflared

### Démo vidéo
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### Pour plus de vidéos, abonnez-vous à la <a href="http://youtube.com/techchipnet">chaîne YouTube TechChip</a>
<p>Hound est créé pour aider dans les tests d'intrusion et n'est pas responsable de tout usage abusif ou de toute fin illégale.</p>
crédit - Modèle de chatbot : Masud Rana