# Plan de componentes — Historia 01: club owner's first login

> Paso 3 de `stories/01-club-owner-first-login/`. Este documento es **solo el plan**: no crea el proyecto ni incluye código.
>
> Fuentes: `1-story.md` (fuente de verdad), `2-wireframes/final/storyboard.figcraft` (wireframes aceptados, 390×844) y `DESIGN.md` (sistema visual).
>
> Plataforma: móvil, React Native + Expo, JavaScript y React Navigation (native stack). Los textos de interfaz van en inglés, como en la historia y en los wireframes.

## 1. Flujo y alcance

Camino principal:

`S1 Welcome email → S2 Checking your link → S3 Create your password → S4 Your profile → S5 Your club → S6 Dashboard, first visit`

- **S1** simula el correo de bienvenida dentro de la app (Decisión 1). Su botón abre el enlace.
- **S2** comprueba el enlace y, según el resultado, sustituye la pantalla por S3 o por E1/E2/E3.
- **E4 y E5** son estados de S3; **E6 y E7** son estados de S4; **E8–E12** son estados de S5. No son páginas nuevas.
- **E1, E2 y E3** comparten una sola página (`LinkProblemPage`); **E1b, E2b y E3b** son su estado de confirmación.
- Hasta terminar S5, cualquier ruta ajena al onboarding redirige al paso actual.
- Fuera de alcance: registro en la web, envío real de emails, login con contraseña, recuperación de contraseña, creación de usuarios y backend.

## 2. Páginas y navegación

### 2.1 Mapa de rutas

| Página | Archivo | Ruta | IDs | Componentes principales |
| --- | --- | --- | --- | --- |
| Welcome email | `app/src/pages/S1WelcomeEmailPage.js` | `WelcomeEmail` | S1 | `EmailPreviewTemplate`, `WelcomeEmailBody` |
| Checking your link | `app/src/pages/S2CheckingLinkPage.js` | `CheckingLink` (param `linkKey`) | S2 | `CenteredMessageTemplate`, `Spinner` |
| Create your password | `app/src/pages/S3CreatePasswordPage.js` | `CreatePassword` | S3, E4, E5 | `OnboardingStepTemplate`, `PasswordSetupForm` |
| Your profile | `app/src/pages/S4YourProfilePage.js` | `YourProfile` | S4, E6, E7 | `OnboardingStepTemplate`, `ProfileForm` |
| Your club | `app/src/pages/S5YourClubPage.js` | `YourClub` | S5, E8–E12 | `OnboardingStepTemplate`, `ClubForm`, `Banner` |
| Dashboard, first visit | `app/src/pages/S6DashboardFirstVisitPage.js` | `DashboardFirstVisit` | S6 | `DashboardTemplate`, `FirstVisitDashboard` |
| Link problem | `app/src/pages/LinkProblemPage.js` | `LinkProblem` (params `reason`, `ownerEmail?`) | E1, E1b, E2, E2b, E3, E3b | `CenteredMessageTemplate`, `LinkProblemPanel`, `LinkSentPanel` |

Transiciones:

- S1 `Log in to Club Manager` → `navigate('CheckingLink', { linkKey: settings.openedLink })`.
- S2 válido → `replace('CreatePassword', { ownerEmail })`; S2 expirado/usado/inválido → `replace('LinkProblem', { reason, ownerEmail })`. S2 no tiene botón de volver.
- S3 `Continue` → `navigate('YourProfile')`.
- S4 `Continue` → `navigate('YourClub')`; S4 `Back` → `navigate('CreatePassword')`.
- S5 `Back` → `navigate('YourProfile')`; S5 `Finish setup` correcto → `replace('DashboardFirstVisit')`.
- S5 `Finish setup` con error de guardado → se queda en S5, con el banner E12 y el botón cambiado a `Try again`.
- LinkProblem `Send me a new link` → no cambia de ruta: pasa al estado interno `sent` (E1b/E2b/E3b).

### 2.2 S1 — Welcome email

- **Qué muestra:** una vista simulada de bandeja de entrada (barra `Inbox`/`Search`, remitente `Club Manager` con iniciales `CM`, hora, asunto `Welcome to Club Manager`) y el cuerpo del correo. No es un buzón real.
- **Textos:** `Hello Alex,`; `Use the one-time link below to set up your club and start using Club Manager.`; `This link is valid for 24 hours and can be used only once.`; botón `Log in to Club Manager`.
- **Datos:** `identity.json` (nombre), `welcomeEmail.json` (remitente, asunto, hora, párrafos, nota de validez, texto del botón), `settings.json` (`openedLink`).
- **Estado:** ninguno.
- **Acción:** abre S2 con la clave de enlace configurada en `settings.json`.
- **IDs:** `// S1`.

### 2.3 S2 — Checking your link

- **Qué muestra:** spinner centrado y el texto `Checking your link…`. Sin botones ni cabecera.
- **Datos:** `links.json` y `settings.json`, a través de `api.checkLoginLink(linkKey)`.
- **Comportamiento:** al montar, espera el retardo configurado y resuelve. Si el enlace es válido y no se ha usado, guarda `ownerEmail` en el contexto y sustituye por S3. Si no, sustituye por `LinkProblem` con `reason` = `expired`, `used` o `invalid`.
- **IDs:** `// S2`.

### 2.4 S3 — Step 1 of 3: Create your password

- **Qué muestra:** título `Create your password`, `Step 1 of 3`, progreso con el primer segmento activo; email de solo lectura; contraseña con ojo para verla; caja `Password rules:` con `min. 8 characters`, `one uppercase letter`, `one number`; repetir contraseña con ojo; botón `Continue`.
- **Textos de campo:** `Email (read-only)`, `Password (required)`, `Enter password`, `Repeat password (required)`, `Repeat password`, `Continue`.
- **Datos:** email del dueño desde S2 (ruta/contexto); reglas desde `utils/validators.js`.
- **Estado local:** contraseña, repetición, errores, foco y visibilidad de cada campo.
- **Validación:** `Continue` deshabilitado hasta que se cumplan las tres reglas y las dos contraseñas coincidan y no estén vacías. E4 se muestra al escribir; E5 cuando la repetición no coincide.
- **Salida:** `Continue` guarda la contraseña en el borrador **en memoria** (no se persiste) y navega a S4.
- **IDs:** `// S3, E4, E5`.

### 2.5 S4 — Step 2 of 3: Your profile

- **Qué muestra:** título `Your profile`, `Step 2 of 3`, progreso con dos segmentos; `First name (required)`, `Last name (required)`, `Mobile phone (optional)`; botones `Back` y `Continue`.
- **Datos:** borrador del onboarding. Los campos empiezan vacíos: no se precargan desde `identity.json` (Decisión 3).
- **Estado local:** campos, errores y foco.
- **Validación:** E6 si nombre o apellido están vacíos; E7 si el teléfono no vacío no tiene formato válido. Al fallar, el foco va al primer campo con error.
- **Salida:** `Continue` guarda el perfil y navega a S5. `Back` vuelve a S3, que conserva sus datos.
- **IDs:** `// S4, E6, E7`.

### 2.6 S5 — Step 3 of 3: Your club

- **Qué muestra:** título `Your club`, `Step 3 of 3`, progreso completo; `Club name (required)`, `City (required)`, `Address (required)`, `Postal code (required)`, `Club contact email (required)` precargado y editable, `Logo (optional)` con `Choose file`; botones `Back` y `Finish setup`.
- **Datos:** `club.json` (email de contacto inicial y campos vacíos), borrador del onboarding, `settings.json` (`saveClubFails`, retardo) a través de `api.saveClub`.
- **Estado local:** campos, logo, errores, foco, `saving`, `saveError`.
- **Validación:** E8 por cada campo obligatorio vacío; E9 por código postal inválido; E10 por email vacío o inválido; E11 por logo que no sea imagen o supere 2 MB, simulado con `settings.logoProblem`.
- **Salida:** si todo es válido, llama a `api.saveClub`. Si falla, muestra el banner E12 y mantiene todos los datos; el botón principal pasa a `Try again` y repite el guardado. Si funciona, marca el onboarding como completo y sustituye por S6.
- **IDs:** `// S5, E8, E9, E10, E11, E12`.

### 2.7 S6 — Dashboard, first visit

- **Qué muestra:** barra superior `Club Manager`; icono grande de confirmación; `Your club is ready`; `Club setup complete`; tarjeta con nombre del club y `Ciudad - Código postal`; botón principal `Add your first users`.
- **Datos:** `api.getClub()` (club guardado o `club.json`).
- **Acción:** `Add your first users` no hace nada en esta historia: sin navegación, alerta ni enlace (Decisión 8).
- **IDs:** `// S6`.

### 2.8 E1/E2/E3 y confirmaciones — Link problem

Una sola página con dos estados: `problem` y `sent`.

- **E1:** icono de error, `This link has expired`, `Request a new link to continue.`, botón `Send me a new link`.
- **E2:** icono de error, `This link has already been used`, `Request a new link to continue.`, botón `Send me a new link`.
- **E3:** icono de error, `This link is not valid`, `Enter the email address for your club.`, campo `Email (required)` con placeholder `you@example.com`, botón `Send me a new link` y enlace de texto `contact support`.
- **Confirmación (E1b/E2b/E3b):** icono de sobre y `We have sent a new link to {maskedEmail}`. La máscara se calcula con `maskEmail`; para `alex@example.com` se muestra `a****@example.com` (Decisión 2).
- **Datos:** `reason` y `ownerEmail` desde S2 (`links.json`); en E3, el email lo escribe el dueño; `settings.json` para el retardo de `api.requestNewLink`.
- **Comportamiento:** al enviar, solo en E3 valida el email; si está vacío o mal formado muestra `Enter a valid email address` y no envía (Decisión 7). Si es válido, llama a `api.requestNewLink` y pasa al estado `sent`. `contact support` no hace nada en esta historia: sin navegación, alerta ni enlace (Decisión 8).
- **IDs:** `// E1, E1b, E2, E2b, E3, E3b`.

### 2.9 Guard de onboarding

- `OnboardingProvider` expone `status` (`email`, `checking`, `password`, `profile`, `club`, `complete`) y el borrador.
- `OnboardingGuard` envuelve el navegador: si `status !== 'complete'` y la ruta no es del onboarding, hace `replace` a la ruta del paso actual (`WelcomeEmail`, `CheckingLink`, `CreatePassword`, `YourProfile` o `YourClub`).
- La ruta inicial se decide al arrancar: si el onboarding está completo, S6; si no está completo y ya hay `ownerEmail`, S3; si no hay nada guardado, S1. `settings.startAt` permite forzar `WelcomeEmail` o `DashboardFirstVisit` para probar el guard.
- Se persisten en AsyncStorage el estado del onboarding y el borrador **excepto la contraseña**: `ownerEmail`, perfil, club y logo. La contraseña vive solo en memoria. Si la app se cierra antes de terminar, al volver se entra en S3 con la contraseña vacía y el resto de datos guardados; después S4 y S5 se rellenan con esos datos. Al hidratar, si el onboarding no está completo, `status` pasa a `password`.

## 3. Datos, servicios y estado compartido

### 3.1 JSON de `app/src/mocks/`

| Archivo | Contenido | Lo usan |
| --- | --- | --- |
| `identity.json` | `firstName: "Alex"`, `lastName: "Example"`, `email: "alex@example.com"` | S1 (saludo). S4 empieza vacío (Decisión 3) |
| `welcomeEmail.json` | `sender`, `senderInitials`, `subject`, `receivedTime`, `paragraphs`, `validityNote`, `ctaLabel` | S1 |
| `links.json` | Enlaces `valid`, `expired`, `used` con `token`, `ownerEmail`, `status` y `expiresAt`; `unknown` no existe | S2, LinkProblem |
| `club.json` | `name`, `city`, `address`, `postalCode` vacíos; `contactEmail: "alex@example.com"`; `logo: null` | S5, S6 |
| `settings.json` | `openedLink` (`valid`/`expired`/`used`/`unknown`), `saveClubFails`, `logoProblem` (`none`/`tooLarge`/`notImage`), `startAt` (`resume`/`welcome`/`dashboard`), `linkCheckDelayMs`, `saveDelayMs` | S1, S2, S5, LinkProblem, guard |

Reglas:

- Los JSON son la única fuente de datos. Solo las páginas los importan y llaman a `api`; ningún átomo, molécula, organismo o template importa JSON.
- `settings.json` es el interruptor manual de errores: se edita y se recarga la app.
- E11 no depende de archivos del proyecto: `settings.logoProblem` simula el resultado del selector de logo (`tooLarge` o `notImage`).

### 3.2 `app/src/services/api.js`

Único módulo que simula el servidor. Todas las funciones esperan el retardo de `settings.json` antes de resolver.

| Función | Entrada | Devuelve / efecto |
| --- | --- | --- |
| `checkLoginLink(linkKey)` | clave de `settings.openedLink` | `{ status: 'valid' \| 'expired' \| 'used' \| 'invalid', ownerEmail? }`. Marca el enlace válido como consumido en memoria. |
| `requestNewLink({ email })` | email opcional | `{ maskedEmail }`. No envía nada real. |
| `saveClub(club)` | datos del club | Si `settings.saveClubFails` es `true`, lanza `SAVE_FAILED`; si no, guarda el club en AsyncStorage y lo devuelve. |
| `getClub()` | — | Club guardado en AsyncStorage; si no hay, el contenido inicial de `club.json`. |

`maskEmail` vive en `app/src/utils/maskEmail.js` y se calcula desde el email real: deja la primera letra y el dominio (`alex@example.com` → `a****@example.com`, Decisión 2).

### 3.3 Validadores (`app/src/utils/validators.js`)

- `passwordRules(password)` → `{ minLength, uppercase, number }`; mínimo 8, una mayúscula y un número.
- `isPasswordValid(password)` → las tres reglas.
- `isEmailValid(email)` → formato `usuario@dominio.tld`.
- `isPhoneValid(phone)` → vacío es válido (opcional); si no, entre 7 y 15 dígitos, con `+`, espacios, guiones o paréntesis (Decisión 6).
- `isPostalCodeValid(postalCode)` → exactamente 5 dígitos (Decisión 6).
- `isLogoValid(file)` → `mimeType` de imagen y `size` ≤ 2 MB. Si `settings.logoProblem` no es `none`, la página fuerza E11 (sección 5).
- `isRequired(value)` → texto no vacío tras `trim`.

### 3.4 `OnboardingProvider` (`app/src/onboarding/OnboardingContext.js`)

Estado compartido por el flujo, no estado de pantalla:

```js
{
  status: 'email' | 'checking' | 'password' | 'profile' | 'club' | 'complete',
  ownerEmail: string,
  draft: {
    password: string,        // solo en memoria, no se persiste
    firstName: string,
    lastName: string,
    phone: string,
    club: { name, city, address, postalCode, contactEmail, logo }
  }
}
```

Acciones: `setStatus`, `setOwnerEmail`, `updateProfile`, `updatePassword`, `updateClub`, `completeOnboarding`, `reset`. Persiste en AsyncStorage en cada cambio **excepto la contraseña** y se hidrata antes de montar el navegador. Al cerrar y volver antes de terminar, se entra en S3 con la contraseña vacía y el resto de datos guardados (ver 2.9).

Las páginas conservan el estado de pantalla (errores, foco, `saving`, visibilidad de contraseña); el borrador compartido vive aquí para que `Back` y E12 no pierdan datos.

### 3.5 Datos por página

| Página | Datos que necesita | Origen |
| --- | --- | --- |
| S1 | nombre, copy del correo, enlace a abrir | `identity.json`, `welcomeEmail.json`, `settings.json` |
| S2 | estado del enlace y email del dueño | `links.json` + `settings.json` vía `api.checkLoginLink` |
| S3 | email del dueño; reglas de contraseña | ruta/contexto; `utils/validators.js` |
| S4 | nombre, apellidos y teléfono del borrador | `OnboardingContext` (empieza vacío, Decisión 3) |
| S5 | datos del club, email precargado, logo, si falla el guardado | `club.json`, `OnboardingContext`, `settings.json` vía `api.saveClub` |
| S6 | nombre, ciudad y código postal del club guardado | `api.getClub()` (club guardado o `club.json`) |
| LinkProblem | motivo, email del dueño o email introducido, retardo | `links.json` (vía S2), `settings.json` vía `api.requestNewLink` |

## 4. Componentes por nivel (Atomic Design)

Reglas que se respetan:

- Un nivel solo importa de niveles inferiores. Por eso `PasswordField` compone átomos directamente en vez de envolver `FormField`, `PasswordRules` pinta sus filas con `Icon` y no con otro componente de su nivel, y `ClubSummaryCard` se estiliza sola (no hay un `Card` genérico). Excepción acordada: `IconButton` (molécula) lo usan `PasswordField` y `LogoPicker`, también moléculas, porque el botón con icono es una pieza menor dentro de esos campos.
- Un componente por archivo, en PascalCase.
- Los componentes no importan JSON, no llaman a `api` y no navegan: reciben datos y manejadores por props.
- `Icon` e `IconButton` envuelven `@expo/vector-icons` directamente. `IconButton` vive en moléculas porque compone el átomo `Icon` y añade el objetivo táctil de 48; los átomos no usan otros componentes.

### 4.1 Átomos (`app/src/components/atoms/`)

| Componente | Props | Dónde se usa |
| --- | --- | --- |
| `Button` | `label`, `variant` (`filled`/`outlined`/`text`/`danger`), `onPress`, `disabled`, `style`, `accessibilityLabel`, `testID` | S1, S3, S4, S5, S6, LinkProblem, templates |
| `Input` | `value`, `onChangeText`, `placeholder`, `secureTextEntry`, `editable`, `keyboardType`, `autoCapitalize`, `onBlur`, `onFocus`, `hasError`, `inputRef`, `nativeID`, `accessibilityLabel`, `accessibilityHint`, `maxLength` | `FormField`, `PasswordField` |
| `FieldLabel` | `label`, `required` | `FormField`, `PasswordField`, `LogoPicker` |
| `FieldMessage` | `message`, `variant` (`helper`/`error`), `nativeID` | `FormField`, `PasswordField`, `LogoPicker` |
| `Icon` | `name`, `size`, `color` | `PasswordRules`, `IconButton`, `StatusIcon`, `LogoPicker` |
| `Spinner` | `size`, `color`, `accessibilityLabel` | S2 |
| `Divider` | `style` | `TopAppBar`, `EmailPreviewTemplate` |
| `ProgressSegment` | `state` (`done`/`current`/`todo`) | `StepProgress` |

### 4.2 Moléculas (`app/src/components/molecules/`)

| Componente | Props | Dónde se usa |
| --- | --- | --- |
| `FormField` | `label`, `required`, `value`, `onChangeText`, `placeholder`, `error`, `helperText`, `editable`, `secureTextEntry`, `keyboardType`, `autoCapitalize`, `onBlur`, `inputRef`, `nativeID`, `testID` | `ProfileForm`, `ClubForm`, `LinkProblemPanel` (E3) |
| `IconButton` | `name`, `size`, `onPress`, `accessibilityLabel`, `style` | `PasswordField` (ojo), `LogoPicker` (quitar archivo) |
| `PasswordField` | `label`, `required`, `value`, `onChangeText`, `placeholder`, `error`, `onBlur`, `inputRef`, `testID` | S3 (contraseña y repetición) |
| `PasswordRules` | `rules` (`[{ key, label, met }]`) | `PasswordSetupForm` |
| `StepProgress` | `current` (1–3), `total` | `OnboardingStepTemplate` |
| `Banner` | `variant` (`error`/`info`), `message`, `nativeID` | S5 (E12) |
| `ClubSummaryCard` | `name`, `city`, `postalCode` | `FirstVisitDashboard` |
| `StatusIcon` | `variant` (`error`/`success`), `name`, `size` | `LinkProblemPanel`, `LinkSentPanel`, `FirstVisitDashboard` |
| `TopAppBar` | `title` | `DashboardTemplate` |
| `LogoPicker` | `fileName`, `previewUri`, `error`, `onPick`, `onRemove`, `inputRef`, `nativeID` | `ClubForm` |

`PasswordField` guarda internamente si la contraseña se ve o no; es estado visual, no dato del formulario.

### 4.3 Organismos (`app/src/components/organisms/`)

| Componente | Props | Dónde se usa |
| --- | --- | --- |
| `WelcomeEmailBody` | `greeting`, `paragraphs`, `validityNote`, `ctaLabel`, `onOpenLink` | S1 |
| `PasswordSetupForm` | `email`, `password`, `repeatPassword`, `passwordError`, `repeatError`, `rules`, `onChangePassword`, `onChangeRepeat`, `onBlurPassword`, `onBlurRepeat`, `passwordRef`, `repeatRef` | S3 |
| `ProfileForm` | `firstName`, `lastName`, `phone`, `errors` (`{ firstName, lastName, phone }`), `onChangeField`, `onBlurField`, `refs` (`{ firstName, lastName, phone }`) | S4 |
| `ClubForm` | `clubName`, `city`, `address`, `postalCode`, `contactEmail`, `logo`, `errors`, `onChangeField`, `onBlurField`, `onPickLogo`, `onRemoveLogo`, `refs` | S5 |
| `LinkProblemPanel` | `reason` (`expired`/`used`/`invalid`), `email`, `emailError`, `onChangeEmail`, `onBlurEmail`, `emailRef`, `onSend`, `onContactSupport` | `LinkProblemPage` |
| `LinkSentPanel` | `message` | `LinkProblemPage` |
| `FirstVisitDashboard` | `clubName`, `city`, `postalCode`, `onAddUsers` | S6 |

El tick de S6 se pinta con `StatusIcon` en variante `success`: icono verde `success` sin círculo de fondo (Decisión 10).

### 4.4 Templates (`app/src/components/templates/`)

| Componente | Props | Dónde se usa |
| --- | --- | --- |
| `OnboardingStepTemplate` | `title`, `step`, `totalSteps` (3), `children`, `banner`, `primaryAction` (`{ label, onPress, disabled, testID }`), `secondaryAction` (`{ label, onPress }`, opcional) | S3, S4, S5 |
| `CenteredMessageTemplate` | `children`, `footer`, `testID` | S2, `LinkProblemPage` |
| `EmailPreviewTemplate` | `senderName`, `senderInitials`, `subject`, `receivedTime`, `children` | S1 |
| `DashboardTemplate` | `title`, `children` | S6 |

`OnboardingStepTemplate` coloca el título, `StepProgress`, el contenido desplazable y las acciones al pie. `banner` permite poner el banner E12 en la parte superior del contenido de S5. `CenteredMessageTemplate` centra el contenido y deja el `footer` (botón) al fondo, dentro del alcance del pulgar.

### 4.5 Páginas (`app/src/pages/`)

| Página | Compone | Estado que mantiene |
| --- | --- | --- |
| `S1WelcomeEmailPage` | `EmailPreviewTemplate` + `WelcomeEmailBody` | ninguno |
| `S2CheckingLinkPage` | `CenteredMessageTemplate` + `Spinner` | resultado de la comprobación |
| `S3CreatePasswordPage` | `OnboardingStepTemplate` + `PasswordSetupForm` | contraseña, repetición, errores, foco |
| `S4YourProfilePage` | `OnboardingStepTemplate` + `ProfileForm` | campos, errores, foco |
| `S5YourClubPage` | `OnboardingStepTemplate` + `ClubForm` + `Banner` | campos, logo, errores, foco, `saving`, `saveError` |
| `S6DashboardFirstVisitPage` | `DashboardTemplate` + `FirstVisitDashboard` | ninguno |
| `LinkProblemPage` | `CenteredMessageTemplate` + `LinkProblemPanel` / `LinkSentPanel` | `mode` (`problem`/`sent`), email de E3, error |

### 4.6 Estructura de archivos propuesta

```text
app/
  App.js                         # providers + navegador
  src/
    theme.js
    mocks/                       # identity, welcomeEmail, links, club, settings
    services/api.js
    utils/validators.js
    utils/maskEmail.js
    onboarding/OnboardingContext.js
    navigation/AppNavigator.js
    navigation/OnboardingGuard.js
    components/atoms/
    components/molecules/
    components/organisms/
    components/templates/
    pages/
```

Dependencias añadidas además de Expo y React Navigation: `@react-native-async-storage/async-storage`, `expo-document-picker`, `expo-font`, `@expo-google-fonts/roboto` y `@expo/vector-icons`.

## 5. Errores E1–E12: activación manual y comportamiento

Todos los errores se prueban a mano sin backend. Los de enlace, el de guardado y el de logo se activan desde `app/src/mocks/settings.json`; el resto se provoca escribiendo datos en la pantalla.

Si la app ya está con el onboarding completo, pon `settings.startAt = "welcome"` (o borra el estado local de AsyncStorage) para volver a empezar en S1 y poder probar E1–E3 y E12.

| ID | Dónde | Cómo activarlo a mano | Qué debe pasar |
| --- | --- | --- | --- |
| E1 | S2 → LinkProblem | `settings.openedLink = "expired"`; recargar; S1 → `Log in to Club Manager`; esperar S2 | E1 con `This link has expired`, `Request a new link to continue.` y `Send me a new link`; al pulsar, E1b con el email enmascarado |
| E2 | S2 → LinkProblem | `settings.openedLink = "used"`; mismo recorrido | E2 con `This link has already been used`; al pulsar, E2b |
| E3 | S2 → LinkProblem | `settings.openedLink = "unknown"`; mismo recorrido | E3 con `This link is not valid`, campo de email, `Send me a new link` y `contact support`; al enviar un email válido, E3b |
| E4 | S3 | Escribir `short` (falla mínimo y mayúscula y número), `lowercase1` (falla mayúscula) o `NoNumber` (falla número) | Mensaje bajo la contraseña y reglas incumplidas en rojo; `Continue` deshabilitado. E4 aparece al escribir, no al pulsar |
| E5 | S3 | Contraseña `Example123`, repetición `example123` | `Passwords do not match` bajo la repetición; `Continue` deshabilitado (Decisión 5) |
| E6 | S4 | Vaciar `First name` o `Last name` y pulsar `Continue` | `This field is required` bajo el campo vacío; foco en el primer campo con error |
| E7 | S4 | Escribir `abc` en `Mobile phone` y pulsar `Continue` | `Enter a valid phone number` bajo el teléfono; foco en el campo |
| E8 | S5 | Vaciar uno o varios de `Club name`, `City`, `Address`, `Postal code` y pulsar `Finish setup` | `This field is required` bajo cada campo vacío; foco en el primero |
| E9 | S5 | Escribir `ABCDE` en `Postal code` y pulsar `Finish setup` | `Enter a valid postal code` bajo el campo |
| E10 | S5 | Vaciar `Club contact email` o escribir `not-an-email` y pulsar `Finish setup` | `Enter a valid email address` bajo el campo |
| E11 | S5 | Poner `settings.logoProblem = "notImage"` o `"tooLarge"`; recargar; en `Logo`, pulsar `Choose file` y elegir cualquier archivo | `The logo must be an image smaller than 2 MB` bajo el logo; al quitar el archivo y volver a poner `logoProblem = "none"`, el error desaparece |
| E12 | S5 | `settings.saveClubFails = true`; rellenar S5 con datos válidos y pulsar `Finish setup` | Banner superior `We could not save your club. Your data is safe.`; el botón principal pasa a `Try again`; los datos siguen ahí. Si se mantiene `true`, `Try again` vuelve a mostrar el banner; al poner `false`, `Try again` guarda y lleva a S6 |

Notas de accesibilidad aplicadas a todos:

- Cada campo tiene etiqueta visible; los obligatorios muestran `(required)` y el opcional `(optional)`.
- El error se asocia al campo con `nativeID` + `aria-describedby` donde esté disponible y se incluye en el `accessibilityLabel` nativo.
- Al enviar, el foco va al primer campo con error. Si el único error es el logo (E11), se hace scroll hasta él y se anuncia el mensaje con `AccessibilityInfo`.
- El banner E12 y el mensaje de confirmación E1b/E2b/E3b se anuncian al aparecer.

## 6. Estilos: globales y de componente

### 6.1 Globales (`app/src/theme.js`)

Se copian literalmente los tokens de `DESIGN.md`, sin inventar colores:

- **`colors`:** `primary`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`, `secondary`, `onSecondary`, `secondaryContainer`, `onSecondaryContainer`, `tertiary`, `onTertiary`, `error`, `onError`, `errorContainer`, `onErrorContainer`, `success`, `surface`, `onSurface`, `surfaceContainer`, `onSurfaceVariant`, `outline`, `outlineVariant`.
- **`typography`:** `headlineLg`, `headlineSm`, `titleLg`, `titleMd`, `bodyLg`, `bodyMd`, `bodySm`, `labelLg`, `labelMd`, con `fontFamily`, `fontSize`, `lineHeight`, `fontWeight` y `letterSpacing` de `DESIGN.md`. Solo pesos 400 y 500. Roboto se carga con `expo-font` y `@expo-google-fonts/roboto`.
- **`spacing`:** `xs: 4`, `sm: 8`, `md: 16`, `lg: 24`, `xl: 32`, `xxl: 48`, `marginMobile: 16`, `marginDesktop: 24`, `formMaxWidth: 480`, `contentMaxWidth: 1200`.
- **`radius`:** `none: 0`, `xs: 4`, `sm: 8`, `md: 12`, `lg: 16`, `xl: 28`, `full: 9999`.
- **`layout`:** `minTouchTarget: 48`, `topAppBarHeight: 64`, `fieldHeight: 56`, `buttonHeight: 40`, `screenMaxWidth: 1200`.
- **Fondo y texto base:** `surface` y `onSurface`.

El verde (`success`) solo se usa en el tick de S6 (Decisión 10); el resto de estados correctos usa `primary` y los incorrectos `error`. No hay sombras decorativas; en esta historia no hay menús ni diálogos flotantes.

### 6.2 Estilos por componente

| Componente | Estilos propios |
| --- | --- |
| `Button` | Altura 40 con `hitSlop` hasta 48 de objetivo táctil; radio `full`; `labelLg`; padding 24 (texto 12). `filled`: `primary`/`onPrimary`; `outlined`: `surface`, borde `outline`, texto `primary`; `text`: solo texto `primary`; `danger`: `error`/`onError`; deshabilitado: `surfaceContainer` + `onSurfaceVariant`. |
| `Input` | Altura 56, radio `xs`, borde 1 `outline`, padding 16, `bodyLg`, fondo `surface`; foco con borde `primary`; error con borde `error`; solo lectura con fondo `surfaceContainer` y texto `onSurfaceVariant`. |
| `FieldLabel` | `bodySm`, `onSurfaceVariant`; `(required)`/`(optional)` en el mismo texto. |
| `FieldMessage` | `bodySm`; `helper` en `onSurfaceVariant`, `error` en `error`; sustituye al helper, no se muestran los dos. |
| `FormField` | Etiqueta, campo y mensaje en columna con separación 8; margen inferior 16 entre campos. |
| `PasswordField` | Igual que `FormField`, con el ojo alineado a la derecha, botón de 48×48 y 16 de separación. |
| `PasswordRules` | Caja `surfaceContainer`, radio `sm`, padding `md`; título `bodySm`; filas con icono de 16 y texto `bodySm`; cumplida en `primary`, incumplida en `error`. |
| `StepProgress` | Tres segmentos de 4 px de alto, radio `full`, separación 8; completado/actual en `primary`, pendiente en `outlineVariant`. |
| `Banner` | `errorContainer`/`onErrorContainer`, radio `sm`, padding `md`, `bodyMd`. |
| `ClubSummaryCard` | `surfaceContainer`, radio `md`, padding `md`; nombre en `titleMd`, ciudad/código en `bodyMd` y `onSurfaceVariant`. |
| `StatusIcon` | Variante error: círculo de 80×80 `errorContainer` + icono `error`. Variante éxito: icono de 80×80 en `success` **sin círculo de fondo**, como en S6. |
| `TopAppBar` | Altura 64, fondo `surface`, título `titleLg`, padding horizontal `md`, `Divider` inferior `outlineVariant`. |
| `LogoPicker` | Caja de 56 de alto con borde `outline`, radio `xs`, icono + `Choose file` + nombre del archivo; miniatura de 40×40 con radio `sm`; borde `error` y mensaje si E11. |
| `WelcomeEmailBody` | Párrafos `bodyMd` con separación `md`; nota de validez `bodySm` en `onSurfaceVariant`; CTA a ancho completo. |
| `PasswordSetupForm` | Email de solo lectura, contraseña, reglas y repetición; separación `lg` entre bloques. |
| `ProfileForm` | Tres campos en columna, separación `md`. |
| `ClubForm` | Campos en columna con separación `md`; email precargado; logo al final; separación `lg` antes del logo. |
| `LinkProblemPanel` | Contenido centrado; icono, título `headlineSm`, texto `bodyMd`, campo de E3 y botón; enlace `contact support` en `primary`. |
| `LinkSentPanel` | Icono de sobre centrado y mensaje `titleMd`/`bodyMd`; sin acciones. |
| `FirstVisitDashboard` | Héroe centrado con icono, título `headlineSm`, subtítulo `bodyMd`, tarjeta y botón principal al fondo. |
| `OnboardingStepTemplate` | Fondo `surface`; padding horizontal `marginMobile` (16, medidas de `DESIGN.md`, Decisión 9), título `headlineSm`, etiqueta `Step N of 3` en `bodySm`, contenido con separación `lg`, ancho máximo `formMaxWidth` centrado; acciones al pie, primaria a ancho completo y `Back` de texto/outlined. |
| `CenteredMessageTemplate` | Fondo `surface`, contenido centrado, padding `lg`, `footer` al fondo con padding `lg`; respeta el safe area. |
| `EmailPreviewTemplate` | Chrome simulado de bandeja: barra superior, remitente, asunto y divisores con `outlineVariant`; cuerpo con padding `lg`; todo con tokens. No se dibuja la barra de estado ni el indicador home del sistema. |
| `DashboardTemplate` | `TopAppBar` + contenido con padding `marginMobile`/`marginDesktop`, ancho máximo `contentMaxWidth`, fondo `surface`. |
| Páginas | Solo fondo, safe area y composición; no tienen colores ni tipografías propias. |

## 7. Trazabilidad de los criterios de aceptación

| Criterio | Dónde se cubre |
| --- | --- |
| 1. Enlace válido → S2 y S3 con email de solo lectura | S1 → S2 → S3; `Email (read-only)` |
| 2. Enlace caducado → E1 y confirmación | E1 + E1b |
| 3. Enlace ya usado → E2 y confirmación | E2 + E2b |
| 4. Enlace no válido → E3, nuevo enlace o soporte | E3 + E3b; `contact support` sin acción en esta historia (Decisión 8) |
| 5. Contraseña inválida o distinta → E4/E5 y no continuar | Estados de S3 con `Continue` deshabilitado |
| 6. Nombre vacío o teléfono inválido → E6/E7 y no continuar | Estados de S4; foco en el primer error |
| 7. Campos vacíos, código postal, email o logo inválidos → E8–E11 y no terminar | Estados de S5 |
| 8. Guardado falla → E12 y los datos siguen tras `Try again` | Estado E12 de S5 + `OnboardingContext` |
| 9. `Back` en S4/S5 muestra los datos anteriores | Navegación a S3/S4 + borrador compartido |
| 10. `Finish setup` correcto → S6 | `api.saveClub` + `replace('DashboardFirstVisit')` |
| 11. Onboarding sin terminar → cualquier página vuelve al paso actual | `OnboardingGuard` + `settings.startAt = "dashboard"` para probarlo |

## 8. Decisiones

Resuelven las dudas entre `1-story.md`, los wireframes de `2-wireframes/final/` y `DESIGN.md`. Este plan las aplica.

1. **S1 se simula dentro de la app.** No se abre el buzón real del dueño: es una pantalla de demostración con la bandeja, el remitente y el cuerpo del correo; su botón abre el enlace en S2. Afecta a la ruta inicial y al criterio 1.
2. **El email enmascarado se calcula desde el email real.** `maskEmail` deja la primera letra y el dominio: `alex@example.com` → `a****@example.com`. Se usa en E1b, E2b y E3b; no se escribe el literal `m****@example.com`.
3. **S4 y S5 empiezan vacíos**, salvo `Club contact email` en S5, que se precarga desde `club.json` y es editable. Los valores de los wireframes (`Alex`, `Example Club`, `Madrid`, `Calle Principal 1`, `28001`) son solo ilustrativos. Así se prueban E6 y E8 vaciando campos.
4. **Se mantienen los textos de los wireframes aceptados**, además de los de la historia: `Request a new link to continue.` (E1/E2), `Enter the email address for your club.` (E3), `Does not meet the password rules` (E4), `Club setup complete` (S6), etc.
5. **En E5 `Continue` está desactivado**, igual que en E4, mientras las contraseñas no coincidan o no se cumplan las reglas. No hay un estado pulsable que bloquee después; no era una contradicción.
6. **Teléfono y código postal:** se aplican las reglas propuestas en 3.3. Teléfono opcional, de 7 a 15 dígitos, con `+`, espacios, guiones o paréntesis; código postal español de exactamente 5 dígitos.
7. **Email en E3:** si está vacío o mal formado, se muestra `Enter a valid email address` bajo el campo y no se envía el enlace. El botón sigue pulsable para poder provocar el error.
8. **`contact support` en E3 y `Add your first users` en S6 no hacen nada** en esta historia: sin navegación, alerta ni enlace. Se mantienen visibles porque están en los wireframes.
9. **Mandan las medidas de `DESIGN.md`:** márgenes laterales de 16 px en móvil, campos de 56 px de alto y botones de 40 px con objetivo táctil de 48. Los wireframes solo inspiran la composición; sus 24/48/44–52 px no se copian.
10. **El tick de S6 es verde**, con `success` (`#2E7D32`) de `DESIGN.md`, sin círculo de fondo, como en el wireframe. Es el único uso del verde; el resto de estados correctos usa `primary`.
