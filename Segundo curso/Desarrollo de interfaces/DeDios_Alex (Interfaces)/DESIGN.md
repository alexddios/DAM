---
version: alpha
name: Athletics Club App
description: Clean, friendly interface for an athletics club, built on the Material Design 3 baseline theme.
colors:
  primary: "#0B3D91"
  on-primary: "#FFFFFF"
  primary-container: "#D8E2FF"
  on-primary-container: "#002A6E"
  secondary: "#625B71"
  on-secondary: "#FFFFFF"
  secondary-container: "#E8DEF8"
  on-secondary-container: "#4A4458"
  tertiary: "#7D5260"
  on-tertiary: "#FFFFFF"
  error: "#B3261E"
  on-error: "#FFFFFF"
  error-container: "#F9DEDC"
  on-error-container: "#8C1D18"
  success: "#2E7D32"
  surface: "#FEF7FF"
  on-surface: "#1D1B20"
  surface-container: "#F3EDF7"
  on-surface-variant: "#49454F"
  outline: "#79747E"
  outline-variant: "#CAC4D0"
typography:
  headline-lg:
    fontFamily: Roboto
    fontSize: 32px
    fontWeight: 400
    lineHeight: 40px
  headline-sm:
    fontFamily: Roboto
    fontSize: 24px
    fontWeight: 400
    lineHeight: 32px
  title-lg:
    fontFamily: Roboto
    fontSize: 22px
    fontWeight: 400
    lineHeight: 28px
  title-md:
    fontFamily: Roboto
    fontSize: 16px
    fontWeight: 500
    lineHeight: 24px
    letterSpacing: 0.15px
  body-lg:
    fontFamily: Roboto
    fontSize: 16px
    fontWeight: 400
    lineHeight: 24px
    letterSpacing: 0.5px
  body-md:
    fontFamily: Roboto
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0.25px
  body-sm:
    fontFamily: Roboto
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.4px
  label-lg:
    fontFamily: Roboto
    fontSize: 14px
    fontWeight: 500
    lineHeight: 20px
    letterSpacing: 0.1px
  label-md:
    fontFamily: Roboto
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0.5px
rounded:
  none: 0px
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  xl: 28px
  full: 9999px
spacing:
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
  xxl: 48px
  margin-mobile: 16px
  margin-desktop: 24px
  form-max-width: 480px
  content-max-width: 1200px
components:
  page:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    typography: "{typography.body-md}"
  page-title:
    textColor: "{colors.on-surface}"
    typography: "{typography.headline-sm}"
  page-title-large:
    textColor: "{colors.on-surface}"
    typography: "{typography.headline-lg}"
  top-app-bar:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    typography: "{typography.title-lg}"
    height: 64px
  button-filled:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 40px
    padding: 24px
  button-tonal:
    backgroundColor: "{colors.secondary-container}"
    textColor: "{colors.on-secondary-container}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 40px
    padding: 24px
  button-outlined:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.primary}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 40px
    padding: 24px
  button-text:
    textColor: "{colors.primary}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 40px
    padding: 12px
  button-danger:
    backgroundColor: "{colors.error}"
    textColor: "{colors.on-error}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.full}"
    height: 40px
    padding: 24px
  text-field:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    typography: "{typography.body-lg}"
    rounded: "{rounded.xs}"
    height: 56px
    padding: 16px
  text-field-label:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.body-sm}"
  text-field-border:
    backgroundColor: "{colors.outline}"
    width: 1px
  text-field-error:
    textColor: "{colors.error}"
    typography: "{typography.body-sm}"
  divider:
    backgroundColor: "{colors.outline-variant}"
    height: 1px
  card:
    backgroundColor: "{colors.surface-container}"
    textColor: "{colors.on-surface}"
    rounded: "{rounded.md}"
    padding: 16px
  card-title:
    textColor: "{colors.on-surface}"
    typography: "{typography.title-md}"
  list-item:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.on-surface}"
    typography: "{typography.body-lg}"
    height: 56px
    padding: 16px
  chip:
    backgroundColor: "{colors.secondary-container}"
    textColor: "{colors.on-secondary-container}"
    typography: "{typography.label-lg}"
    rounded: "{rounded.sm}"
    height: 32px
    padding: 12px
  badge:
    backgroundColor: "{colors.tertiary}"
    textColor: "{colors.on-tertiary}"
    typography: "{typography.label-md}"
    rounded: "{rounded.full}"
    padding: 8px
  success-icon:
    textColor: "{colors.success}"
    size: 80px
  banner-error:
    backgroundColor: "{colors.error-container}"
    textColor: "{colors.on-error-container}"
    typography: "{typography.body-md}"
    rounded: "{rounded.sm}"
    padding: 16px
  banner-info:
    backgroundColor: "{colors.primary-container}"
    textColor: "{colors.on-primary-container}"
    typography: "{typography.body-md}"
    rounded: "{rounded.sm}"
    padding: 16px
  dialog:
    backgroundColor: "{colors.surface-container}"
    textColor: "{colors.on-surface}"
    rounded: "{rounded.xl}"
    padding: 24px
  helper-text:
    textColor: "{colors.on-surface-variant}"
    typography: "{typography.body-sm}"
---

# Athletics Club App

## Overview

An app for running an athletics club: owners, admins, coaches, staff and athletes use it to manage members, training sessions and competitions. People use it between training sessions, often on a phone, sometimes in a hurry, therefore the interface should feel clear, calm and trustworthy. Content comes first, decoration is minimal.

This design system is the **Material Design 3 baseline theme** (colours, type scale and shapes), trimmed to what the app needs. It works for both platforms: the web app (desktop browser) and the mobile app (smartphone).

## Colors

The palette is the Material 3 baseline: one dark blue key colour with tonal partners, neutral surfaces and a red error role.

- **Primary (#0B3D91):** the single most important action on each screen (filled buttons), selected states and key highlights. Text on it uses **on-primary**.
- **Primary container (#D8E2FF):** soft highlights and informational banners.
- **Secondary (#625B71) and its container (#E8DEF8):** less prominent actions (tonal buttons), chips and filters.
- **Tertiary (#7D5260):** small accents that must stand apart from primary, such as status badges.
- **Error (#B3261E) and its container (#F9DEDC):** validation messages, error banners and destructive actions.
- **Success (#2E7D32):** only the confirmation tick shown when a task is completed.
- **Surface (#FEF7FF), surface container (#F3EDF7) and on-surface (#1D1B20):** page background, cards and body text.
- **Outline (#79747E) and outline variant (#CAC4D0):** borders of text fields and dividers.

Every text colour is always used on its matching background (`on-primary` on `primary`, `on-surface` on `surface`, and so on), which keeps contrast at WCAG AA level or above.

## Typography

One family, **Roboto**, with the Material 3 type scale:

- **Headlines** (`headline-lg`, `headline-sm`): page titles. One per screen.
- **Titles** (`title-lg`, `title-md`): top app bar, card and section titles.
- **Body** (`body-lg`, `body-md`, `body-sm`): `body-lg` for form inputs and list items, `body-md` for running text, `body-sm` for helper and error text under fields.
- **Labels** (`label-lg`, `label-md`): buttons, chips and badges.

Use at most two font weights on a screen (400 and 500).

## Layout

Spacing follows a **4 px grid**: use the `spacing` tokens, never arbitrary values.

- **Mobile:** single column, 16 px side margins, primary action at the bottom of the screen within thumb reach.
- **Web:** content centred, at most 1200 px wide, 24 px side margins. Forms are a single column, at most 480 px wide.
- Group related fields and actions; separate groups with 24 px or 32 px.

## Elevation & Depth

Hierarchy comes from **tonal surfaces**, not shadows: cards and dialogs use `surface-container` on a `surface` background. Use a shadow only for elements that float over content (menus, dialogs).

## Shapes

Rounded, friendly shapes: **fully rounded buttons and chips**, 4 px text fields, 12 px cards and 28 px dialogs.

## Components

- **Buttons:** filled (primary action, one per screen), tonal (secondary actions), outlined or text (tertiary actions, "Back", "Cancel"), danger (destructive actions, always confirmed). Minimum touch target 48 × 48 px on mobile.
- **Text fields:** outlined, with a visible label, optional helper text and an error state that replaces the helper text with the error message in `error` colour.
- **Banners:** error banner at the top of a form for errors that are not about one field (such as a server error); info banner for confirmations.
- **Cards and list items:** for collections such as members, sessions and events.
- **Chips and badges:** filters (chips) and statuses (badges).

## Do's and Don'ts

- Do use the primary colour for one main action per screen only.
- Do show validation errors next to the field they belong to, and move the focus to the first one.
- Do keep every text and background pair from the tokens; do not invent colours.
- Don't use shadows for decoration.
- Don't mix rounded and square buttons.
- Don't put more than one filled button on the same screen.
