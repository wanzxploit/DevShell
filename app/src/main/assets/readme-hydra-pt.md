
				  H Y D R A

                      (c) 2001-2023 by van Hauser / THC
             <vh@thc.org> https://github.com/vanhauser-thc/thc-hydra
       Many modules were written by David (dot) Maciejak @ gmail (dot) com
                 BFG code by Jan Dlabal <dlabaljan@gmail.com>

  		    Licensed under AGPLv3 (see LICENSE file)

           Please do not use in military or secret service organizations,
                          or for illegal purposes.
      (This is the wish of the author and non-binding. Many people working
       in these organizations do not care for laws and ethics anyway.
            You are not one of the "good" ones if you ignore this.)

           NOTE: No, this is not meant to be a markdown doc! old school!


Hydra em seu estado mais atual do GitHub pode ser baixado diretamente via Docker:
```
docker pull vanhauser/hydra
```


INTRODUÇÃO
----------
O número um entre as maiores falhas de segurança são as senhas, como mostra
todo estudo sobre segurança de senhas.
Esta ferramenta é um código de prova de conceito para dar a pesquisadores e
consultores de segurança a possibilidade de demonstrar quão fácil seria obter
acesso não autorizado a um sistema remotamente.

ESTA FERRAMENTA É PARA FINS LEGAIS APENAS!

Já existem várias ferramentas de quebra de login disponíveis; no entanto,
nenhuma delas suporta mais de um protocolo para atacar ou suporta conexões
paralelizadas.

Foi testado para compilar sem problemas em Linux, Windows/Cygwin, Solaris,
FreeBSD/OpenBSD, QNX (Blackberry 10) e MacOS.

Atualmente, esta ferramenta suporta os seguintes protocolos:
 Asterisk, AFP, Cisco AAA, Cisco auth, Cisco enable, CVS, Firebird, FTP,
 HTTP-FORM-GET, HTTP-FORM-POST, HTTP-GET, HTTP-HEAD, HTTP-POST, HTTP-PROXY,
 HTTPS-FORM-GET, HTTPS-FORM-POST, HTTPS-GET, HTTPS-HEAD, HTTPS-POST,
 HTTP-Proxy, ICQ, IMAP, IRC, LDAP, MEMCACHED, MONGODB, MS-SQL, MYSQL, NCP, NNTP, Oracle Listener,
 Oracle SID, Oracle, PC-Anywhere, PCNFS, POP3, POSTGRES, Radmin, RDP, Rexec, Rlogin,
 Rsh, RTSP, SAP/R3, SIP, SMB, SMTP, SMTP Enum, SNMP v1+v2+v3, SOCKS5,
 SSH (v1 e v2), SSHKEY, Subversion, Teamspeak (TS2), Telnet, VMware-Auth,
 VNC e XMPP.

No entanto, o motor de módulos para novos serviços é muito simples, então não
demorará muito até que ainda mais serviços sejam suportados.
Sua ajuda para escrever, aprimorar ou corrigir módulos é muito apreciada!! :-)



ONDE OBTER
----------
Você sempre pode encontrar a versão de produção/lançamento mais recente do
Hydra na página do projeto em https://github.com/vanhauser-thc/thc-hydra/releases
Se você tem interesse no estado atual de desenvolvimento, o repositório
público de desenvolvimento está no GitHub:
  svn co https://github.com/vanhauser-thc/thc-hydra
 ou
  git clone https://github.com/vanhauser-thc/thc-hydra
Use a versão de desenvolvimento por sua conta e risco. Ela contém novos
recursos e novos bugs. As coisas podem não funcionar!

Alternativamente (e mais fácil), você pode baixá-lo como um contêiner Docker:
```
docker pull vanhauser/hydra
```


COMO COMPILAR
-------------
Para configurar, compilar e instalar o Hydra, basta digitar:

```
./configure
make
make install
```

Se você quiser o módulo SSH, você precisa configurar a libssh (não a libssh2!)
em seu sistema, obtenha-a em https://www.libssh.org; para suporte a ssh v1 você
também precisa adicionar a opção "-DWITH_SSH1=On" na linha de comando do cmake.
IMPORTANTE: se você compilar no macOS, você deve fazer isso - não instale a
libssh via Homebrew.

Se você usa Ubuntu/Debian, isso instalará as bibliotecas complementares
necessárias para alguns módulos opcionais (note que alguns podem não estar
disponíveis na sua distribuição):

```
apt-get install libssl-dev libssh-dev libidn11-dev libpcre3-dev \
                 libgtk-3-dev libmysqlclient-dev libpq-dev libsvn-dev \
                 firebird-dev libmemcached-dev libgpg-error-dev \
                 libgcrypt11-dev libgcrypt20-dev freetds-dev
```

Isso habilita todos os módulos e recursos opcionais, exceto Oracle,
SAP R/3, NCP e o protocolo de arquivos da Apple - que você precisará baixar e
instalar dos sites dos fornecedores.

Para todos os outros derivados de Linux e sistemas baseados em BSD, use o
instalador de software do sistema e procure por bibliotecas com nomes
similares, como no comando acima. Em todos os outros casos, você terá que
baixar todas as bibliotecas de código-fonte e compilá-las manualmente.



PLATAFORMAS SUPORTADAS
----------------------
- Todas as plataformas UNIX (Linux, *BSD, Solaris, etc.)
- MacOS (basicamente um clone de BSD)
- Windows com Cygwin (tanto IPv4 quanto IPv6)
- Sistemas móveis baseados em Linux, MacOS ou QNX (ex.: Android, iPhone, Blackberry 10, Zaurus, iPaq)



COMO USAR
---------
Se você digitar apenas `hydra`, verá um breve resumo das opções
importantes disponíveis.
Digite `./hydra -h` para ver todas as opções de linha de comando disponíveis.

Note que NENHUM arquivo de logins/senhas está incluído. Gere-os você mesmo.
Uma lista de senhas padrão, no entanto, está presente; use "dpl4hydra.sh" para
gerar uma lista.

Para usuários Linux, uma GUI GTK está disponível; experimente `./xhydra`

Para o uso via linha de comando, a sintaxe é a seguinte:
 Para atacar um alvo ou uma rede, você pode usar o novo estilo "://":
  hydra [algumas opções de linha de comando] PROTOCOL://TARGET:PORT/MODULE-OPTIONS
 O modo antigo também pode ser usado para isso e, adicionalmente, se você
 quiser especificar seus alvos a partir de um arquivo de texto, você *deve*
 usar este:

```
hydra [algumas opções de linha de comando] [-s PORT] TARGET PROTOCOL [MODULE-OPTIONS]
```

Por meio das opções de linha de comando, você especifica quais logins tentar,
quais senhas, se SSL deve ser usado, quantas tarefas paralelas devem ser
usadas para o ataque, etc.

PROTOCOL é o protocolo que você deseja usar para atacar, ex.: ftp, SMTP,
http-get ou muitos outros disponíveis
TARGET é o alvo que você deseja atacar
MODULE-OPTIONS são valores opcionais que são específicos de cada módulo de PROTOCOL

PRIMEIRO - selecione seu alvo
 Você tem três opções de como especificar o alvo que deseja atacar:
 1. Um único alvo na linha de comando: basta colocar o IP ou endereço DNS
 2. Uma faixa de rede na linha de comando: especificação CIDR como "192.168.0.0/24"
 3. Uma lista de hosts em um arquivo de texto: uma linha por entrada (veja abaixo)

SEGUNDO - selecione seu protocolo
 Tente evitar o telnet, pois ele não é confiável para detectar uma tentativa
 de login correta ou incorreta.
 Use um scanner de portas para ver quais protocolos estão habilitados no alvo.

TERCEIRO - verifique se o módulo tem parâmetros opcionais
  hydra -U PROTOCOL
  ex. hydra -U smtp

QUARTO - a porta de destino
 Isso é opcional; se nenhuma porta for fornecida, a porta padrão comum do
 PROTOCOL é usada.
 Se você especificar o uso de SSL (opção "-S"), a porta comum SSL é usada por padrão.


Se você usar a notação "://", você deve usar colchetes "[" "]" se quiser
fornecer endereços IPv6 ou notações CIDR ("192.168.0.0/24") para atacar:
  hydra [algumas opções de linha de comando] ftp://[192.168.0.0/24]/
  hydra [algumas opções de linha de comando] -6 smtps://[2001:db8::1]/NTLM

Note que tudo que o Hydra faz é somente IPv4!
Se você quiser atacar endereços IPv6, você deve adicionar a opção de linha de
comando "-6". Todos os ataques serão então somente IPv6!

Se você quiser fornecer seus alvos por meio de um arquivo de texto, você não
pode usar a notação ://, mas sim usar o estilo antigo e fornecer apenas o
protocolo (e as opções do módulo):
  hydra [algumas opções de linha de comando] -M targets.txt ftp
Você também pode fornecer a porta para cada entrada de alvo adicionando
":<porta>" após uma entrada de alvo no arquivo, ex.:

```
foo.bar.com
target.com:21
unusual.port.com:2121
default.used.here.com
127.0.0.1
127.0.0.1:2121
```

Note que se você quiser atacar alvos IPv6, você deve fornecer a opção -6
e *deve* colocar os endereços IPv6 entre colchetes no arquivo(!) assim:

```
foo.bar.com
target.com:21
[fe80::1%eth0]
[2001::1]
[2002::2]:8080
[2a01:24a:133:0:00:123:ff:1a]
```

LOGINS E SENHAS
---------------
Você tem muitas opções de como atacar com logins e senhas.
Com -l para login e -p para senha, você diz ao Hydra que este é o único
login e/ou senha a tentar.
Com -L para logins e -P para senhas, você fornece arquivos de texto com as entradas.
ex.:

```
hydra -l admin -p password ftp://localhost/
hydra -L default_logins.txt -p test ftp://localhost/
hydra -l admin -P common_passwords.txt ftp://localhost/
hydra -L logins.txt -P passwords.txt ftp://localhost/
```

Adicionalmente, você pode tentar senhas baseadas no login por meio da opção "-e".
A opção "-e" tem três parâmetros:

```
s - tentar o login como senha
n - tentar uma senha vazia
r - inverter o login e tentá-lo como senha
```

Se você quiser, ex., tentar "login como senha" e "senha vazia", você
especifica "-e sn" na linha de comando.

Mas há mais dois modos de tentar senhas além de -p/-P:
Você pode usar um arquivo de texto onde um par de login e senha é separado por
dois-pontos, ex.:

```
admin:password
test:test
foo:bar
```

Este é um formato comum de listagem de contas padrão que também é gerado pelo
gerador de arquivos de contas padrão dpl4hydra.sh fornecido com o Hydra.
Você usa tal arquivo de texto com a opção -C - note que neste modo você
não pode usar as opções -l/-L/-p/-P (porém -e nsr você pode).
Exemplo:

```
hydra -C default_accounts.txt ftp://localhost/
```

E, por fim, existe um modo de força bruta com a opção -x (que você não pode
usar com -p/-P/-C):

```
-x comprimento_mínimo:comprimento_máximo:conjunto_de_caracteres
```

A definição do conjunto de caracteres é `a` para letras minúsculas, `A` para
letras maiúsculas, `1` para números e para qualquer outra coisa, o que você
fornecer é sua representação real.
Exemplos:

```
-x 1:3:a gera senhas de comprimento 1 a 3 com todas as letras minúsculas
-x 2:5:/ gera senhas de comprimento 2 a 5 contendo apenas barras
-x 5:8:A1 gera senhas de comprimento 5 a 8 com maiúsculas e números
-x '3:3:aA1&~#\\ "\'<{([-|_^@)]=}>$%*?./§,;:!`' -v gera senhas de comprimento 3 com todos os 95 caracteres, e no modo verboso.
```

Exemplo:

```
hydra -l ftp -x 3:3:a ftp://localhost/
```

OPÇÕES ESPECIAIS PARA MÓDULOS
-----------------------------
Por meio do terceiro parâmetro de linha de comando (TARGET SERVICE OPTIONAL)
ou da opção de linha de comando -m, você pode passar uma opção para um módulo.
Muitos módulos usam isso; alguns exigem!

Para ver a opção especial de um módulo, digite:

  hydra -U <módulo>

ex.

  ./hydra -U http-post-form

As opções especiais podem ser passadas via parâmetro -m, como terceira opção
de linha de comando ou no formato serviço://alvo/opção.

Exemplos (todos são equivalentes):

```
./hydra -l test -p test -m PLAIN 127.0.0.1 imap
./hydra -l test -p test 127.0.0.1 imap PLAIN
./hydra -l test -p test imap://127.0.0.1/PLAIN
```

RESTAURANDO UMA SESSÃO ABORTADA/INTERROMPIDA
--------------------------------------------
Quando o Hydra é abortado com Control-C, morto (killed) ou falha, ele deixa
para trás um arquivo "hydra.restore", que contém todas as informações
necessárias para restaurar a sessão. Este arquivo de sessão é gravado a cada
5 minutos.
NOTE: o arquivo hydra.restore NÃO pode ser copiado para uma plataforma
diferente (ex.: de little endian para big endian, ou de Solaris para AIX)

COMO ESCANEAR/QUEBRAR ATRAVÉS DE UM PROXY
-----------------------------------------
A variável de ambiente HYDRA_PROXY_HTTP define o proxy web (isso funciona
apenas para os serviços HTTP!).
A seguinte sintaxe é válida:

```
HYDRA_PROXY_HTTP="http://123.45.67.89:8080/"
HYDRA_PROXY_HTTP="http://login:password@123.45.67.89:8080/"
HYDRA_PROXY_HTTP="proxylist.txt"
```

O último exemplo é um arquivo de texto contendo até 64 proxies (na mesma
definição de formato dos outros exemplos).

Para todos os outros serviços, use a variável HYDRA_PROXY para escanear/quebrar.
Ela usa a mesma sintaxe. ex.:

```
HYDRA_PROXY=[connect|socks4|socks5]://[login:password@]proxy_addr:proxy_port
```

por exemplo:

```
HYDRA_PROXY=connect://proxy.anonymizer.com:8000
HYDRA_PROXY=socks4://auth:pw@127.0.0.1:1080
HYDRA_PROXY=socksproxylist.txt
```

DICAS ADICIONAIS
----------------
* Ordene seus arquivos de senhas por probabilidade e use a opção -u para
  encontrar senhas muito mais rápido!
* Remova duplicatas (uniq) de seus arquivos de dicionário! Isso pode lhe
  economizar muito tempo :-)
    cat words.txt | sort | uniq > dictionary.txt
* Se você sabe que o alvo usa uma política de senhas (permitindo aos usuários
  escolher apenas uma senha com comprimento mínimo de 6, contendo pelo menos
  uma letra e um número, etc.), use a ferramenta pw-inspector, que vem junto
  com o pacote hydra, para reduzir a lista de senhas:
    cat dictionary.txt | pw-inspector -m 6 -c 2 -n > passlist.txt


SAÍDA DE RESULTADOS
-------------------

Os resultados são exibidos na saída padrão (stdio) junto com as outras
informações. Por meio da opção de linha de comando -o, os resultados também
podem ser gravados em um arquivo. Usando -b, o formato da saída pode ser
especificado. Atualmente, estes são suportados:

* `text`   - formato de texto simples
* `jsonv1` - dados JSON usando a versão 1.x do schema (definido abaixo).
* `json`   - dados JSON usando a versão mais recente do schema; atualmente,
             existe apenas a versão 1.

Se estiver usando saída JSON, o arquivo de resultados pode não ser um JSON
válido se houver erros graves ao inicializar o Hydra.


JSON Schema
-----------
Aqui está um exemplo da saída JSON. Observações sobre alguns campos:

* `errormessages` - um array de zero ou mais strings que normalmente são
   impressas no stderr ao final da execução do Hydra. O texto é bastante livre.
* `success` - indicação se o Hydra executou corretamente sem erros (**NÃO**
   se senhas foram detectadas). Este parâmetro é o valor JSON `true` ou
   `false`, dependendo da conclusão.
* `quantityfound` - Quantas combinações de usuário+senha foram descobertas.
* `jsonoutputversion` - Versão do schema, 1.00, 1.01, 1.11, 2.00,
   2.03, etc. O Hydra fará com que o segundo tuplo da versão seja sempre de
   dois dígitos para facilitar o trabalho dos processadores downstream (em
   vez de v1.1 vs v1.10). As versões de nível menor são aditivas, então 1.02
   conterá mais campos que a versão 1.00 e será compatível com versões
   anteriores. A versão 2.x quebrará algo da saída da versão 1.x.

Exemplo da versão 1.00:
```
{
    "errormessages": [
        "[ERROR] Error Message of Something",
        "[ERROR] Another Message",
        "These are very free form"
    ],
    "generator": {
        "built": "2021-03-01 14:44:22",
        "commandline": "hydra -b jsonv1 -o results.json ... ...",
        "jsonoutputversion": "1.00",
        "server": "127.0.0.1",
        "service": "http-post-form",
        "software": "Hydra",
        "version": "v8.5"
    },
    "quantityfound": 2,
    "results": [
        {
            "host": "127.0.0.1",
            "login": "bill@example.com",
            "password": "bill",
            "port": 9999,
            "service": "http-post-form"
        },
        {
            "host": "127.0.0.1",
            "login": "joe@example.com",
            "password": "joe",
            "port": 9999,
            "service": "http-post-form"
        }
    ],
    "success": false
}
```


VELOCIDADE
----------
Por meio do recurso de paralelização, esta ferramenta de quebra de senhas
pode ser muito rápida; no entanto, depende do protocolo. Os mais rápidos são
geralmente POP3 e FTP.
Experimente a opção de tarefas (-t) para acelerar as coisas! Quanto mais alto
- mais rápido ;-) (mas muito alto - e o serviço fica desabilitado)



ESTATÍSTICAS
------------
Executado contra um SuSE Linux 7.2 no localhost com um "-C FILE" contendo
295 entradas (294 tentativas de logins inválidos, 1 válido). Cada teste foi
executado três vezes (apenas para "1 tarefa" somente uma vez), e a média foi
anotada.

```
			P A R A L L E L    T A S K S
SERVICE	1	4	8	16	32	50	64	100	128
------- --------------------------------------------------------------------
telnet	23:20	5:58	2:58	1:34	1:05	0:33	0:45*	0:25*	0:55*
ftp	45:54	11:51	5:54	3:06	1:25	0:58	0:46	0:29	0:32
pop3	92:10	27:16	13:56	6:42	2:55	1:57	1:24	1:14	0:50
imap	31:05	7:41	3:51	1:58	1:01	0:39	0:32	0:25	0:21
```

(*)
Nota: os tempos do telnet podem ser MUITO diferentes para 64 a 128 tarefas!
ex.: com 128 tarefas, executando quatro vezes, resultou em tempos entre 28 e
97 segundos!
A razão para isso é desconhecida...

palpites por tarefa (arredondados para cima):

  295	74	38	19	10	6	5	3	3

palpites possíveis por conexão (depende do software e da configuração do
servidor):

  telnet	4
	ftp	6
	pop3	1
	imap	3



BUGS & RECURSOS
---------------
Hydra:
Envie um e-mail para mim ou para David se você encontrar bugs ou se tiver
escrito um novo módulo.
vh@thc.org (e coloque "antispam" na linha de assunto)


Você deve usar PGP para criptografar e-mails para vh@thc.org :

```
-----BEGIN PGP PUBLIC KEY BLOCK-----
Version: GnuPG v3.3.3 (vh@thc.org)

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
zB3yrr+vYBT0uDWmxwPjiJs=
=ytEf
-----END PGP PUBLIC KEY BLOCK-----
```
