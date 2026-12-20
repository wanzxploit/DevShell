<!-- DevShell: seção especial colocada ACIMA do README original do opencode -->
## 📱 No DevShell (Android / proot) — leia isto primeiro

**INSTALE e ATUALIZE fora do opencode.** Use os botões do plugin DevShell:

| O que você quer fazer | Jeito correto no DevShell |
|---|---|
| Ainda não instalado | Botão **INSTALAR** na página do plugin — instala via npm automaticamente. Depois do sucesso, o status vira **Instalado** e o botão muda para **EXECUTAR** |
| Atualizar para nova versão | Botão **ATUALIZAR** na página do plugin (opencode NÃO pode estar rodando naquele momento) |
| Remover o opencode | Botão **DESINSTALAR** na página do plugin |
| Executar | Botão **EXECUTAR** |

### Por que NÃO usar `/update` dentro do opencode?

1. **RAM**: o próprio opencode já consome ~0,5 GB. Durante o `/update` ele baixa
   um binário de ~200 MB **enquanto ainda está rodando** → o Android fica sem
   memória e **fecha o app** (é isso que causa o "fechar várias vezes").
2. **Rede**: o download do updater passa pelo GitHub — rota limitada (throttle)
   pelas operadoras de internet (o npm é muito mais rápido aqui, ~7 MB/s vs GitHub).
3. **proot**: cada processo auxiliar lançado pelo updater paga a taxa de
   fork/exec de 37–97 ms — o download + verificação parecem pesados.

A seção *Installation* abaixo é o README **original do opencode para PC**
(curl/brew/npm em Linux/macOS desktop). No DevShell, são os botões do plugin
que fazem tudo isso para você.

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
<p align="center">O agente de codificação com IA de código aberto.</p>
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

### Instalação

```bash
# YOLO
curl -fsSL https://opencode.ai/v2/install | bash

# Gerenciadores de pacotes
npm i -g @opencode/cli@latest      # ou bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS e Linux (recomendado, sempre atualizado)
brew install opencode              # macOS e Linux (fórmula oficial do brew, atualizada com menos frequência)
sudo pacman -S opencode            # Arch Linux (Estável)
paru -S opencode-beta              # Arch Linux (Mais recente, do AUR)
mise use -g opencode               # Qualquer sistema operacional
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> Remova as versões anteriores a 0.1.x antes de instalar.

### Aplicativo Desktop (BETA)

O OpenCode também está disponível como aplicativo desktop. Baixe-o em [opencode.ai/download](https://opencode.ai/download).

| Plataforma            | Download                           |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm` ou `.AppImage`      |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### Diretório de Instalação

O script de instalação instala o OpenCode em `$HOME/.opencode/bin`.

### Agentes

O OpenCode inclui dois agentes integrados que você pode alternar com a tecla `Tab`.

- **build** - Agente padrão, com acesso total, para trabalho de desenvolvimento
- **plan** - Agente somente leitura, para análise e exploração de código
  - Bloqueia edições de arquivos por padrão
  - Pede permissão antes de executar comandos bash
  - Ideal para explorar codebases desconhecidas ou planejar mudanças

Também está incluído um subagente **general** para buscas complexas e tarefas de múltiplas etapas.
Ele é usado internamente e pode ser invocado usando `@general` nas mensagens.

Saiba mais sobre [agentes](https://opencode.ai/docs/agents).

### Documentação

Para mais informações sobre como configurar o OpenCode, [**acesse nossa documentação**](https://opencode.ai/docs).

### Contribuindo

Se você tem interesse em contribuir com o OpenCode, leia nossa [documentação de contribuição](./CONTRIBUTING.md) antes de enviar um pull request.

### Construindo sobre o OpenCode

Se você está trabalhando em um projeto relacionado ao OpenCode e usa "opencode" como parte do nome, por exemplo "opencode-dashboard" ou "opencode-mobile", adicione uma nota ao seu README para esclarecer que ele não é desenvolvido pela equipe do OpenCode e não possui qualquer afiliação conosco.

---

**Junte-se à nossa comunidade** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)
