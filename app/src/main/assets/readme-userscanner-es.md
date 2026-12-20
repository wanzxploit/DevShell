# User Scanner

<p align="center">
  <img src="https://github.com/user-attachments/assets/49ec8d24-665b-4115-8525-01a8d0ca2ef4" alt="User Scanner Logo" width="600" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1.5.2.5-blueviolet?style=for-the-badge&logo=github" />
  <img src="https://img.shields.io/pepy/dt/user-scanner?style=for-the-badge" />
  <a href="https://discord.gg/tVNrKVXb49" target="_blank">
     <img src="https://img.shields.io/badge/Discord-Join%20Chat-7289da?style=for-the-badge&logo=discord&logoColor=white" alt="Discord" />
  </a>
  <a href="https://user-scanner.app?utm_source=github&utm_medium=readme&utm_campaign=repo-badge" target="_blank">
     <img src="https://img.shields.io/badge/Web%20App-user--scanner.app-000000?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Web App" />
  </a>
</p>


<p align="center">
  <a href="https://trendshift.io/repositories/16556" target="_blank">
    <img src="https://trendshift.io/api/badge/repositories/16556" alt="kaifcodec%2Fuser-scanner | Trendshift" width="250" height="55"/>
  </a>
</p>

---

Una poderosa **suite OSINT 2-en-1** diseñada para la **Inteligencia profunda de Correos Electrónicos y Nombres de Usuario**.

Con **2720+ vectores de escaneo en total**—incluyendo **210+ sitios integrados para correos electrónicos** y **2510+ plataformas de nombres de usuario**—puedes mapear huellas digitales, analizar el comportamiento del objetivo, descubrir intereses, metadatos completos de nombres de usuario y verificar registros de cuentas en segundos.

---

## 💖 Patrocinado por

<p align="center">
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank">
    <img width="800" height="250" alt="WebVetted Sponsor Banner" src="https://github.com/user-attachments/assets/a18398f5-193e-4659-87d6-ccdbf6d4d4c2" />
  </a>
  <br>
  <em><strong>Ve más allá de la enumeración de cuentas.</strong> WebVetted convierte un correo electrónico o un nombre de usuario en una investigación de identidad completa con enriquecimiento OSINT profundo, inteligencia de filtraciones, análisis con IA y un grafo de identidad interactivo.</em>
  <br>
  <a href="https://webvetted.com/user-scanner?ref=github&utm_source=github" target="_blank"><strong>Iniciar una Investigación →</strong></a>
</p>

---

<p align="center">
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="banner-github" src="https://github.com/user-attachments/assets/05ca5b27-f9b4-4385-b0cf-768fbad05c39" />
  </a>
  <br>
  <em><strong>Plataforma OSINT integral para investigadores y analistas profesionales.</strong> Búsqueda inversa de correos electrónicos, números de teléfono y nombres de usuario en más de 250 módulos. Automatiza tu recolección de inteligencia con nuestras potentes herramientas.</em>
  <br>
  <a href="https://noimosiny.com/?utm_campaign=userscanner&utm_source=github" target="_blank"><strong>Comenzar →</strong></a>
</p>

---

<p align="center">
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank">
    <img width="750" style="max-width: 100%; height: auto;" alt="Proxy-Seller Banner" src="https://github.com/user-attachments/assets/d6f7db09-f532-4b51-82fb-8d3d976fe1d5" />
  </a>
  <br>
  <strong>Obtén proxies confiables para web scraping y automatización. Usa el código promocional <em>KAIF15</em> para un 15% de DESCUENTO!</strong>
  <br>
  <a href="https://proxy-seller.com/?partner=A711D0DB08424F5A" target="_blank"><strong>Comienza con un 15% de DESCUENTO →</strong></a>
</p>

---

<p align="center">
  🔍 <strong>¿Buscas OSINT de números de teléfono?</strong> Echa un vistazo a nuestro otro proyecto <a href="https://github.com/kaifcodec/phonsint"><strong>phonsint</strong></a> para descubrir cuentas, correos enmascarados y fotos de perfil sin ninguna alerta SMS. 
  <a href="https://github.com/kaifcodec/phonsint"><strong>Explorar phonsint →</strong></a>
</p>

## ✨ Características clave

- 🔎 **OSINT profundo de correos y nombres de usuario:** Consulta registros de correos electrónicos y realiza perfiles avanzados de nombres de usuario en más de 2710 plataformas.
- 👤 **Extracción de metadatos enriquecidos:** Extrae avatares, descripciones bio, número de seguidores, números UID, estados de vendedor y atributos de cuentas.
- 🔀 **Motor de Escaneo Cruzado y Pivoteo:** Extrae handles, enlaces de perfiles y direcciones de correo expuestas de los escaneos iniciales, pivotando automáticamente a través de vectores de objetivo secundarios.
- 🤖 **Servidor Model Context Protocol (MCP):** Integración nativa con agentes de IA para Claude Desktop, Cursor, Antigravity y LLMs, permitiendo ejecutar escaneos OSINT autónomos y pivoteos recursivos.
- 🛡️ **Inteligencia de filtraciones Infostealer de Hudson Rock:** Consulta los registros de filtraciones de malware infostealer usando la flag `--hudson` para correlación de objetivos de alta prioridad.
- ⚡ **Motor paralelo de alto rendimiento:** Impulsado por `httpx` y `curl_cffi` para máxima concurrencia con suplantación automatizada de huellas TLS.
- 🔀 **Generador de permutaciones y alias:** Generación de variaciones de nombres de usuario basadas en comodines para detectar typosquatting o alias alternativos.
- 📂 **Informes en múltiples formatos:** Exportaciones automatizadas a **PDF** (con fotos de perfil), **JSON** y **CSV** para integración en pipelines.
- 🌐 **Pivoteo avanzado de proxies:** Rotación de proxies integrada con autodetección de protocolo (`http`, `socks5`) y comprobación de accesibilidad previa al escaneo (`--validate-proxies`).
- 🎨 **UI de terminal responsiva:** Seguimiento dinámico del progreso, cuadrículas de categorías autoadaptativas (`-lu`/`-le`) e informes de estado claros.

---

## 🚀 Instalación

### 🐍 Vía PyPI (Recomendado)

```bash
# Upgrade pip and install user-scanner
python3 -m pip install --upgrade pip
pip install user-scanner

# Optional: Install with MCP Server support for AI agents
pip install "user-scanner[mcp]"
```

### 📦 Configuración de entorno virtual

```bash
# Create and activate virtual environment
python3 -m venv .venv
source .venv/bin/activate  # On Windows: .venv\Scripts\Activate.ps1

# Install package
pip install user-scanner
```

### ❄️ Vía Nix (Linux y macOS)

```bash
# Run instantly without installing permanently
nix run github:kaifcodec/user-scanner/main -- --help

# Drop into a temporary shell with user-scanner active
nix shell github:kaifcodec/user-scanner/main
```

---

## 💻 Guía de uso

### 1. Escaneo básico de nombres de usuario y correos electrónicos

Escanea un solo nombre de usuario o dirección de correo en todos los módulos de plataformas disponibles:

```bash
user-scanner -u johndoe             # Single username scan
user-scanner -e johndoe@gmail.com   # Single email scan
user-scanner -u johndoe --email-domains global  # Try johndoe across provider domains
```

### 2. Inteligencia de escaneo cruzado y pivoteo

Un escaneo de correo demuestra que existe una cuenta, pero rara vez revela un handle. `--cross-scan` extrae handles expuestos, enlaces de perfiles y direcciones de correo secundarias de los perfiles del objetivo, pivotando hacia un reconocimiento de múltiples pasadas en todas las plataformas coincidentes:

| Dirección de pivote | Qué extrae |
| :--- | :--- |
| `-e` → **username** | Handles o enlaces sociales expuestos en el perfil registrado de un correo |
| `-u` → **username** | Alias secundarios publicados en los perfiles sociales del objetivo |
| `-u` → **email** | Direcciones de correo públicas publicadas en las páginas de perfil del objetivo |
| `-e` → **email** | Direcciones secundarias expuestas por los perfiles iniciales del correo |

```bash
user-scanner -u johndoe --cross-scan                                  # Pivot from username scan
user-scanner -e johndoe@gmail.com --cross-scan                        # Pivot from email scan
user-scanner -e johndoe@gmail.com --cross-scan --cross-links verified # Platform-verified links only
user-scanner -u johndoe --cross-scan --cross-depth 2        # Follow links two hops deep
```

> 💡 *Para puntuaciones de confianza, reglas de clasificación de enlaces y modelos de costos, consulta **[docs/CROSS_SCAN.md](docs/CROSS_SCAN.md)**.*

### 3. Inteligencia de filtraciones de malware de Hudson Rock

Comprueba si un nombre de usuario o dirección de correo del objetivo ha sido expuesto en **registros de infección por malware infostealer**:

```bash
user-scanner -u johndoe --hudson             # Username malware log check
user-scanner -e johndoe@gmail.com --hudson   # Email malware log check
```

> 🖼️ *Para ver capturas de pantalla de la terminal y vistas previas visuales de la salida, consulta **[docs/EXAMPLES.md](docs/EXAMPLES.md)**.*

### 4. Escaneo por categorías y módulos específicos

Escanea categorías específicas o módulos individuales, o lista los módulos disponibles en una cuadrícula responsiva:

```bash
user-scanner -u johndoe -c dev                # Developer platforms only
user-scanner -e johndoe@gmail.com -m github   # Single module check
user-scanner -u johndoe -m github,instagram   # Specific comma-separated modules

user-scanner -lu                              # List user categories & modules grid
user-scanner -le                              # List email categories & modules grid
```

### 5. Escaneo masivo de archivos

Escanea múltiples objetivos desde un archivo de entrada (un objetivo por línea):

```bash
user-scanner -uf usernames.txt   # Bulk username scan
user-scanner -ef emails.txt      # Bulk email scan
```

### 6. Exportación de informes, opciones y proxies

```bash
# Export results to PDF, JSON, or CSV
user-scanner -u johndoe -f pdf -o report.pdf
user-scanner -u johndoe -f json -o results.json

# Verbose URL reporting and show all results (including not found)
user-scanner -u johndoe -v --all

# Rotate proxies with a pre-scan reachability check
user-scanner -u johndoe -P proxies.txt --validate-proxies
```

### 7. Integración con agentes de IA y LLM (servidor MCP)

Conecta `user-scanner` directamente con asistentes de programación con IA y plataformas LLM a través del **Model Context Protocol (MCP)**. Esto permite que los agentes de IA (Claude Desktop, Cursor, Antigravity, Open-WebUI) investiguen de forma autónoma handles y correos, pivoteen sobre perfiles expuestos y analicen huellas digitales.

#### Iniciando el servidor

```bash
# Start the MCP server over standard I/O (stdio)
user-scanner-mcp

# Optional: Enable verbose logging to stderr
user-scanner-mcp -v
```

#### Configuración del cliente MCP

Añade `user-scanner` a la configuración de tu cliente (p. ej. `claude_desktop_config.json` o `mcp_config.json`):

```json
{
  "mcpServers": {
    "user-scanner": {
      "command": "user-scanner-mcp"
    }
  }
}
```

#### Herramientas de IA expuestas

| Herramienta | Descripción | Capacidades |
| :--- | :--- | :--- |
| `scan_username` | OSINT profundo de nombres de usuario y enriquecimiento de perfiles en plataformas | Escaneos dirigidos (`category`, `module`), `cross_scan` recursivo, inyección de proxies, interruptores de verbosidad |
| `scan_email` | Verificación profunda de correos y descubrimiento de cuentas en plataformas | Definición del alcance del objetivo, pivoteo automatizado de enlaces (`cross_scan`), proxies personalizados, interruptores de verbosidad |
| `list_available_modules` | Catálogo dinámico y descubrimiento de módulos | Permite a los agentes de IA consultar dinámicamente todas las plataformas y categorías soportadas |

Un nombre de `category` o `module` desconocido se rechaza con un error que sugiere los nombres válidos más cercanos, de modo que un error tipográfico nunca regrese como un escaneo sin hallazgos. Usa `list_available_modules` para ver el catálogo completo.

---

## 📚 Centro de documentación

Explora las guías de documentación detalladas en el directorio [`docs/`](docs/):

- 📋 **[Referencia de flags de la CLI](docs/FLAGS.md)** — Desglose completo de cada flag y opción de la CLI.
- 🔀 **[Guía de escaneo cruzado y pivoteo](docs/CROSS_SCAN.md)** — Guía detallada del reconocimiento de escaneo cruzado de múltiples pasadas.
- 🔀 **[Guía de sintaxis de patrones](docs/PATTERNS.md)** — Patrones de comodines y permutaciones para la generación de nombres de usuario.
- 🐍 **[Guía del modo librería](docs/USAGE.md)** — Cómo llamar al motor de Python programáticamente desde tus propios scripts.
- 🌐 **[Guía de proxies y red](docs/PROXIES.md)** — Formatos de rotación de proxies, comprobaciones de salud y solución de problemas de VPN regionales.
- 🖼️ **[Galería de medios y salidas](docs/EXAMPLES.md)** — Demostraciones en video, grabaciones de terminal y vistas previas de capturas de pantalla.

---

## 🐍 Modo librería de Python

Integra el motor de User Scanner directamente en tus scripts de Python:

```python
import asyncio
from user_scanner.core import engine
from user_scanner.email_scan.shopping import etsy

async def main():
    # Engine validates target against module and returns Result object
    result = await engine.check(etsy, "test@gmail.com")
    print(result.to_json())

asyncio.run(main())
```

> 💡 *Para la documentación completa de la API de Python y ejemplos de comprobación por lotes de categorías, consulta **[docs/USAGE.md](docs/USAGE.md)**.*

---

## 💖 Apoya el proyecto

Las plataformas web actualizan constantemente sus flujos de autenticación. Mantener más de 2710 módulos de escaneo requiere un compromiso constante para mantener la suite confiable y gratuita para la comunidad de ciberseguridad.

Si `user-scanner` te ha ahorrado horas de pivoteo manual o ha ayudado en tus investigaciones, considera apoyar el proyecto:

👉 **[Patrocina en GitHub](https://github.com/sponsors/kaifcodec)**

### Patrocinadores del proyecto

¡Enormes gracias a nuestros increíbles patrocinadores que apoyan el desarrollo continuo de `user-scanner`!

<table>
  <tr>
    <td align="center">
      <a href="https://github.com/soxoj">
        <img src="https://github.com/soxoj.png?size=100" width="50px;" alt="soxoj"/>
        <br />
        <sub><b>@soxoj</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/hienyimba">
        <img src="https://github.com/hienyimba.png?size=100" width="50px;" alt="hienyimba"/>
        <br />
        <sub><b>@hienyimba</b></sub>
      </a>
    </td>
    <td align="center">
      <a href="https://github.com/InDieTasten">
        <img src="https://github.com/InDieTasten.png?size=100" width="50px;" alt="InDieTasten"/>
        <br />
        <sub><b>@InDieTasten</b></sub>
      </a>
    </td>
  </tr>
</table>

---

## 📜 Contribuir

¡Damos la bienvenida a las contribuciones de la comunidad! Por favor, lee nuestras **[Directrices de contribución](CONTRIBUTING.md)** antes de abrir un PR o enviar nuevos módulos de escaneo.

---

## ⚠️ Descargo de responsabilidad

Esta herramienta se proporciona estrictamente con **fines educativos**, para **investigación de seguridad autorizada** e **investigaciones OSINT defensivas**. Los desarrolladores no asumen ninguna responsabilidad y no son responsables de ningún uso indebido, consecuencias no deseadas o acciones legales resultantes del despliegue de este software.
