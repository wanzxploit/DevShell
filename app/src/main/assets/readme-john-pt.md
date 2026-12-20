[![Circle CI](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo.svg?style=shield)](https://circleci.com/gh/openwall/john/tree/bleeding-jumbo)
[![Downloads](https://img.shields.io/badge/Download-Windows%20Build-blue.svg)](https://github.com/openwall/john-packages/releases)
[![License](https://img.shields.io/badge/License-GPL%20v2%2B-blue.svg)](https://github.com/openwall/john/blob/bleeding-jumbo/doc/LICENSE)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/openwall/john?color=yellow)
![GitHub commits since tagged version](https://img.shields.io/github/commits-since/openwall/john/1.9.0-Jumbo-1?color=brown)

John the Ripper
===============

Esta é a versão "jumbo" (comunitária e aprimorada) do John the Ripper.
Ela contém muito código, documentação e dados contribuídos pelos
desenvolvedores jumbo e pela comunidade de usuários. É fácil adicionar novo
código ao jumbo, e os requisitos de qualidade são baixos, embora ultimamente
tenhamos começado a submeter todas as contribuições a uma quantidade
considerável de testes automatizados. Isso significa que você recebe muita
funcionalidade que não é necessariamente "madura", o que, por sua vez,
significa que bugs nesse código são esperados.

A página inicial do John the Ripper é:

https://www.openwall.com/john/

Se você tiver algum comentário sobre esta versão ou sobre o JtR em geral,
por favor entre na lista de discussão john-users e publique por lá:

https://www.openwall.com/lists/john-users/

Para contribuições ao John the Ripper jumbo, por favor use pull requests no
GitHub:

https://github.com/openwall/john/blob/bleeding-jumbo/CONTRIBUTING.md

Incluída abaixo está a documentação básica do John the Ripper core.

---

##	John the Ripper, quebrador de senhas.

O John the Ripper é um quebrador de senhas rápido, atualmente disponível
para muitos sabores de Unix, macOS, Windows, DOS, BeOS e OpenVMS (este
último requer um patch contribuído). Seu objetivo principal é detectar
senhas Unix fracas. Além de vários tipos de hashes de senha crypt(3) mais
comumente encontrados em vários sabores de Unix, os hashes Kerberos/AFS e
LM do Windows, bem como tripcodes baseados em DES, são suportados de fábrica,
além de centenas de hashes e cifras adicionais nas versões "-jumbo".


##	Como instalar.

Veja [INSTALL](doc/INSTALL) para informações sobre como instalar o John no
seu sistema.


##	Como usar.

Para executar o John, você precisa fornecer a ele alguns arquivos de senhas e,
opcionalmente, especificar um modo de quebra, assim, usando a ordem padrão
dos modos e assumindo que "passwd" é uma cópia do seu arquivo de senhas:

	john passwd

ou, para restringi-lo ao modo wordlist apenas, mas permitindo o uso de
regras de transformação de palavras:

	john --wordlist=password.lst --rules passwd

As senhas quebradas serão impressas no terminal e salvas no arquivo
chamado $JOHN/john.pot (na documentação e no arquivo de configuração do
John, "$JOHN" refere-se ao "diretório home" do John; qual diretório é esse
de fato depende de como você instalou o John). O arquivo $JOHN/john.pot
também é usado para não carregar hashes de senha que você já quebrou quando
executar o John na próxima vez.

Para recuperar as senhas quebradas, execute:

	john --show passwd

Durante a quebra, você pode pressionar qualquer tecla para ver o status,
ou 'q' ou Ctrl-C para abortar a sessão, salvando seu estado em um arquivo
($JOHN/john.rec por padrão). Se você pressionar Ctrl-C uma segunda vez antes
de o John ter a chance de concluir o tratamento do seu primeiro Ctrl-C, o
John abortará imediatamente sem salvar. Por padrão, o estado também é salvo
a cada 10 minutos para permitir a recuperação em caso de travamento.

Para continuar uma sessão interrompida, execute:

	john --restore

Estas são apenas as coisas mais essenciais que você pode fazer com o John.
Para obter a lista completa de opções de linha de comando e exemplos de uso
mais complicados, você deve consultar OPTIONS e EXAMPLES, respectivamente.

Observe que as distribuições "binárias" (pré-compiladas) do John podem
incluir executáveis alternativos em vez de apenas "john". Talvez seja
necessário escolher o executável que melhor se adeque ao seu sistema, por
exemplo, "john-omp" para aproveitar múltiplas CPUs e/ou núcleos de CPU.


##	Funcionalidades.

O John the Ripper foi projetado para ser ao mesmo tempo rico em
funcionalidades e rápido. Ele combina vários modos de quebra em um único
programa e é totalmente configurável para as suas necessidades específicas
(você pode até definir um modo de quebra personalizado usando o compilador
embutido que suporta um subconjunto de C). Além disso, o John está disponível
para várias plataformas diferentes, o que permite usar o mesmo quebrador em
qualquer lugar (você pode até continuar uma sessão de quebra iniciada em
outra plataforma).

De fábrica, o John suporta (e detecta automaticamente) os seguintes tipos de
hashes Unix crypt(3): baseado em DES tradicional, "bigcrypt", baseado em DES
estendido do BSDI, baseado em MD5 do FreeBSD (também usado no Linux e no
Cisco IOS) e baseado em Blowfish do OpenBSD (agora também usado em algumas
distribuições Linux e suportado por versões recentes do Solaris). Também são
suportados de fábrica os hashes Kerberos/AFS e LM do Windows (baseado em
DES), bem como tripcodes baseados em DES.

Quando executado em distribuições Linux com glibc 2.7+, o John 1.7.6+
suporta adicionalmente (e detecta automaticamente) hashes SHA-crypt (que são
realmente usados por versões recentes do Fedora e do Ubuntu), com
paralelização OpenMP opcional (requer GCC 4.2+, precisa ser habilitado
explicitamente em tempo de compilação, descomentando a linha OMPFLAGS
apropriada próxima ao início do Makefile).

Da mesma forma, quando executado em versões recentes do Solaris, o John
1.7.6+ suporta e detecta automaticamente hashes SHA-crypt e SunMD5, também
com paralelização OpenMP opcional (requer GCC 4.2+ ou um Sun Studio recente,
precisa ser habilitado explicitamente em tempo de compilação descomentando a
linha OMPFLAGS apropriada próxima ao início do Makefile e em tempo de
execução definindo a variável de ambiente OMP_NUM_THREADS para o número
desejado de threads).

As versões "-jumbo" adicionam suporte para centenas de tipos adicionais de
hashes e cifras, incluindo implementações rápidas embutidas de SHA-crypt e
SunMD5, hashes de senha NTLM (baseado em MD4) do Windows, vários hashes de
senha de usuário do macOS e Mac OS X, hashes rápidos como raw MD5, SHA-1,
SHA-256 e SHA-512 (que muitos "aplicativos web" historicamente usam
incorretamente para senhas), vários outros hashes de senha de "aplicativos
web", vários hashes de senha de servidores SQL e LDAP, e muitos outros tipos
de hashes, além de muitos não-hashes, como chaves privadas SSH, arquivos
skeykeys do S/Key, TGTs do Kerberos, sistemas de arquivos criptografados como
arquivos .dmg do macOS e "sparse bundles", arquivos criptografados como ZIP
(PKZIP clássico e WinZip/AES), RAR e 7z, arquivos de documentos
criptografados como PDF e do Microsoft Office - e estes são apenas alguns
exemplos. Para carregar alguns desses arquivos maiores para quebra, um
programa *2john correspondente incluído no pacote deve ser usado primeiro e,
em seguida, sua saída alimentada no JtR -jumbo.


##	Interface Gráfica do Usuário (GUI).

Existe uma GUI oficial para o John the Ripper: o Johnny.

Apesar de o Johnny ser orientado ao JtR core, todas as funcionalidades
básicas devem funcionar em todas as versões, incluindo a jumbo.

O Johnny é um programa separado; portanto, você precisa ter o John the
Ripper instalado para poder usá-lo.

Mais informações sobre o Johnny e seus lançamentos estão na wiki:

https://openwall.info/wiki/john/johnny


##	Documentação.

O restante da documentação está localizado em arquivos separados, listados
aqui na ordem de leitura recomendada:

* [INSTALL](doc/INSTALL) - instruções de instalação
* [OPTIONS](doc/OPTIONS) - opções de linha de comando e utilitários adicionais
* [MODES](doc/MODES) - modos de quebra: o que são
* [CONFIG](doc/CONFIG) (*) - como personalizar
* [RULES](doc/RULES) (*) - sintaxe das regras de wordlist
* [EXTERNAL](doc/EXTERNAL) (*) - definindo um modo externo
* [EXAMPLES](doc/EXAMPLES) - exemplos de uso - fortemente recomendado
* [FAQ](doc/FAQ) - adivinhe
* [CHANGES](doc/CHANGES) (*) - histórico de alterações
* [CONTACT](doc/CONTACT) (*) - como contatar o autor ou obter suporte de outra forma
* [CREDITS](doc/CREDITS) (*) - créditos
* [LICENSE](doc/LICENSE) - direitos autorais e termos de licenciamento
* [COPYING](doc/COPYING) - GNU GPL versão 2, conforme referenciado pela LICENSE acima

(*) a maioria dos usuários pode pular estes com segurança.

Há muitos arquivos de documentação adicionais no diretório "doc" do jumbo,
que você também vai querer explorar.

Boa leitura!