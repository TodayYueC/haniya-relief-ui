# haniya-relief-ui

A general-purpose **soft relief** design language, packaged as a Claude Code skill so every app built with it shares one look: realistic neumorphism, a sparing two-stop gradient glaze, hand-drawn pen icons, MiSans typography, four palettes with independent light and dark modes and runtime multi-language UI.

| Light | Dark |
|---|---|
| ![Dashboard, light](examples/dashboard-light.svg) | ![Dashboard, dark](examples/dashboard-dark.svg) |
| ![Components, light](examples/components-light.svg) | ![Components, dark](examples/components-dark.svg) |

*Illustrative mockups generated from the tokens; content is placeholder.*

## Contents
- `SKILL.md` — entry point: the ten rules and how to apply them
- `references/` — principles, tokens, material recipes (Compose / CSS / SwiftUI / Flutter), components and layout patterns, hand-drawn icon algorithm, i18n, review checklist
- `compose/` — reference Jetpack Compose implementation in package `com.example.relief` (theme, materials, components, icon engine, i18n)
- `examples/` — generic SVG mockups (light and dark)

## Install as a skill
```bash
git clone https://github.com/TodayYueC/haniya-relief-ui ~/.claude/skills/haniya-relief-ui
```
Then ask Claude Code, e.g. "build this screen in the haniya-relief-ui style".

## Using the Compose code
1. Copy `compose/` into your design-system module and rename the package `com.example.relief`.
2. Requirements: Compose BOM 2026.09+ (uses `Modifier.dropShadow` / `innerShadow`), Material3, `androidx.core` (`PathParser`), `activity-compose` (sheet back handling), Coil 3 (avatar photos).
3. Review the [MiSans license](https://hyperos.mi.com/font/download) and run `./Get-MiSans.ps1 -Destination ./app/src/main/res/font` from PowerShell. Adjust the path for your module. Pass `-Archive ./MiSans.zip` to use a local official archive. The script verifies the original Regular, Medium and Semibold TTFs with SHA-256.
4. Wrap your UI in `ReliefTheme(ReliefPalette.PLATINUM)` and use `ReliefTheme.colors` / `ReliefTheme.type`.
5. Optional i18n: provide `assets/i18n/source.txt` and one line-aligned file per language; call `I18n.init(context)` at startup and provide `LocalLanguage`.

## Appearance

The default mode follows the system. Pass `dark` to override it. Persist the palette name and dark flag separately. Old `OBSIDIAN` settings map to Platinum in dark mode via `ReliefPalette.restore(savedName, savedDark)`. Replace references to the old enum with `PLATINUM` and `dark = true`. Read the active mode from `ReliefTheme.colors.isDark`.

```kotlin
var palette by rememberSaveable { mutableStateOf(ReliefPalette.ROSE) }
var dark by rememberSaveable { mutableStateOf(true) }
ReliefTheme(theme = palette, dark = dark) {
    AppearancePicker(
        palette = palette, dark = dark,
        onPaletteChange = { palette = it },
        onDarkChange = { dark = it },
    )
}
```

The [color table](references/tokens.md) covers Platinum, Moonstone, Champagne and Rose. Each mode supplies its own text, shadow, surface, overlay and foreground values. Use `ReliefPalettes.swatch(palette, dark)` for previews.

MiSans is used throughout the UI, including Material 3 styles, digits and translated text. The static SVG examples use locally installed MiSans. For other build environments, copy the official archive's three unmodified TTF files from `MiSans/ttf/` to `res/font/` as `misans_regular.ttf`, `misans_medium.ttf` and `misans_semibold.ttf`.

## License
Code and documentation: use freely in your own projects. MiSans belongs to Xiaomi and has its [own license](https://hyperos.mi.com/font/download). Credit MiSans in the application. The repository does not distribute standalone font files.
