# hound 🐶
O Hound é uma ferramenta simples e leve para coleta de informações e captura de coordenadas GPS exatas
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# O que é o Hound?
<p>O Hound é uma ferramenta que pode capturar remotamente as coordenadas GPS exatas de um dispositivo alvo usando um servidor PHP, e também pode obter informações básicas sobre o sistema e o provedor de internet (ISP). Esta ferramenta pode ser muito útil na coleta de informações. você pode obter as seguintes informações do dispositivo alvo</p>
<ul>
  <li>Longitude</li>
  <li>Latitude</li>
  <li>Modelo do Dispositivo</li>
  <li>Sistema Operacional</li>
  <li>Número de Núcleos da CPU</li>
  <li>Resolução da Tela</li>
  <li>User agent</li>
  <li>Endereço IP Público</li>
  <li>Nome do Navegador</li>
  <li>Informações do ISP</li>
</ul>

## Funcionalidades
  <p>A ferramenta oferece uma ampla gama de recursos e funcionalidades, incluindo:</p>
    <ul>
  <li>Captura da Localização GPS Exata</li>
  <li>Coleta Automatizada de Dados</li>
   <li>Interface Amigável ao Usuário</li>
</ul>

## Esta Ferramenta Foi Testada Em :
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## Instalação e requisitos
<p>Esta ferramenta requer PHP para o servidor web, wget e unzip para baixar e extrair o cloudflare. Primeiro execute o seguinte comando no seu terminal</p>

```
apt-get -y install php unzip git wget
```

## Instalação (Kali Linux/Termux):

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## Registro de alterações:
Versão: 0.2: Removido o Ngrok e atualizado o túnel cloudflared

### Demonstração em Vídeo
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### Para mais vídeos, inscreva-se no <a href="http://youtube.com/techchipnet">Canal do YouTube TechChip</a>
<p>O Hound foi criado para ajudar em testes de penetração e não é responsável por qualquer uso indevido ou finalidade ilegal.</p>
crédito - Template do chatbot : Masud Rana