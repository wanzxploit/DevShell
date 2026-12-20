# hound 🐶
Hound es una herramienta sencilla y ligera para la recolección de información y para capturar las coordenadas GPS exactas
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# ¿Qué es Hound?
<p>Hound es una herramienta que puede capturar de forma remota las coordenadas GPS exactas de un dispositivo objetivo usando un servidor PHP, y también puede obtener información básica del sistema y del ISP. Esta herramienta puede ser muy útil en la recolección de información. puedes obtener la siguiente información del dispositivo objetivo</p>
<ul>
  <li>Longitud</li>
  <li>Latitud</li>
  <li>Modelo del dispositivo</li>
  <li>Sistema operativo</li>
  <li>Número de núcleos de CPU</li>
  <li>Resolución de pantalla</li>
  <li>User agent</li>
  <li>Dirección IP pública</li>
  <li>Nombre del navegador</li>
  <li>Información del ISP</li>
</ul>

## Características
  <p>La herramienta ofrece una amplia gama de características y funcionalidades, entre ellas:</p>
    <ul>
  <li>Captura de la ubicación GPS exacta</li>
  <li>Recolección automatizada de datos</li>
   <li>Interfaz fácil de usar</li>
</ul>

## Esta herramienta fue probada en :
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## Instalación y requisitos
<p>Esta herramienta requiere PHP para el servidor web, wget y unzip para descargar y extraer cloudflare. Primero ejecuta el siguiente comando en tu terminal</p>

```
apt-get -y install php unzip git wget
```

## Instalación (Kali Linux/Termux):

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## Registro de cambios:
Versión: 0.2: Se eliminó Ngrok y se actualizó el túnel de cloudflared

### Demo en video
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### Para más videos suscríbete al <a href="http://youtube.com/techchipnet">canal de YouTube de TechChip</a>
<p>Hound fue creado para ayudar en las pruebas de penetración y no se hace responsable de ningún mal uso ni de fines ilegales.</p>
crédito - Plantilla de chatbot : Masud Rana