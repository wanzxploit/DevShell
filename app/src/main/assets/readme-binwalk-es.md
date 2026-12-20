# Binwalk v3

Esta es una versión actualizada de la herramienta de análisis de firmware Binwalk, reescrita en Rust para mayor velocidad y precisión.

![binwalk v3](images/binwalk_animated.svg)

## ¿Qué hace?

Binwalk puede identificar, y opcionalmente extraer, archivos y datos que han sido incrustados dentro de otros archivos.

Aunque su enfoque principal es el análisis de firmware, es compatible con una [amplia variedad](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures) de tipos de archivos y datos.

Mediante el [análisis de entropía](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs), ¡incluso puede ayudar a identificar compresión o cifrado desconocidos!

Binwalk puede personalizarse e [integrarse](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) en tus propios proyectos de Rust.

## ¿Cómo lo obtengo?

La forma más sencilla de instalar Binwalk y todas sus dependencias es [construir una imagen de Docker](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image).

Binwalk también puede [instalarse](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) a través del gestor de paquetes de Rust.

O, ¡también puedes [compilar desde el código fuente](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)!

## ¿Cómo lo uso?

El uso es _**sencillo**_, el análisis es _**rápido**_ y los resultados son _**detallados**_:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

¡Usa `--help`, o consulta la [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) para ver opciones más avanzadas!