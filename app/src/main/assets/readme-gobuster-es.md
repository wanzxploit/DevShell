# Gobuster

[![Go Report Card](https://goreportcard.com/badge/github.com/OJ/gobuster/v3)](https://goreportcard.com/report/github.com/OJ/gobuster/v3) [![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://github.com/OJ/gobuster/blob/master/LICENSE) [![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

## 💻 Introducción

> Una herramienta de fuerza bruta rápida y flexible escrita en Go

**Gobuster** es una herramienta de fuerza bruta de directorios/archivos, DNS y hosts virtuales de alto rendimiento escrita en Go. Está diseñada para ser rápida, confiable y fácil de usar para profesionales de la seguridad y pentesters.

## ✨ Características

- 🚀 **Alto rendimiento**: Escaneo multiproceso con concurrencia configurable
- 🔍 **Múltiples modos**: Modos de directorio, DNS, host virtual, S3, GCS, TFTP y fuzzing
- 🛡️ **Enfocado en seguridad**: Construido para pruebas de penetración y evaluaciones de seguridad
- 🐳 **Soporte de Docker**: Disponible como contenedor Docker
- 🔧 **Extensible**: Escaneo basado en patrones y wordlists personalizadas

## 🎯 ¿Qué puede hacer Gobuster?

- **Enumeración de directorios/archivos web**: Descubre directorios y archivos ocultos en servidores web
- **Descubrimiento de subdominios DNS**: Encuentra subdominios con soporte de comodines (wildcards)
- **Detección de hosts virtuales**: Identifica hosts virtuales en servidores web objetivo
- **Enumeración de almacenamiento en la nube**: Descubre buckets abiertos de Amazon S3 y Google Cloud Storage
- **Descubrimiento de archivos TFTP**: Encuentra archivos en servidores TFTP
- **Fuzzing personalizado**: Fuzzing flexible con parámetros personalizables

## 🚀 Inicio rápido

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

## 📦 Instalación

### Instalación rápida (Recomendada)

```bash
go install github.com/OJ/gobuster/v3@latest
```

**Requisitos**: Go 1.24 o superior

### Métodos de instalación alternativos

#### Usando versiones binarias

Descarga los binarios precompilados desde la [página de releases](https://github.com/OJ/gobuster/releases).

#### Usando Docker

```bash
# Pull the latest image
docker pull ghcr.io/oj/gobuster:latest

# Run gobuster in Docker
docker run --rm -it ghcr.io/oj/gobuster:latest dir -u https://example.com -w /usr/share/wordlists/dirb/common.txt
```

#### Compilando desde el código fuente

```bash
git clone https://github.com/OJ/gobuster.git
cd gobuster
go mod tidy
go build
```

### Solución de problemas de instalación

Si encuentras problemas:

- Asegúrate de que Go versión 1.24+ esté instalado: `go version`
- Revisa tus variables de entorno `$GOPATH` y `$GOBIN`
- Verifica que `$GOPATH/bin` esté en tu `$PATH`

## 🎯 Uso

Gobuster utiliza un enfoque basado en modos. Cada modo está diseñado para tareas de enumeración específicas:

```bash
gobuster [modo] [opciones]
```

### Obtener ayuda

```bash
gobuster help                   # Show general help
gobuster help [mode]            # Show help for specific mode
gobuster [mode] --help          # Alternative help syntax
```

### 📊 Modos disponibles

#### 🌐 Modo directorio (`dir`)

Enumera directorios y archivos en servidores web.

**Uso básico:**

```bash
gobuster dir -u https://example.com -w wordlist.txt
```

**Opciones avanzadas:**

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

Descubre subdominios mediante resolución DNS.

**Uso básico:**

```bash
gobuster dns -do example.com -w wordlist.txt
```

**Opciones avanzadas:**

```bash
# Use custom DNS server
gobuster dns -do example.com -w wordlist.txt -r 8.8.8.8:53

# Increase threads for faster scanning
gobuster dns -do example.com -w wordlist.txt -t 50
```

#### 🏠 Modo host virtual (`vhost`)

Descubre hosts virtuales en servidores web.

**Uso básico:**

```bash
gobuster vhost -u https://example.com --append-domain -w wordlist.txt
```

#### ☁️ Modo S3 (`s3`)

Enumera buckets de Amazon S3.

**Uso básico:**

```bash
gobuster s3 -w bucket-names.txt
```

**Con salida de depuración:**

```bash
gobuster s3 -w bucket-names.txt --debug
```

#### 🖥️ Modo TFTP (`tftp`)

Enumera archivos en servidores tftp.

**Uso básico:**

```bash
gobuster tftp -s 10.0.0.1 -w wordlist.txt
```

#### ☁️ Modo GCS (`gcs`)

Enumera buckets de Google Cloud Storage.

**Uso básico:**

```bash
gobuster gcs -w bucket-names.txt
```

**Con salida de depuración:**

```bash
gobuster gcs -w bucket-names.txt --debug
```

#### 🔧 Modo Fuzz (`fuzz`)

Fuzzing personalizado con la palabra clave `FUZZ`.

**Uso básico:**

```bash
gobuster fuzz -u https://example.com?FUZZ=test -w wordlist.txt
```

**Ejemplos avanzados:**

```bash
# Fuzz URL parameters
gobuster fuzz -u https://example.com?param=FUZZ -w wordlist.txt

# Fuzz headers
gobuster fuzz -u https://example.com -H "X-Custom-Header: FUZZ" -w wordlist.txt

# Fuzz POST data
gobuster fuzz -u https://example.com -d "username=admin&password=FUZZ" -w passwords.txt
```

## 💰 Soporte

[![Backers on Open Collective](https://opencollective.com/gobuster/backers/badge.svg)](https://opencollective.com/gobuster) [![Sponsors on Open Collective](https://opencollective.com/gobuster/sponsors/badge.svg)](https://opencollective.com/gobuster)

### ¿Te encanta esta herramienta? ¡Apóyanos!

Si ya nos estás apoyando, eres genial. Si no, ¡también está bien! ¿Quieres apoyarnos? [Conviértete en backer](https://opencollective.com/gobuster#backer)!

[![Backers](https://opencollective.com/gobuster/backers.svg?width=890)](https://opencollective.com/gobuster#backers)

Todos los fondos donados a este proyecto se donarán a organizaciones benéficas. Un registro completo de las donaciones benéficas estará disponible en este repositorio a medida que se procesen.

## 💡 Casos de uso comunes

### Pruebas de seguridad de aplicaciones web

```bash
# Comprehensive directory enumeration
gobuster dir -u https://target.com -w /usr/share/wordlists/dirbuster/directory-list-2.3-medium.txt -x php,html,js,txt,asp,aspx,jsp

# API endpoint discovery
gobuster dir -u https://api.target.com -w /usr/share/wordlists/dirb/common.txt -x json

# Admin panel discovery
gobuster dir -u https://target.com -w admin-panels.txt -s 200,301,302,403
```

### Reconocimiento DNS

```bash
# Comprehensive subdomain enumeration
gobuster dns -do target.com -w /usr/share/wordlists/dnsrecon/subdomains-top1mil-5000.txt -t 50
```

### Evaluación de almacenamiento en la nube

```bash
# S3 bucket enumeration with patterns
gobuster s3 -w company-names.txt -v

# GCS bucket enumeration
gobuster gcs -w company-names.txt -v
```

## 🔧 Solución de problemas

### Problemas comunes

#### "Permiso denegado" o "Acceso denegado"

- Prueba reducir la cantidad de hilos con la flag `-t`
- Añade demoras entre solicitudes con `--delay`
- Usa un user agent diferente con la flag `-a`

#### "Tiempo de conexión agotado"

- Aumenta el timeout con la flag `--timeout`
- Reduce la cantidad de hilos para objetivos más lentos
- Revisa tu conexión a internet

#### "No se encontraron resultados"

- Verifica que la URL objetivo sea accesible
- Prueba con wordlists diferentes
- Revisa el filtrado por código de estado con la flag `-s`

### Problemas de rendimiento

#### Escaneo lento

- Aumenta la cantidad de hilos con la flag `-t` (pero ten cuidado de no saturar el objetivo)
- Usa wordlists más pequeñas y más específicas

## 🎯 Mejores prácticas

### Directrices para pruebas de seguridad

1. **Obtén siempre la autorización adecuada** antes de probar cualquier objetivo
2. **Comienza con recuentos bajos de hilos** para evitar saturar los servidores
3. **Usa wordlists apropiadas** para la tecnología del objetivo
4. **Respeta los límites de tasa** e implementa demoras si es necesario
5. **Monitorea tu tráfico de red** para evitar ser detectado

### Selección de wordlists

- **Para aplicaciones web**: Usa wordlists específicas por tecnología (PHP, ASP.NET, etc.)
- **Para APIs**: Enfócate en endpoints de API comunes y patrones de versionado
- **Para DNS**: Usa wordlists específicas de subdominios con patrones comunes
- **Para almacenamiento en la nube**: Usa patrones específicos de empresas/marcas

### Gestión de la salida

```bash
# Save results to file
gobuster dir -u https://example.com -w wordlist.txt -o results.txt

# Use quiet mode for clean output
gobuster dir -u https://example.com -w wordlist.txt -q
```

## 📚 Recursos adicionales

### Wordlists recomendadas

- **SecLists**: [https://github.com/danielmiessler/SecLists](https://github.com/danielmiessler/SecLists)
- **FuzzDB**: [https://github.com/fuzzdb-project/fuzzdb](https://github.com/fuzzdb-project/fuzzdb)
- **Seclists DNS**: [https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS](https://github.com/danielmiessler/SecLists/tree/master/Discovery/DNS)

---

**¡Feliz hacking! 🚀**

_Recuerda: Prueba siempre de manera responsable y con la autorización adecuada._

# Cambios

<details>

<summary>3.8.2</summary>

## 3.8.2

- Corregido el modo expandido para mostrar de nuevo la URL completa

</details>

<details>

<summary>3.8.1</summary>

## 3.8.1

- Corregido el modo expandido que mostraba las entradas dos veces

</details>

<details>

<summary>3.8</summary>

## 3.8

- Añadida la flag exclude-hostname-length para ajustar dinámicamente exclude-length, por @0xyy66
- Corregido el fuzzing de parámetros de consulta
- Añadida la flag `--force` en el modo `dir` para continuar la ejecución si ocurren errores de prechequeo

</details>

<details>

<summary>3.7</summary>

## 3.7

- usa una nueva librería cli
- muchas más opciones cortas gracias a la nueva librería cli
- mensajes de error más amigables para el usuario
- limpieza del modo DNS
- renombrado `show-cname` a `check-cname` en el modo dns
- eliminada la flag `verbose` e introducido `debug` en su lugar
- el comando version ahora también muestra algunas variables de compilación para más información
- cambiado a otra librería pkcs12 para soportar p12 generados con openssl3 que usan HMAC SHA256
- los comentarios en las wordlists (cadenas que comienzan con #) ya no se ignoran
- aviso en el modo vhost si es posible que se haya olvidado el switch --append-domain
- permite excluir código de estado y longitud en el modo vhost
- añadido automaxprocs para su uso en docker con límites de cpu
- registro de las peticiones http con debug habilitado
- permite hacer fuzzing del header Host en el modo fuzz
- desactiva automáticamente la salida de progreso cuando la salida es redirigida
- corregidos los caracteres especiales extra cuando se ejecuta con `--no-progress`
- aviso al usar el modo vhost con un proxy y urls basadas en http, ya que esto podría no funcionar como se espera
- añadidos los parámetros `interface` y `local-ip` para especificar la interfaz de salida para las peticiones http
- añadido soporte para renegociación TLS
- corregido el progreso con patrones, por @acammack
- corregido el descubrimiento de copias de seguridad, por @acammack
- soporte del protocolo tcp en servidores dns
- añadido soporte para parámetros de consulta de URL

</details>

<details>
<summary>3.6</summary>

## 3.6

- Parámetro de desplazamiento (offset) de la wordlist para saltar x líneas de la wordlist
- se evitan las barras dobles al construir una URL en el modo dir
- se permiten múltiples valores y rangos en `--exclude-length`
- parámetro `no-fqdn` en la fuerza bruta dns para deshabilitar el uso de los dominios de búsqueda del sistema. Esto debería acelerar la ejecución si tienes configurados algunos dominios de búsqueda. [https://github.com/OJ/gobuster/pull/418](https://github.com/OJ/gobuster/pull/418)

</details>

<details>
<summary>3.5</summary>

## 3.5

- Se permiten rangos en el código de estado y en la lista negra de códigos de estado. Ejemplo: 200,300-305,404

</details>

<details>
<summary>3.4</summary>

## 3.4

- Habilitado el soporte de TLS1.0 y TLS1.1
- Añadido el modo TFTP para buscar archivos en servidores tftp

</details>

<details>
<summary>3.3</summary>

## 3.3

- Soporte de certificados de cliente TLS / mtls
- soporte para cargar extensiones desde un archivo
- soporte de fuzzing del cuerpo POST, headers HTTP y basic auth
- nueva opción para no canonicalizar los nombres de los headers

</details>

<details>
<summary>3.2</summary>

## 3.2

- Uso de go 1.19
- uso de contexts de la manera correcta
- eliminada la flag wildcard (excepto en el modo DNS)
- salida con colores
- reintento en caso de timeout
- enumeración de buckets de google cloud
- corregidos los errores de referencia nil

</details>

<details>
<summary>3.1</summary>

## 3.1

- enumeración de buckets públicos de AWS S3
- modo fuzzing
- especificación del método HTTP
- añadido soporte para patrones. Ahora puedes especificar un archivo que contenga patrones que se aplican a cada palabra, uno por línea. Cada aparición del término `{GOBUSTER}` en él se reemplazará por el elemento actual de la wordlist. Úsalo con precaución, ya que esto puede provocar un gran aumento en el número de peticiones emitidas.
- La flag abreviada `p` que estaba asignada a proxy ahora la usa la flag de patrones

</details>

<details>
<summary>3.0</summary>

## 3.0

- Nuevas opciones de CLI, por lo que los modos quedan estrictamente separados (`-m` ¡ha desaparecido!)
- Optimizaciones de rendimiento y mejor manejo de conexiones
- Capacidad de enumerar nombres de vhost
- Opción para suministrar headers HTTP personalizados

</details>
