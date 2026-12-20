<!-- DevShell: la sección especial va ARRIBA del README original de opencode -->
## 📱 En DevShell (Android / proot) — lee esto primero

**INSTALAR y ACTUALIZAR no se debe hacer desde dentro de opencode.** Usa los botones del plugin DevShell:

| Lo que quieres hacer | La forma correcta en DevShell |
|---|---|
| Aún no está instalado | El botón **INSTALAR** en la página del plugin — instala vía npm automáticamente. Tras el éxito, el estado pasa a **Instalado** y el botón cambia a **EJECUTAR** |
| Actualizar a una versión nueva | El botón **ACTUALIZAR** en la página del plugin (opencode NO debe estar en ejecución en ese momento) |
| Eliminar opencode | El botón **DESINSTALAR** en la página del plugin |
| Ejecutarlo | El botón **EJECUTAR** |

### ¿Por qué NO hacer `/update` desde dentro de opencode?

1. **RAM**: opencode por sí solo ya consume ±0,5 GB. Durante `/update` descarga un
   binario de ~200 MB **mientras sigue en ejecución** → Android se queda sin memoria y
   **cierra la app** (esto es lo del "se cierra una y otra vez").
2. **Red**: la descarga del actualizador pasa por GitHub — una ruta que los ISP
   limitan (npm es mucho más rápido aquí, ±7 MB/s frente a GitHub).
3. **proot**: cada proceso auxiliar que lanza el actualizador paga el impuesto de
   fork/exec de 37–97 ms — la descarga + verificación se sienten pesadas.

La sección *Installation* de abajo es el README **original de opencode para PC**
(curl/brew/npm en Linux/macOS de escritorio). En DevShell, los botones del plugin
hacen todo eso por ti.

---

<p align="center">
  <a href="https://opencode.ai">
    <picture>
      <source srcset=".github/assets/logo-ornate-dark.svg" media="(prefers-color-scheme: dark)">
      <source srcset=".github/assets/logo-ornate-light.svg" media="(prefers-color-scheme: light)">
      <img src=".github/assets/logo-ornate-light.svg" alt="OpenCode logo">
    </picture>
  </a>
</p>
<p align="center">El agente de programación con IA de código abierto.</p>
<p align="center">
  <a href="https://opencode.ai/discord"><img alt="Discord" src="https://img.shields.io/discord/1391832426048651334?style=flat-square&label=discord" /></a>
  <a href="https://www.npmjs.com/package/@opencode/cli"><img alt="npm" src="https://img.shields.io/npm/v/@opencode/cli?style=flat-square" /></a>
  <a href="https://github.com/anomalyco/opencode/actions/workflows/release.yml"><img alt="Build status" src="https://img.shields.io/github/actions/workflow/status/anomalyco/opencode/release.yml?style=flat-square&branch=dev" /></a>
</p>

<p align="center">
  <a href="README.md">English</a> |
  <a href="README.zh.md">简体中文</a> |
  <a href="README.zht.md">繁體中文</a> |
  <a href="README.ko.md">한국어</a> |
  <a href="README.de.md">Deutsch</a> |
  <a href="README.es.md">Español</a> |
  <a href="README.fr.md">Français</a> |
  <a href="README.it.md">Italiano</a> |
  <a href="README.da.md">Dansk</a> |
  <a href="README.ja.md">日本語</a> |
  <a href="README.pl.md">Polski</a> |
  <a href="README.ru.md">Русский</a> |
  <a href="README.bs.md">Bosanski</a> |
  <a href="README.ar.md">العربية</a> |
  <a href="README.no.md">Norsk</a> |
  <a href="README.br.md">Português (Brasil)</a> |
  <a href="README.th.md">ไทย</a> |
  <a href="README.tr.md">Türkçe</a> |
  <a href="README.uk.md">Українська</a> |
  <a href="README.bn.md">বাংলা</a> |
  <a href="README.gr.md">Ελληνικά</a> |
  <a href="README.vi.md">Tiếng Việt</a>
</p>

[![OpenCode Terminal UI](services/site/public/v1/docs/assets/lander/screenshot.png)](https://opencode.ai)

---

### Instalación

```bash
# YOLO
curl -fsSL https://opencode.ai/v2/install | bash

# Gestores de paquetes
npm i -g @opencode/cli@latest      # o bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS y Linux (recomendado, siempre actualizado)
brew install opencode              # macOS y Linux (fórmula oficial de brew, actualizada con menos frecuencia)
sudo pacman -S opencode            # Arch Linux (estable)
paru -S opencode-beta              # Arch Linux (lo más reciente de AUR)
mise use -g opencode               # Cualquier SO
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> Elimina las versiones anteriores a la 0.1.x antes de instalar.

### Aplicación de escritorio (BETA)

OpenCode también está disponible como aplicación de escritorio. Descárgala desde [opencode.ai/download](https://opencode.ai/download).

| Plataforma            | Descarga                          |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm` o `.AppImage`     |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### Directorio de instalación

El script de instalación instala OpenCode en `$HOME/.opencode/bin`.

### Agentes

OpenCode incluye dos agentes integrados entre los que puedes cambiar con la tecla `Tab`.

- **build** - Agente predeterminado, con acceso completo, para el trabajo de desarrollo
- **plan** - Agente de solo lectura para el análisis y la exploración de código
  - Deniega la edición de archivos de forma predeterminada
  - Pide permiso antes de ejecutar comandos bash
  - Ideal para explorar bases de código desconocidas o planificar cambios

También se incluye un subagente **general** para búsquedas complejas y tareas de varios pasos.
Este se usa internamente y puede invocarse con `@general` en los mensajes.

Aprende más sobre los [agentes](https://opencode.ai/docs/agents).

### Documentación

Para más información sobre cómo configurar OpenCode, [**visita nuestra documentación**](https://opencode.ai/docs).

### Contribuir

Si te interesa contribuir a OpenCode, por favor lee nuestra [documentación de contribución](./CONTRIBUTING.md) antes de enviar un pull request.

### Construir sobre OpenCode

Si estás trabajando en un proyecto relacionado con OpenCode y que usa "opencode" como parte de su nombre, por ejemplo "opencode-dashboard" u "opencode-mobile", por favor añade una nota en tu README para aclarar que no está construido por el equipo de OpenCode y que no está afiliado a nosotros de ninguna manera.

---

**Únete a nuestra comunidad** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)