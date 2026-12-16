# Step 3, components: final prompt

- Agent and model: OpenCode 2 with Big Pickle (OpenCode free model)
- Platform: mobile (React Native with Expo, tested on an Android emulator)

## Final prompt

The single prompt that, sent in a **new session** together with your reviewed `plan.md`, produces the accepted components. Paste it exactly as you sent it, and try it in a new session before you deliver.

```text
Implementa en app/ la historia 02 siguiendo AGENTS.md, DESIGN.md y el plan aprobado stories/02-club-users-crud/3-components/plan.md. Lee antes stories/02-club-users-crud/1-story.md (es la fuente de verdad) y plan.md. No cambies nada de stories/ y no leas las carpetas transcripts/ ni screenshots/. app/ ya tiene la historia 01.

Trabaja en este orden sin esperar confirmación. Al acabar cada fase comprueba que compila con `npx expo export --platform android` y corrige antes de seguir:
1. users.json, settings.json, services/api y validadores.
2. Átomos, moléculas, organismos y template, nuevos o modificados.
3. Páginas, navegación, guard y el botón "Add your first users", con el comentario de IDs de pantalla al inicio de cada página.

Reglas:
- Cada nivel de Atomic Design importa solo de los inferiores. Los átomos no importan otros componentes.
- Solo las páginas importan JSON, llaman a services/api, navegan y guardan estado.
- Nada de props de la web (htmlFor, aria-*, div, span). Los ids llegan por props.
- Colores, tamaños y espaciados salen de theme.js. Sin success en esta historia.
- La historia 01 debe seguir funcionando igual, salvo que su botón de S6 ahora abre la lista.

Detalles que se deben cumplir (si plan.md dice otra cosa, mandan estos):
- E8 y E9: cuando falla el guardado o el borrado, el botón principal pasa a decir "Try again" (en S2, S4 y S5) y repite la acción.
- Con React Navigation 7, navigation.navigate a una pantalla anterior apila una nueva. "Cancel" en S2, S4 y S5 y "Back to users" deben volver atrás (goBack o popTo). Tras pulsar "Cancel", el botón atrás de Android no puede devolver al formulario ni a la confirmación.
- El selector de rol de S2 y S4 va en dos filas de dos botones del mismo ancho. El filtro de S1 va aparte.
- Un chip seleccionado y desactivado conserva el fondo de seleccionado: en S4, al editar el propio usuario, se ve que "Admin" es el rol actual y los otros tres se ven desactivados.
- S3: el título de la pantalla es el nombre del usuario, sin "User detail", y la tarjeta no repite el nombre ni muestra la etiqueta de rol; el rol aparece solo en la fila "Role".

Que compile no basta: un identificador sin definir compila y hace que la app se caiga al arrancar. Antes de terminar, revisa que no haya identificadores sin definir, incluidas las dependencias de los useEffect, y que cada componente nuevo se usa.

Al terminar, lista qué criterios 1-13 se cubren, cómo se prueba cada uno a mano y cómo activar cada error E1-E10.
```

Tested in a new session on: 09/12/2026. Result: válido. La app compila, arranca y cumple lo que probé en el emulador: lista y filtro, E2, E3-E7, E8 y E9 con "Try again", cancelar sin volver atrás con el botón de Android, tras crear o borrar no se vuelve al formulario, selector de rol en dos filas, rol de "Admin" visible al editarse a uno mismo, E10 y S3 con el nombre como título. Diferencias con la versión aceptada: en S3 el botón de arriba es solo una flecha, sin el texto "Back to users" que pide la historia; el campo de teléfono se llama "Mobile phone" sin "(optional)"; y en S3 "Edit" es un botón con borde en lugar de relleno. Sesión y capturas en `prompt-test/`.

## Iterations

One line per change: what you changed, why, and the feedback that led to it. The full sessions are in `transcripts/`.

| Version | What I changed | Why / feedback (from whom) |
| --- | --- | --- |
| v1 | Primer prompt: escribir solo `plan.md`, con páginas, componentes, datos, errores, estilos, criterios y una sección "Dudas" | AGENTS.md pide planificar antes de programar. Las decisiones que la historia no aclara las quería tomar yo |
| v2 | Datos exactos de los 6 usuarios, diseño del storyboard descrito en texto y respuestas a las dudas | Revisión con asistente de IA: el modelo no puede ver imágenes y se inventó usuarios. De las dudas salió bloquear el rol del dueño, y lo añadí a la historia |
| v3 | Aprobado el plan con dos aclaraciones (`startAt: "usersList"` en instalación limpia y `resetUsers` una vez por arranque) y orden de implementación por fases | Revisión con asistente de IA del plan corregido |
| v4 | Corregidos el fallo de arranque, "Try again" en E8 y E9, la navegación al cancelar, el selector de rol en dos filas y S3 | Prueba en el emulador (asistente de IA): la app compilaba pero se caía al arrancar; el resto no cumplía la historia o el plan |
| v5 | El rol seleccionado se ve aunque el selector esté desactivado | Prueba en el emulador (asistente de IA): al editar el propio usuario no se veía que era "Admin". **Versión aceptada** |
| Prompt final | Implementación y correcciones de v4 y v5 reunidas en un solo prompt | Para que una sesión nueva llegue al resultado sin repetir los fallos |
