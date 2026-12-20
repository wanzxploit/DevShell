<!-- DevShell: раздел специально размещён ВЫШЕ оригинального README opencode -->
## 📱 В DevShell (Android / proot) — сначала прочитайте это

**УСТАНОВКУ и ОБНОВЛЕНИЕ не выполняйте изнутри opencode.** Используйте кнопки плагина DevShell:

| Что вы хотите сделать | Как правильно сделать в DevShell |
|---|---|
| Ещё не установлен | Кнопка **УСТАНОВИТЬ** на странице плагина — установка через npm автоматически. После успеха статус меняется на **Установлен**, а кнопка — на **ЗАПУСТИТЬ** |
| Обновить до новой версии | Кнопка **ОБНОВИТЬ** на странице плагина (opencode в этот момент НЕ должен быть запущен) |
| Удалить opencode | Кнопка **УДАЛИТЬ** на странице плагина |
| Запустить | Кнопка **ЗАПУСТИТЬ** |

### Почему НЕЛЬЗЯ использовать `/update` внутри opencode?

1. **ОЗУ**: сам opencode уже потребляет около 0,5 ГБ. Во время `/update` он загружает
   бинарный файл размером ~200 МБ **пока ещё работает** → Android исчерпывает память и
   **закрывает приложение** (это и есть тот самый «постоянно закрывается»).
2. **Сеть**: загрузки через апдейтер идут через GitHub — канал, который ISP
   ограничивают по скорости (npm здесь намного быстрее, около 7 МБ/s против GitHub).
3. **proot**: каждый вспомогательный процесс, запускаемый апдейтером, платит налог
   fork/exec в 37–97 мс — загрузка + проверка ощущаются очень медленными.

Раздел *Installation* ниже — это **оригинальный README opencode для ПК**
(curl/brew/npm на Linux/macOS desktop). В DevShell кнопки плагина
делают всё это за вас.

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
<p align="center">Открытый ИИ-агент для программирования.</p>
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

### Установка

```bash
# YOLO
curl -fsSL https://opencode.ai/v2/install | bash

# Менеджеры пакетов
npm i -g @opencode/cli@latest      # или bun/pnpm/yarn
brew install anomalyco/tap/opencode-v2 # macOS и Linux (рекомендуется, всегда актуальная версия)
brew install opencode              # macOS и Linux (официальная формула brew, обновляется реже)
sudo pacman -S opencode            # Arch Linux (Stable)
paru -S opencode-beta              # Arch Linux (последняя версия из AUR)
mise use -g opencode               # Любая ОС
nix run github:anomalyco/opencode  # Nix
```

> [!TIP]
> Перед установкой удалите версии старше 0.1.x.

### Десктопное приложение (BETA)

OpenCode также доступен в виде десктопного приложения. Скачайте его с [opencode.ai/download](https://opencode.ai/download).

| Платформа             | Загрузка                           |
| --------------------- | ---------------------------------- |
| macOS (Apple Silicon) | `opencode-desktop-mac-arm64.dmg`   |
| macOS (Intel)         | `opencode-desktop-mac-x64.dmg`     |
| Windows               | `opencode-desktop-win-x64.exe`     |
| Linux                 | `.deb`, `.rpm` или `.AppImage`     |

```bash
# macOS (Homebrew)
brew install --cask opencode-desktop
```

#### Каталог установки

Скрипт установки размещает OpenCode в `$HOME/.opencode/bin`.

### Агенты

OpenCode включает два встроенных агента, между которыми можно переключаться клавишей `Tab`.

- **build** — агент по умолчанию с полным доступом для работы над разработкой
- **plan** — агент с доступом только на чтение для анализа и изучения кода
  - По умолчанию запрещает редактирование файлов
  - Запрашивает разрешение перед выполнением bash-команд
  - Идеален для изучения незнакомых кодовых баз или планирования изменений

Также включён субагент **general** для сложных поисков и многошаговых задач.
Он используется внутри системы и может быть вызван с помощью `@general` в сообщениях.

Узнайте больше об [агентах](https://opencode.ai/docs/agents).

### Документация

Для дополнительной информации о том, как настроить OpenCode, [**загляните в нашу документацию**](https://opencode.ai/docs).

### Вклад в проект

Если вы хотите внести вклад в OpenCode, пожалуйста, прочитайте нашу [документацию для контрибьюторов](./CONTRIBUTING.md) перед отправкой pull request.

### Создание проектов на базе OpenCode

Если вы работаете над проектом, связанным с OpenCode и использующим "opencode" как часть названия, например "opencode-dashboard" или "opencode-mobile", пожалуйста, добавьте примечание в свой README, уточняющее, что он не разработан командой OpenCode и никак не связан с нами.

---

**Присоединяйтесь к нашему сообществу** [Discord](https://discord.gg/opencode) | [X.com](https://x.com/opencode)