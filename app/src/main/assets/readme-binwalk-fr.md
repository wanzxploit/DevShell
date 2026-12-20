# Binwalk v3

Il s'agit d'une version mise à jour de l'outil d'analyse de firmwares Binwalk, réécrit en Rust pour la rapidité et la précision.

![binwalk v3](images/binwalk_animated.svg)

## Que fait-il ?

Binwalk peut identifier, et éventuellement extraire, les fichiers et données qui ont été intégrés dans d'autres fichiers.

Bien que son objectif principal soit l'analyse de firmwares, il prend en charge une [grande variété](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures) de types de fichiers et de données.

Grâce à l'[analyse d'entropie](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs), il peut même aider à identifier une compression ou un chiffrement inconnu !

Binwalk peut être personnalisé et [intégré](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) dans vos propres projets Rust.

## Comment se le procurer ?

Le moyen le plus simple d'installer Binwalk et toutes ses dépendances est de [construire une image Docker](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image).

Binwalk peut également être [installé](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) via le gestionnaire de paquets Rust.

Ou bien, vous pouvez [compiler depuis les sources](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source) !

## Comment l'utiliser ?

L'utilisation est _**simple**_, l'analyse est _**rapide**_ et les résultats sont _**détaillés**_ :

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

Utilisez `--help`, ou consultez le [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) pour des options plus avancées !