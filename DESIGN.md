---
name: Weather Material 3 Monet
description: Standard Material Design 3 weather interface powered by Google SchemeTonalSpot Monet dynamic color extraction from all 12 weather skies, three user-selectable backdrop styles (default pure solid surface), and native WeatherView animations.
version: 1.0.0
colors:
  light:
    primary: "#39608f"
    on-primary: "#ffffff"
    primary-container: "#d3e4ff"
    on-primary-container: "#1e4876"
    secondary: "#545f70"
    on-secondary: "#ffffff"
    secondary-container: "#d8e3f8"
    on-secondary-container: "#3c4758"
    tertiary: "#6c5677"
    on-tertiary: "#ffffff"
    tertiary-container: "#f5d9ff"
    on-tertiary-container: "#543f5e"
    error: "#ba1a1a"
    on-error: "#ffffff"
    error-container: "#ffdad6"
    on-error-container: "#410002"
    background: "#f8f9ff"
    on-background: "#191c20"
    surface: "#f8f9ff"
    surface-dim: "#d8dae0"
    surface-bright: "#f8f9ff"
    surface-container-lowest: "#ffffff"
    surface-container-low: "#f2f3fa"
    surface-container: "#ecedf4"
    surface-container-high: "#e7e8ee"
    surface-container-highest: "#e1e2e8"
    on-surface: "#191c20"
    on-surface-variant: "#43474e"
    outline: "#73777f"
    outline-variant: "#c3c6cf"
    surface-tint: "#39608f"
  dark:
    primary: "#bcc2ff"
    on-primary: "#242b61"
    primary-container: "#3b4279"
    on-primary-container: "#dfe0ff"
    secondary: "#c4c5dd"
    on-secondary: "#2d2f42"
    secondary-container: "#444559"
    on-secondary-container: "#e0e0f9"
    tertiary: "#e7bad6"
    on-tertiary: "#45263d"
    tertiary-container: "#5e3c54"
    on-tertiary-container: "#ffd7ef"
    error: "#ffb4ab"
    on-error: "#690005"
    error-container: "#93000a"
    on-error-container: "#ffdad6"
    background: "#131318"
    on-background: "#e4e1e9"
    surface: "#131318"
    surface-dim: "#131318"
    surface-bright: "#39393f"
    surface-container-lowest: "#0d0e13"
    surface-container-low: "#1b1b21"
    surface-container: "#1f1f25"
    surface-container-high: "#29292f"
    surface-container-highest: "#34343a"
    on-surface: "#e4e1e9"
    on-surface-variant: "#c7c5d0"
    outline: "#91909a"
    outline-variant: "#46464f"
    surface-tint: "#bcc2ff"
typography:
  display-hero:
    fontFamily: Roboto
    fontSize: 96px
    fontWeight: "400"
    lineHeight: 96px
    letterSpacing: -0.04em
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
  title-tile:
    fontFamily: Roboto
    fontSize: 13px
    fontWeight: "500"
    lineHeight: 16px
  metric-value:
    fontFamily: Roboto
    fontSize: 38px
    fontWeight: "400"
    lineHeight: 40px
    letterSpacing: -0.02em
  metric-unit:
    fontFamily: Roboto
    fontSize: 16px
    fontWeight: "400"
    lineHeight: 20px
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
    fontSize: 13px
    fontWeight: "400"
    lineHeight: 16px
rounded:
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  xl: 24px
  2xl: 28px
  full: 999px
---

## Overview

A pure Material Design 3 weather experience (`Weather` / `天气`) powered by Google's `material-color-utilities` (`Hct`, `SchemeTonalSpot`, `MaterialDynamicColors`). Each of the 12 weather conditions dynamically derives its own cohesive Monet palette from the actual rendered gradient midpoint of `weather_background_*.xml`, preserving upstream `WeatherImplementorFactory` Canvas animations unchanged.

## Colors

- The static tokens above represent the reference Clear Night (`#3F4DBA` seed, dark) and Clear Day (`#2B6CB0` seed, light) outputs from `SchemeTonalSpot`.
- At runtime, `WeatherMonetPalette` computes and caches palettes per `(weatherKind, daylight, isLight)`.
- All main screen surfaces use **solid opaque** tonal roles (`{colors.dark.surface}`, `{colors.dark.surface-container}`, `{colors.dark.surface-container-high}`, `{colors.dark.surface-container-highest}`) — no translucent glass cards, no hairline white strokes.
- Active segmented tabs use `{colors.dark.secondary-container}` / `{colors.dark.on-secondary-container}` (never high-chroma `primary`).
- Dew point pills use `{colors.dark.primary-container}` / `{colors.dark.on-primary-container}`.
- Alert cards harmonize severity colors through `SchemeTonalSpot`.

## Typography

- Hero temperature uses `{typography.display-hero}` with tabular numerals.
- City bar uses `{typography.headline-city}` tinted to `onSurface`.
- Card headers use `{typography.title-card}` (`onSurface`) for section cards, and `{typography.title-tile}` (`13sp` Medium, `onSurfaceVariant`, paired with fixed `18dp` icons) for compact metric tiles.
- Text-based metric values use `{typography.metric-value}` (`38sp` Regular, `includeFontPadding = false`, vertically aligned at `bias = 0.42` between `title_icon` and the bottom guideline) with trailing/leading units—including `%`—in `{typography.metric-unit}` (`16sp` Regular, `onSurfaceVariant`).
- Secondary descriptions and astro times use `{typography.label-sm}` (`13sp` Regular, `onSurfaceVariant`), anchored to the uniform `0.92` bottom guideline.
- Arc gauge numerals use `sans-serif` Regular (`32sp` max for AQI, `26sp` max for pressure) with `14dp` inner horizontal padding inside `6dp`-stroke `260°` arcs.

## Layout

- Single-column scrollable cards (`{rounded.2xl}` / `28dp`) above a uniform 2-column square metric grid (`{rounded.xl}` / `24dp`, `0.08 / 0.92` inner guidelines).
- Three user-selectable backdrop styles in Settings -> Appearance -> Theme -> Background style (all with `isDither = true` on gradients):
  1. `radial_glow`: Pure `surface` base plus soft top radial sky glow fading to transparent before the first card.
  2. `solid` (**default**): Pure opaque `surface` with native animated weather particles and Monet-tinted controls.
  3. `short_gradient`: High-chroma 5-stop ease-out sky fade across the top 36% into `surface`.

## Elevation & Depth

- Zero drop shadows (`cardElevation = 0dp`, `strokeWidth = 0dp`). Hierarchy comes strictly from Material 3 tonal steps (`surface` -> `surface-container` -> `surface-container-high` -> `surface-container-highest`).

## Shapes

- Section cards (alert, daily forecast, hourly forecast, precipitation nowcast): `28dp`.
- Metric tiles (wind, AQI, humidity, UV, pressure including `layout-v26`, sun, moon, visibility, precipitation): `24dp`.
- Segmented buttons, dew point pill, UV linear progress track: full pill / `4dp` bar radius.

## Components

- **Trend Charts**: `TrendRecyclerViewScrollBar` blends subtle `onSurface` alpha overlay directly onto `surfaceContainer`, avoiding opaque black strips. Divider lines use `outlineVariant`, labels use `onSurface` / `onSurfaceVariant`, and non-semantic curves use `primary` / `tertiary`.
- **Wind Tile**: Uses a `26dp` circular `primaryContainer` / `onPrimaryContainer` direction badge aligned to the top-right header (`title_icon`), preventing overlap with multi-digit speeds.
- **Humidity Tile**: Uses a fixed `28dp` `primaryContainer` / `onPrimaryContainer` dew point pill anchored to the `0.92` bottom guideline.
- **UV Tile**: Uses `LinearProgressIndicator` (`max = 11`, `8dp` track thickness, `4dp` radius, zero gap/stop indicator) with `surfaceContainerHighest` track.
- **Footer**: `12sp` regular weight in `onSurfaceVariant`, keeping `查看更多` non-breaking via `\u2060`.

## Do's and Don'ts

- **Do** derive every main-screen surface, tab, chart divider, and text color from `WeatherMonetPalette`.
- **Do** keep native `WeatherImplementorFactory` Canvas animations and gravity-sensor parallax intact.
- **Do** enable dithering on dark sky gradients to prevent OLED banding.
- **Don't** mix translucent cards with opaque `colorMainCardBackground` child decorations.
- **Don't** hardcode arbitrary HSV blends or competing purple/pink defaults over weather palettes.
- **Don't** add promotional or filler copy inside the weather UI.
