---
name: Breezy M3 Pixel Weather
description: A Material Design 3 weather interface modeled on Pixel Weather, uniting sky-derived tonal surfaces, uniform rounded card geometry, and crisp tabular telemetry.
version: alpha
colors:
  light:
    primary: "#934A1B"
    on-primary: "#FFFFFF"
    primary-container: "#FFDBC9"
    on-primary-container: "#341100"
    secondary: "#765848"
    on-secondary: "#FFFFFF"
    secondary-container: "#FFDBC9"
    on-secondary-container: "#2B160B"
    tertiary: "#656032"
    on-tertiary: "#FFFFFF"
    tertiary-container: "#ECE5AA"
    on-tertiary-container: "#201C00"
    error: "#BA1A1A"
    on-error: "#FFFFFF"
    error-container: "#FFDAD6"
    on-error-container: "#410002"
    background: "#F9EBE4"
    on-background: "#231A15"
    surface: "#F9EBE4"
    surface-dim: "#E8D6CC"
    surface-bright: "#FFF8F5"
    surface-container-lowest: "#FFFFFF"
    surface-container-low: "#FDF2EC"
    surface-container: "#F5E4DA"
    surface-container-high: "#EED9CE"
    surface-container-highest: "#E7CFC2"
    on-surface: "#231A15"
    on-surface-variant: "#52443C"
    outline: "#85736A"
    outline-variant: "#D7C2B7"
    surface-tint: "#934A1B"
    warning-container: "#DCE8FF"
    on-warning-container: "#0B2956"
    warning-accent: "#1E5BB5"
  dark:
    primary: "#FFB68B"
    on-primary: "#542100"
    primary-container: "#753405"
    on-primary-container: "#FFDBC9"
    secondary: "#E6BEAA"
    on-secondary: "#432B1D"
    secondary-container: "#5C4032"
    on-secondary-container: "#FFDBC9"
    tertiary: "#CFC991"
    on-tertiary: "#353107"
    tertiary-container: "#4C481C"
    on-tertiary-container: "#ECE5AA"
    error: "#FFB4AB"
    on-error: "#690005"
    error-container: "#93000A"
    on-error-container: "#FFDAD6"
    background: "#231712"
    on-background: "#F1DFD6"
    surface: "#231712"
    surface-dim: "#1A110D"
    surface-bright: "#44342D"
    surface-container-lowest: "#150D09"
    surface-container-low: "#2A1C16"
    surface-container: "#32221B"
    surface-container-high: "#3C2A22"
    surface-container-highest: "#47342B"
    on-surface: "#F1DFD6"
    on-surface-variant: "#D7C2B7"
    outline: "#A08D83"
    outline-variant: "#52443C"
    surface-tint: "#FFB68B"
    warning-container: "#1E314D"
    on-warning-container: "#D6E4FF"
    warning-accent: "#7FB0FF"
typography:
  display-hero:
    fontFamily: Roboto
    fontSize: 96px
    fontWeight: "400"
    lineHeight: 96px
    letterSpacing: -0.04em
    fontFeature: '"tnum"'
  headline-city:
    fontFamily: Roboto
    fontSize: 22px
    fontWeight: "500"
    lineHeight: 28px
  title-card:
    fontFamily: Roboto
    fontSize: 16px
    fontWeight: "500"
    lineHeight: 22px
  metric-value:
    fontFamily: Roboto
    fontSize: 36px
    fontWeight: "400"
    lineHeight: 40px
    letterSpacing: -0.02em
    fontFeature: '"tnum"'
  body-md:
    fontFamily: Roboto
    fontSize: 14px
    fontWeight: "400"
    lineHeight: 20px
  label-lg:
    fontFamily: Roboto
    fontSize: 14px
    fontWeight: "500"
    lineHeight: 20px
  label-sm:
    fontFamily: Roboto
    fontSize: 12px
    fontWeight: "500"
    lineHeight: 16px
rounded:
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  xl: 24px
  card: 28px
  full: 9999px
spacing:
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  xl: 24px
motion:
  page-slide:
    duration: 300ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  tab-switch:
    duration: 200ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
components:
  forecast-card:
    backgroundColor: "{colors.dark.surface-container}"
    textColor: "{colors.dark.on-surface}"
    rounded: "{rounded.card}"
    padding: "{spacing.lg}"
  metric-tile:
    backgroundColor: "{colors.dark.surface-container}"
    textColor: "{colors.dark.on-surface}"
    rounded: "{rounded.xl}"
    padding: "{spacing.lg}"
  filter-chip-selected:
    backgroundColor: "{colors.dark.primary-container}"
    textColor: "{colors.dark.on-primary-container}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 36px
  filter-chip-idle:
    backgroundColor: "{colors.dark.surface-container-high}"
    textColor: "{colors.dark.on-surface-variant}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 36px
  alert-banner:
    backgroundColor: "{colors.dark.warning-container}"
    textColor: "{colors.dark.on-warning-container}"
    typography: "{typography.body-md}"
    rounded: "{rounded.xl}"
    padding: "{spacing.lg}"
  button-icon:
    backgroundColor: transparent
    textColor: "{colors.dark.on-surface}"
    rounded: "{rounded.full}"
    size: 40px
---

## Overview

A mobile weather client modeled on Google Pixel Weather under Material Design 3. Every surface, card, chip, and chart line derives from a single weather-tinted tonal seed so the entire scroll reads as one calm physical atmosphere rather than dark boxes pasted onto a warm sky.

The tone is quiet, factual, and native to Android. No glassmorphism, no neon accents, no decorative badges, and no promotional copy appear anywhere on screen.

## Colors

Tokens are generated from a single HCT weather seed (`sunny` warm terracotta shown above; `night` shifts to slate-indigo, `rain` shifts to misty teal-slate) and split into full `light` and `dark` Material 3 tonal roles.

- **Canvas & Container Hierarchy:** `{colors.dark.background}` and `{colors.light.background}` carry the top sky atmosphere fading smoothly into `{colors.dark.surface}`. Cards step one tonal level up to `surface-container` so separation comes purely from tone, never heavy shadows or outlines.
- **Primary & Chips:** Active forecast tabs use `primary-container` with `on-primary-container`; inactive tabs step to `surface-container-high`. This removes the mismatched lavender pills seen in the original app.
- **Warning Banner:** Blue wind warnings map to a harmonized cool-blue tonal container (`warning-container` / `on-warning-container`) rather than a glaring blue triangle on a dark red slab.
- **Contrast Floor:** All primary text on cards meets WCAG AA (at least 4.5:1 for body and labels).

## Typography

One system typeface family: **Roboto** paired with the device CJK sans (`MiSans` / `PingFang SC` / `Noto Sans SC`).

- Hero temperature uses `display-hero` (96px, Regular 400, tabular figures) with the degree symbol superscripted cleanly without heavy bold bulk.
- Metric tile numerals use `metric-value` (36px, Regular 400, tabular figures) so values align consistently down the two-column grid.
- Card headers use `title-card` (16px, Medium 500), never all-caps tracking.

## Layout

- Single-column mobile scroll with `16px` (`spacing.lg`) horizontal margins and `12px` (`spacing.md`) vertical gap between cards.
- Forecast sections (`每日预报`, `逐小时预报`) span full width.
- Telemetry tiles use a balanced two-column grid (`风况` + `空气质量`, `相对湿度` + `紫外线指数`, `气压` + `太阳`, and a full-width `月亮` card to avoid an orphan half-row).

## Elevation & Depth

Material Design 3 tonal elevation only. Level 0 is the atmospheric canvas; Level 1 is `surface-container` cards; Level 2 is `surface-container-high` interactive chips and tracks. Zero blurred drop shadows and zero backdrop blur filters.

## Shapes

Every card belongs to the same soft rounded family:
- Full-width forecast cards: `28px` (`rounded.card`).
- Alert banner and metric tiles: `24px` (`rounded.xl`).
- Filter chips, progress tracks, and icon buttons: `9999px` (`rounded.full`).

No scalloped flower polygons, no notched blobs, and no competing circular vs square tile silhouettes.

## Motion & Micro-interaction

Matches Android's native horizontal slide transition used when opening and closing the block-ordering screen (`CardDisplayManageActivity`):
- Push / pop / predictive back all translate horizontally (`300ms`, `cubic-bezier(0.2, 0, 0, 1)`) with `1/3` parallax offset on the underlying screen.
- No corner-rounding shrink or cross-fade on back navigation.

## Voice & Content Strategy

Concise meteorological facts only. Display location name, freshness timestamp, condition, temperature, feels-like, daily range, active warnings, forecast charts, telemetry metrics, and data-source attribution. Never display version marketing tags, free-tier capability descriptions, or internal API details inside the weather UI.

## Components

- **Forecast Card (`forecast-card`):** Leading Material icon + `title-card`, single row of pill filter chips, 5-column horizon header, smooth dual/single curve SVG with restrained tonal area fill.
- **Metric Tile (`metric-tile`):** Clean `24px` rounded rectangle containing leading icon + label, prominent `metric-value` with muted unit, single-line interpretation, and one compact M3 indicator (rounded linear bar with track gap, compass arrow badge, or sun/moon dashed arc).
- **Alert Banner (`alert-banner`):** Semantic tonal pill container with crisp rounded warning glyph, bold title, timestamp, and trailing chevron.
- **Attribution Footer:** Centered `body-md` / `label-sm` links with `white-space: nowrap` on `查看更多` so the last word never splits mid-phrase.

## Do's and Don'ts

- **Do** derive every card, chip, and chart accent from the active weather scene's Material 3 tonal palette.
- **Do** keep all metric tiles in a calm, uniform `24px` rounded-rectangle grid.
- **Do** use horizontal slide + parallax consistently across both Activity transitions and Compose `NavHost` predictive back.
- **Do** keep the bottom attribution strictly to weather data sources and `查看更多`.
- **Don't** mix pure-black cards onto a bright orange sky canvas.
- **Don't** put scalloped polygons, jagged stars, or floating purple waves on individual telemetry cards.
- **Don't** use frosted glassmorphism, neon gradients, or promotional status badges inside the app UI.
- **Don't** fall back to `scaleOut` / `fadeOut` on edge-swipe back gestures.
