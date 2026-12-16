# Step 3, components: final prompt

- Agent and model: OpenCode 2 with Big Pickle (OpenCode free model)
- Platform: mobile (React Native with Expo, JavaScript, React Navigation, Atomic Design). Probada en un emulador Android con Expo Go.

## Final prompt

The single prompt that, sent in a **new session** together with your reviewed `plan.md`, produces the accepted components. Paste it exactly as you sent it, and try it in a new session before you deliver.

```text
El plan stories/01-club-owner-first-login/3-components/plan.md está aprobado. Impleméntalo en app/ siguiendo AGENTS.md y DESIGN.md. Lee antes 1-story.md (es la fuente de verdad), plan.md, DESIGN.md y los wireframes de 2-wireframes/final/. No cambies nada de stories/, plan.md incluido: si algo del plan te parece mal, dímelo y no lo cambies.

Trabaja en este orden y no esperes confirmación entre fases. Al acabar cada una comprueba que el proyecto compila con `npx expo export --platform android` y corrige los errores antes de seguir:
1. Proyecto Expo en JavaScript dentro de app/, con las dependencias del plan, theme.js, mocks, services/api, utils y OnboardingContext. Quita la pantalla de plantilla de Expo.
2. Átomos, moléculas, organismos y templates, cada uno en su carpeta y en su fichero en PascalCase.
3. Páginas, navegación y OnboardingGuard, con el comentario de IDs de pantalla al inicio de cada página (por ejemplo // S3, E4, E5). App.js debe montar la navegación real.

Reglas que no puedes saltarte:
- Cada nivel de Atomic Design importa solo de los niveles inferiores. Los átomos no importan ningún otro componente: un botón con icono que use el átomo Icon es una molécula.
- Solo las páginas importan JSON, llaman a services/api, navegan y guardan estado. Los componentes reciben todo por props.
- No uses props de la web (htmlFor, aria-*, div, span). La etiqueta y el campo se enlazan con accessibilityLabel y nativeID, y los ids llegan por props: un componente reutilizable nunca lleva un id fijo.
- Los colores, tamaños y espaciados salen de theme.js (tokens de DESIGN.md). Ningún componente lleva colores escritos a mano. El verde (success) solo se usa en el tick de S6.
- La contraseña vive solo en memoria y no se guarda en AsyncStorage.
- Si el onboarding se interrumpe, al volver se entra en S3 con la contraseña vacía y el resto de datos conservados. Back no pierde los datos.
- El email de contacto de S5 viene rellenado la primera vez que se entra, pero es editable: el usuario puede vaciarlo y debe quedarse vacío (también al volver con Back). Rellénalo una sola vez, no cada vez que el campo esté vacío.
- En un envío fallido el foco pasa al primer campo con error. En S3 no hay envío fallido: los errores salen al escribir y Continue está desactivado hasta que todo es válido.
- Todos los errores E1-E12 se pueden activar a mano desde app/src/mocks/settings.json.
- OnboardingGuard envuelve el navegador y obtiene la navegación con useNavigationContainerRef. Nunca uses useNavigation en un componente que esté dentro de NavigationContainer pero fuera de una pantalla: la app se cae al arrancar.
- Las funciones del contexto (setStatus, setOwnerEmail, etc.) se estabilizan con useCallback y el valor del contexto con useMemo. Ningún useEffect puede depender de una función que cambie en cada render: provocaría un bucle infinito ("Maximum update depth exceeded").
- No crees ni sigas ningún AGENTS.md dentro de app/: las instrucciones son solo las de la raíz del proyecto.
- El hecho de que el proyecto compile no prueba que los componentes funcionen si ninguna pantalla los importa. Antes de dar la tarea por terminada comprueba que cada componente está importado desde alguna página y que la app arranca.

Al terminar, lista qué criterios de aceptación 1-11 de la historia cubre la implementación y cómo se comprueba cada uno a mano, y cómo activar cada error E1-E12 desde settings.json.
```

Tested in a new session on: 09/12/2026 (first attempt). Result: no válido, aunque compila. Genera los 4 niveles de componentes (8 átomos, 10 moléculas, 7 organismos y 4 templates), las 7 pantallas, el guard y el contexto, pero la app se cae al arrancar con "Couldn't get the navigation state": `OnboardingGuard` usa `useNavigation` dentro de `NavigationContainer` pero fuera del navegador. Quitando el guard en una copia, S1 se ve bien y al pulsar el enlace S2 entra en un bucle infinito ("Maximum update depth exceeded"): las funciones del contexto (`setStatus`, `setOwnerEmail`…) se recrean con cada cambio de estado y el `useEffect` de S2 depende de ellas.

Second attempt (09/12/2026, con las tres reglas de la v8): válido. La app compila y arranca en un emulador limpio (el propio agente la probó en el emulador). Comprobado a mano: S1, S2 y S3 con E4 y E5, S4 con E6 y E7, Back que conserva los datos, S5 con E8, E9 y E10, Finish setup hasta S6, E12 con el botón "Try again" y datos conservados, y, al cerrar la app a mitad del onboarding, al volver se entra en S3 con la contraseña vacía y el nombre y apellidos conservados. No he probado E11 (logo) ni E1-E3 (enlaces no válidos). Mismos 4 niveles de componentes que el primer intento. Sesión y capturas en `prompt-test/`.

## Iterations

One line per change: what you changed, why, and the feedback that led to it. The full sessions are in `transcripts/`.

Todo el paso 3 se hizo en una única sesión de OpenCode (`ses_db9998ae2ffeEpMK66xNviMjjI`). Los ficheros de `transcripts/` son exportaciones sucesivas de esa misma sesión: cada una contiene a la anterior y la última (`session-fcb5da09-…`) las contiene todas.

Antes de la v1 preparé `AGENTS.md` (React Native, Expo, JavaScript, `StyleSheet`, React Navigation y Atomic Design, que enseñó el profesor de Programación Multimedia) y `DESIGN.md` (color primario azul oscuro y color `success` verde solo para el tick de S6, con el lint a 0 errores).

| Version | What I changed | Why / feedback (from whom) |
| --- | --- | --- |
| v1 | Primer prompt: leer la historia, los wireframes y DESIGN.md y escribir solo `plan.md`, sin código, con una sección "Dudas" para las contradicciones. | Es lo que pide AGENTS.md (plan primero). Resultado: plan de 8 secciones con 10 dudas. |
| v2 | Corrección de `plan.md`: texto de S1, la contraseña no se guarda en AsyncStorage, E11 con una opción en `settings.json`, y respuestas a las 10 dudas ("Dudas" pasa a "Decisiones"). Se envió dos veces porque se cortó por el límite diario del modelo gratuito. | Mi revisión del plan con Claude Code: el texto de S1 no coincidía con la historia, guardar la contraseña era inseguro y E11 no se podía probar eligiendo archivos desde el móvil. Yo decidí las 10 dudas. |
| v3 | Aprobación del plan y orden de construir en tres fases (proyecto, componentes, páginas), con parada y compilación al final de cada una. | Evitar perderlo todo si el modelo gratuito se corta, y revisar cada fase antes de seguir. |
| v4 | Fase 2: átomos, moléculas, organismos y templates, sin tocar páginas ni navegación. | Aprobación de la fase 1 (compilaba y la revisé a mano). |
| v5 | Tres correcciones antes de la fase 3: `IconButton` pasa a moléculas, quitar `htmlFor`, y `LogoPicker` recibe `nativeID` por props. | Mi revisión de la fase 2 con Claude Code: un átomo importaba otro componente, `htmlFor` no existe en React Native y había un id fijo en un componente reutilizable. Además descubrimos que el bundle no cambió de tamaño: compilar no prueba nada si nadie importa los componentes. |
| v6 | Corrección del email de contacto de S5: se rellena solo la primera vez y se puede vaciar. | Mis pruebas en el emulador de Android: al vaciar el campo se volvía a rellenar solo y E10 con el email vacío era imposible. |
| v7 | Prompt final: junta v3-v6 en un solo mensaje, con las lecciones convertidas en reglas (niveles, props de web, ids, email, foco, comprobar que los componentes se importan). | Para poder repetir todo en una sesión nueva. Pendiente de probar. |
| v8 | Prompt final: tres reglas nuevas (el guard envuelve el navegador con `useNavigationContainerRef`, funciones del contexto estables con `useCallback` y `useMemo`, y no crear un `AGENTS.md` dentro de `app/`). | Primera prueba en sesión nueva (mis pruebas en el emulador con Claude Code): la app compilaba pero se caía al arrancar (`useNavigation` fuera de una pantalla) y, sin el guard, S2 entraba en un bucle infinito. Además Expo creó un `AGENTS.md` dentro de `app/`. |
