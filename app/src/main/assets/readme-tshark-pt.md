Informações Gerais
-------------------

O Wireshark é um analisador de tráfego de rede, ou "sniffer", para Linux, macOS,
\*BSD e outros sistemas operacionais Unix e semelhantes ao Unix, e para Windows.
Ele usa o Qt, uma biblioteca de interface gráfica do usuário, além de libpcap e
npcap como bibliotecas de captura e filtragem de pacotes.

A distribuição do Wireshark também vem com o TShark, que é um sniffer
orientado a linhas (semelhante ao snoop da Sun ou ao tcpdump) que usa o mesmo
código de dissecação, leitura e escrita de arquivos de captura e filtragem de
pacotes do Wireshark, e com o editcap, que é um programa para ler arquivos de
captura e escrever os pacotes desse arquivo de captura, possivelmente em um
formato de arquivo de captura diferente, e com alguns pacotes possivelmente
removidos da captura.

A página oficial do Wireshark é https://www.wireshark.org.

A distribuição mais recente pode ser encontrada no subdiretório https://www.wireshark.org/download


Instalação
------------

O projeto Wireshark é compilado e testado regularmente nas seguintes plataformas:

  - Linux (Ubuntu)
  - Microsoft Windows
  - macOS / {Mac} OS X

Pacotes oficiais de instalação estão disponíveis para Microsoft Windows e
macOS.

Ele está disponível como pacote padrão ou adicional para muitos sistemas
operacionais e distribuições Linux populares, incluindo Debian, Ubuntu, Fedora,
CentOS, RHEL, Arch, Gentoo, openSUSE, FreeBSD, DragonFly BSD, NetBSD e
OpenBSD.

Além disso, ele está disponível por meio de muitos sistemas de empacotamento de
terceiros, como pkgsrc, OpenCSW, Homebrew e MacPorts.

Ele deve funcionar em outros sistemas de estilo Unix sem muita dificuldade.

Em alguns casos, a versão atual do Wireshark pode não suportar o seu sistema
operacional. Este é o caso do Windows XP, que é suportado pelo Wireshark 1.10
e versões anteriores. Em outros casos, o pacote padrão do Wireshark pode
simplesmente estar desatualizado. Este é o caso do Solaris e do HP-UX.

O Python 3 é necessário para compilar o Wireshark. O AsciiDoctor é necessário
para compilar a documentação, incluindo as páginas de manual. Perl e flex são
necessários para gerar parte do código-fonte.

Portanto, você deve instalar o Python 3, o AsciiDoctor e o GNU "flex" (o
"lex" original não funciona) em sistemas que não os possuem. Talvez seja
necessário instalar o Perl também.

Instruções completas de instalação podem ser encontradas no arquivo INSTALL e
no Guia do Desenvolvedor em https://www.wireshark.org/docs/wsdg_html_chunked/

Veja também os arquivos README._OS_ apropriados para instruções de instalação
específicas de cada SO.


Uso
-----

Para capturar pacotes da rede, você precisa tornar o programa dumpcap
set-UID root ou precisa ter acesso à entrada apropriada em `/dev`, se o seu
sistema for assim inclinado (sistemas derivados do BSD, e sistemas como
Solaris e HP-UX que suportam DLPI, tipicamente se enquadram nessa categoria).
Embora possa ser tentador tornar os executáveis do Wireshark e do TShark
setuid root, ou executá-los como root, por favor não o faça. O processo de
captura foi isolado no dumpcap; este programa simples tem menos probabilidade
de conter falhas de segurança e, portanto, é mais seguro executá-lo como root.

Consulte a página de manual para obter uma descrição de cada opção de linha de
comando e recurso de interface.


Múltiplos Tipos de Arquivos
-------------------

O Wireshark pode ler pacotes de vários tipos de arquivos diferentes. Veja a
página de manual do Wireshark ou o Guia do Usuário do Wireshark para obter uma
lista dos formatos de arquivo suportados.

O Wireshark pode ler, de forma transparente, versões comprimidas de qualquer um
desses arquivos, se a biblioteca de compressão necessária estava disponível
quando o Wireshark foi compilado. Os formatos de compressão atualmente
suportados são:

- GZIP
- LZ4
- ZSTD

O GZIP e o LZ4 (ao usar blocos independentes, que é o padrão) suportam busca
aleatória rápida, o que oferece um desempenho de GUI muito melhor em arquivos
grandes. Qualquer um desses formatos de compressão pode ser desativado em
tempo de compilação passando a opção correspondente ao cmake, ou seja,
`cmake -DENABLE_ZLIB=OFF`, `cmake -DENABLE_LZ4=OFF` ou `cmake -DENABLE_ZSTD=OFF`.

Embora o Wireshark possa ler arquivos iptrace do AIX, a documentação sobre o
comando iptrace de rastreamento de pacotes do AIX é escassa. O comando
`iptrace` inicia um daemon que você precisa matar para interromper o
rastreamento. Por meio de experimentação, aparenta que o envio de um sinal HUP
a esse daemon do iptrace causa um desligamento elegante e um pacote completo é
gravado no arquivo de rastreamento. Se um pacote parcial for salvo no final, o
Wireshark reclamará ao ler esse arquivo, mas você conseguirá ler todos os
outros pacotes. Se isso ocorrer, por favor avise os desenvolvedores do
Wireshark em wireshark-dev@wireshark.org; certifique-se de nos enviar uma cópia
desse arquivo de rastreamento se ele for pequeno e contiver dados não
sensíveis.

O suporte aos produtos Lucent/Ascend é limitado à saída de rastreamento de
depuração gerada pelas séries de produtos MAX e Pipeline. O Wireshark pode ler
a saída dos comandos `wandsession`, `wandisplay`, `wannext` e `wdd`.

O Wireshark também pode ler a saída de rastreamento de dump da linha de
roteadores ISDN "Compact Router" da Toshiba (TR-600 e TR-650). Você pode fazer
telnet ao roteador e iniciar uma sessão de dump com `snoop dump`.

A saída de depuração L2 do CoSine também pode ser lida pelo Wireshark. Para
obter a saída de depuração L2, primeiro entre no modo diags e, em seguida, use
os comandos `create-pkt-log-profile` e `apply-pkt-lozg-profile` na categoria
layer-2. Para mais detalhes sobre como usar esses comandos, você deve examinar
o comando de ajuda com `layer-2 create ?` ou `layer-2 apply ?`.

Para usar os rastreamentos Lucent/Ascend, Toshiba e CoSine com o Wireshark, você
precisa capturar a saída de rastreamento em um arquivo no disco. O
rastreamento está acontecendo dentro do roteador, e o roteador não tem como
salvar o rastreamento em um arquivo para você. Uma maneira fácil de fazer isso
no Unix é executar `telnet <ascend> | tee <outfile>`. Ou, se o seu sistema tiver
o comando "script" instalado, você pode salvar uma sessão de shell, incluindo o
telnet, em um arquivo. Por exemplo, para registrar em um arquivo chamado
tracefile.out:

~~~
$ script tracefile.out
Script started on <date/time>
$ telnet router
..... do your trace, then exit from the router's telnet session.
$ exit
Script done on <date/time>
~~~


Resolução de Nomes
---------------

O Wireshark tentará usar recursos de resolução reversa de nomes ao decodificar
pacotes IPv4 e IPv6.

Se quiser desativar a resolução de nomes ao usar o Wireshark, inicie o
Wireshark com a opção `-n` para desativar toda a resolução de nomes (incluindo
a resolução de endereços MAC e dos números de portas TCP/UDP/SMTP para nomes)
ou com a opção `-N mt` para desativar a resolução de nomes de todos os
endereços da camada de rede (IPv4, IPv6, IPX).

Você pode tornar isso a configuração padrão abrindo a caixa de diálogo de
Preferências usando o item Preferences no menu Edit, selecionando "Name
resolution", desativando as opções de resolução de nomes apropriadas e
clicando em "OK".


SNMP
----

O Wireshark pode fazer uma decodificação básica de pacotes SNMP; ele também
pode usar a biblioteca libsmi para fazer uma decodificação mais sofisticada,
lendo arquivos MIB e usando as informações desses arquivos para exibir OIDs e
valores de vínculo de variáveis de uma forma mais amigável. O CMake determinará
automaticamente se você tem a biblioteca libsmi no seu sistema. Se você tem a
biblioteca libsmi, mas _não_ quer que o Wireshark a utilize, pode executar o
cmake com a opção `-DENABLE_SMI=OFF`.

Como Relatar um Bug
-------------------

O Wireshark está em desenvolvimento constante, então é possível que você
encontre um bug ao usá-lo. Por favor, relate bugs em https://gitlab.com/wireshark/wireshark/-/issues.
Certifique-se de incluir no bug:

1. As informações completas de compilação do item "About Wireshark" do
   menu Help ou a saída de `wireshark -v` para bugs do Wireshark, e a
   saída de `tshark -v` para bugs do TShark;

2. Se o bug ocorreu no Linux, a distribuição Linux que você estava
   usando e a versão dessa distribuição;

3. O comando que você usou para invocar o Wireshark, se você executou
   o Wireshark pela linha de comando, ou o TShark, se você executou o
   TShark, e a sequência de operações que você realizou que fez o bug
   aparecer.

Se o bug for produzido por um arquivo de rastreamento específico, por favor,
certifique-se de anexar ao bug um arquivo de rastreamento junto com a sua
descrição do bug. Se o arquivo de rastreamento contiver informações sensíveis
(por exemplo, senhas), então, por favor, não o envie.

Se o Wireshark travou para você com um 'segmentation violation', 'bus error',
'abort' ou outro erro que produza um arquivo de core dump UNIX, você pode
ajudar bastante os desenvolvedores se tiver um depurador instalado. Um
rastreamento de pilha pode ser obtido usando o seu depurador ('gdb' neste
exemplo), o binário do wireshark e o arquivo de core resultante. Aqui está um
exemplo de como usar o comando 'backtrace' do gdb para fazer isso.

~~~
$ gdb wireshark core
(gdb) backtrace
..... prints the stack trace
(gdb) quit
$
~~~

O arquivo de core dump pode ser chamado de "wireshark.core" em vez de "core"
em algumas plataformas (por exemplo, sistemas BSD). Se você obteve um core dump
com o TShark em vez do Wireshark, use "tshark" como primeiro argumento do
depurador; o core dump pode ser chamado de "tshark.core".


Licença
-------

O Wireshark é distribuído sob a GNU GPLv2. Veja o arquivo COPYING para obter o
texto completo da licença. Em caso de dúvida, o texto completo é a parte
legalmente vinculativa. Estas notas existem apenas para facilitar a vida das
pessoas que não estão familiarizadas com a GPLv2.

Não há restrições ao seu uso. Há restrições à sua distribuição em forma de
código-fonte ou binária.

A maior parte do Wireshark é coberta por uma licença "GPL versão 2 ou
posterior". Alguns arquivos são cobertos por licenças diferentes compatíveis
com a GPLv2.

Como exceção notável, alguns utilitários distribuídos com o código-fonte do
Wireshark são cobertos por outras licenças que não são diretamente compatíveis
com a GPLv2. Isso tudo bem, pois apenas as próprias ferramentas são licenciadas
dessa forma; a saída das ferramentas não é considerada uma obra derivada e,
portanto, pode ser licenciada com segurança para uso do Wireshark. Uma seleção
incompleta dessas ferramentas inclui:
 - o utilitário pidl (tools/pidl) é licenciado sob a GPLv3+.

Partes do Wireshark podem ser compiladas e distribuídas como bibliotecas. Essas
partes continuam cobertas pela GPL, e NÃO pela Lesser General Public License
ou qualquer outra licença.

Se você integrar todo ou parte do Wireshark em seu próprio aplicativo e optar
por publicá-lo ou lançá-lo, então o trabalho combinado deverá ser lançado sob
os termos da GPLv2.


Aviso Legal
----------

Não há garantia, expressa ou implícita, associada a este produto.
Use por sua conta e risco.


Gerald Combs <gerald@wireshark.org>

Gilbert Ramirez <gram@alumni.rice.edu>

Guy Harris <gharris@sonic.net>