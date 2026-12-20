# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 Introdução

> Uma ferramenta de força bruta rápida e flexível escrita em Go

O **Gobuster** é uma ferramenta de força bruta de diretórios/arquivos, DNS e hosts virtuais de alto desempenho escrita em Go. Ela foi projetada para ser rápida, confiável e fácil de usar para profissionais de segurança e testadores de penetração.

## ✨ Recursos

- 🚀 **Alto Desempenho**: Varredura multithread com concorrência configurável
- 🔍 **Múltiplos Modos**: Modos de diretório, DNS, host virtual, S3, GCS, TFTP e fuzzing
- 🛡️ **Focado em Segurança**: Criado para testes de penetração e avaliações de segurança
- 🐳 **Suporte a Docker**: Disponível como contêiner Docker
- 🔧 **Extensível**: Varredura baseada em padrões e wordlists personalizadas

## 🎯 O Que o Gobuster Pode Fazer?

- **Enumeração de Diretórios/Arquivos Web**: Descubra diretórios e arquivos ocultos em servidores web
- **Descoberta de Subdomínios DNS**: Encontre subdomínios com suporte a curingas (wildcard)
- **Detecção de Hosts Virtuais**: Identifique hosts virtuais em servidores web alvo
- **Enumeração de Armazenamento em Nuvem**: Descubra buckets abertos do Amazon S3 e do Google Cloud Storage
- **Descoberta de Arquivos TFTP**: Encontre arquivos em servidores TFTP
- **Fuzzing Personalizado**: Fuzzing flexível com parâmetros personalizáveis

## 🚀 Início Rápido

```bash
# Install gobuster
go install github.com/OJ/gobuster/v3@latest

# Basic directory enumeration
gobuster dir -u https://example.com -w /path/to/wordlist.txt

# DNS subdomain enumeration
gobuster dns -do example.com -w /path/to/wordlist.txt

# Virtual host discovery
gobuster vhost -u https://example.com -w /path/to/wordlist.txt

# S3 bucket enumeration
gobuster s3 -w /path/to/bucket-names.txt
```

## 📦 Instalação

### Instalação Rápida (Recomendada)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**Requisitos**: Go 1.24 ou superior

### Métodos Alternativos de Instalação

#### Usando Releases Binários

Baixe os binários pré-compilados da [página de releases](https://github.com/OJ/gobuster/releases).

#### Usando Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### Compilando a Partir do Código-Fonte

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### Solução de Problemas da Instalação

Se você encontrar problemas:

- Verifique se o Go 1.24+ está instalado: `go version`
- Confira suas variáveis de ambiente `$GOPATH` e `$GOBIN`
- Verifique se `$GOPATH/bin` está no seu `$PATH`

## 🎯 Uso

O Gobuster usa uma abordagem baseada em modos. Cada modo é projetado para tarefas de enumeração específicas:

```bash
gobuster [mode] [options]
```

### Obtendo Ajuda

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 Modos Disponíveis

#### 🌐 Modo de Diretório (`dir`)

Enumera diretórios e arquivos em servidores web.

**Uso Básico:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**Opções Avançadas:**

```bash
# With file extensions
gobuster dir -u https://example.com -w wordlist.txt -x php,html,js,txt

# With custom headers and cookies
gobuster dir -u https://example.com -w wordlist.txt -H "Authorization: Bearer token" -c "session=value"

# Show response length
gobuster dir -u https://example.com -w wordlist.txt -l

# Filter by status codes
gobuster dir -u https://example.com -w wordlist.txt -s 200,301,302
```

#### 🔍 Modo DNS (`dns`)

Descobre subdomínios por meio de resolução DNS.

**Uso Básico:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**Opções Avançadas:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 Modo de Host Virtual (`vhost`)

Descobre hosts virtuais em servidores web.

**Uso Básico:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ Modo S3 (`s3`)

Enumera buckets do Amazon S3.

**Uso Básico:**

```bash
gobuster s3 -w bucket-names.txt
```

**Com Saída de Depuração:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ Modo TFTP (`tftp`)

Enumera arquivos em servidores TFTP.

**Uso Básico:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ Modo GCS (`gcs`)

Enumera buckets do Google Cloud Storage.

**Uso Básico:**

```bash
gobuster gcs -w bucket-names.txt
```

**Com Saída de Depuração:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Modo Fuzz (`fuzz`)

Fuzzing personalizado com a palavra-chave `FUZZ`.

**Uso Básico:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**Exemplos Avançados:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 Apoio

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### Gosta desta ferramenta? Apoie-a!

Se você já nos apoia, você é demais. Se não apoia, tudo bem também! Quer nos apoiar? [Torne-se um apoiador](https://opencollective.com/gobuster#backer)!

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

Todos os fundos doados a este projeto serão doados para instituições de caridade. Um registro completo das doações para caridade estará disponível neste repositório à medida que forem processadas.

## 💡 Casos de Uso Comuns

### Testes de Segurança de Aplicações Web

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### Reconhecimento DNS

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### Avaliação de Armazenamento em Nuvem

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 Solução de Problemas

### Problemas Comuns

#### "Permission Denied" ou "Access Denied"

- Tente reduzir o número de threads com a flag `-t`
- Adicione atrasos entre as requisições com `--delay`
- Use um user agent diferente com a flag `-a`

#### "Connection Timeout"

- Aumente o tempo limite com a flag `--timeout`
- Reduza o número de threads para alvos mais lentos
- Verifique sua conexão com a internet

#### "No Results Found"

- Verifique se a URL do alvo está acessível
- Experimente wordlists diferentes
- Confira a filtragem por códigos de status com a flag `-s`

### Problemas de Desempenho

#### Varredura Lenta

- Aumente o número de threads com a flag `-t` (mas tome cuidado para não sobrecarregar o alvo)
- Use wordlists menores e mais direcionadas

## 🎯 Boas Práticas

### Diretrizes para Testes de Segurança

1. **Sempre obtenha a autorização adequada** antes de testar qualquer alvo
2. **Comece com contagens de threads baixas** para evitar sobrecarregar os servidores
3. **Use wordlists apropriadas** para a tecnologia do alvo
4. **Respeite os limites de taxa** e implemente atrasos, se necessário
5. **Monitore seu tráfego de rede** para evitar detecção

### Seleção de Wordlists

- **Para aplicações web**: Use wordlists específicas por tecnologia (PHP, ASP.NET, etc.)
- **Para APIs**: Foque em endpoints de API comuns e padrões de versionamento
- **Para DNS**: Use wordlists específicas de subdomínios com padrões comuns
- **Para armazenamento em nuvem**: Use padrões específicos de empresas/marcas

### Gerenciamento de Saída

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 Recursos Adicionais

### Wordlists Recomendadas

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**Feliz hacking! 🚀**

_Lembre-se: sempre teste de forma responsável e com a autorização adequada._

# Mudanças

<details>

<summary>3.8.2</summary>

## 3.8.2

- Corrigido o modo expandido para mostrar a URL completa novamente

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Corrigido o modo expandido que exibia as entradas duas vezes

</details>

<details>

<summary>3.8</summary>

## 3.8

- Adição da flag exclude-hostname-length para ajustar dinamicamente o exclude-length, por @0xyy66
- Correção dos parâmetros de query do Fuzzing
- Adição da flag `--force` no modo `dir` para continuar a execução se ocorrerem erros de precheck

</details>

<details>

<summary>3.7</summary>

## 3.7

- uso de uma nova biblioteca de CLI
- muito mais opções curtas graças à nova biblioteca de CLI
- mensagens de erro mais amigáveis ao usuário
- limpeza do modo DNS
- renomeado `show-cname` para `check-cname` no modo dns
- eliminação da flag `verbose` e introdução do `debug` em seu lugar
- o comando version agora também mostra algumas variáveis de build para mais informações
- migração para outra biblioteca pkcs12 para suportar p12s gerados com openssl3 que usam SHA256 HMAC
- comentários em wordlists (strings que começam com #) não são mais ignorados
- aviso no modo vhost caso a opção --append-domain possa ter sido esquecida
- permissão para excluir código de status e comprimento no modo vhost
- adição do automaxprocs para uso no docker com limites de CPU
- registro das requisições http com o debug habilitado
- permissão de fuzzing do header Host no modo fuzz
- desativação automática da saída de progresso quando a saída é redirecionada
- correção de caracteres especiais extras ao executar com `--no-progress`
- aviso ao usar o modo vhost com um proxy e URLs baseadas em http, pois isso pode não funcionar como esperado
- adição dos parâmetros `interface` e `local-ip` para especificar a interface de saída das requisições http
- adição de suporte à renegociação TLS
- correção do progresso com padrões, por @acammack
- correção da descoberta de backups, por @acammack
- suporte ao protocolo tcp em servidores dns
- adição de suporte a parâmetros de query de URL

</details>

<details>
<summary>3.6</summary>

## 3.6

- Parâmetro de offset da wordlist para pular x linhas do início da wordlist
- prevenção de barras duplas ao construir uma URL no modo dir
- permissão de múltiplos valores e intervalos no `--exclude-length`
- parâmetro `no-fqdn` no brute force de dns para desativar o uso dos domínios de busca do sistema. Isso deve acelerar a execução se você tiver configurado alguns domínios de busca. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Suporte a intervalos (ranges) no código de status e na blacklist de códigos de status. Exemplo: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Habilitação do suporte a TLS1.0 e TLS1.1
- Adição do modo TFTP para buscar arquivos em servidores tftp

</details>

<details>
<summary>3.3</summary>

## 3.3

- Suporte a certificados de cliente TLS / mtls
- suporte ao carregamento de extensões a partir de arquivo
- suporte a fuzzing do corpo POST, headers HTTP e basic auth
- nova opção para não canonicalizar os nomes dos headers

</details>

<details>
<summary>3.2</summary>

## 3.2

- Uso do go 1.19
- uso de contexts da maneira correta
- eliminação da flag wildcard (exceto no modo DNS)
- saída colorida
- nova tentativa em caso de timeout
- enumeração de buckets do Google Cloud
- correção de erros de referência nula

</details>

<details>
<summary>3.1</summary>

## 3.1

- enumeração de buckets públicos da AWS S3
- modo de fuzzing
- especificação do método HTTP
- adição de suporte a padrões. Agora você pode especificar um arquivo contendo padrões que são aplicados a cada palavra, um por linha. Cada ocorrência do termo `{GOBUSTER}` nele será substituída pelo item atual da wordlist. Use com cautela, pois isso pode aumentar bastante o número de requisições emitidas.
- A flag abreviada `p`, que era atribuída ao proxy, agora é usada pela flag de padrões (pattern)

</details>

<details>
<summary>3.0</summary>

## 3.0

- Novas opções de CLI para que os modos fiquem estritamente separados (`-m` foi removido!)
- Otimizações de desempenho e melhor tratamento de conexões
- Capacidade de enumerar nomes de vhosts
- Opção para fornecer headers HTTP personalizados

</details>
