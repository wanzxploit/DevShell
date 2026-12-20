# Binwalk v3

Esta é uma versão atualizada da ferramenta de análise de firmwares Binwalk, reescrita em Rust para maior velocidade e precisão.

![binwalk v3](images/binwalk_animated.svg)

## O que ela faz?

O Binwalk pode identificar e, opcionalmente, extrair arquivos e dados que foram embutidos dentro de outros arquivos.

Embora seu foco principal seja a análise de firmwares, ele suporta uma [ampla variedade](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures) de tipos de arquivos e dados.

Por meio da [análise de entropia](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs), ele pode até ajudar a identificar compressão ou criptografia desconhecidas!

O Binwalk pode ser personalizado e [integrado](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) aos seus próprios projetos em Rust.

## Como obtê-lo?

A maneira mais fácil de instalar o Binwalk e todas as dependências é [construir uma imagem Docker](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image).

O Binwalk também pode ser [instalado](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) por meio do gerenciador de pacotes do Rust.

Ou, você pode [compilar a partir do código-fonte](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)!

## Como usá-lo?

O uso é _**simples**_, a análise é _**rápida**_ e os resultados são _**detalhados**_:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

Use `--help`, ou confira a [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) para opções mais avançadas!