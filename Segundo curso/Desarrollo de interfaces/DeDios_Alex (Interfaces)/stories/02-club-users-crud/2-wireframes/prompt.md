# Step 2, wireframes: final prompt

- Agent and model: OpenCode 2 with Big Pickle (OpenCode free model) and FigCraft (MCP)
- Platform: mobile (390x844)
- Canvas link or design file: `final/storyboard.figcraft` (image: `final/storyboard.png`)

## Final prompt

The single prompt that, sent in a **new session**, produces the accepted result. Paste it exactly as you sent it, and try it in a new session before you deliver.

```text
HERRAMIENTA: FigCraft. (Con otra herramienta de diseño, cambia solo esta línea por su nombre: el resto del prompt no depende de ella.)
Lee stories/02-club-users-crud/1-story.md (es la fuente de verdad) y dibuja el storyboard completo de la historia, para móvil (frames de 390x844), en baja fidelidad. Empieza de cero: no copies versiones anteriores de la carpeta 2-wireframes/, no mires la carpeta de la historia 01 y no uses DESIGN.md.
Empieza en un documento NUEVO y vacío. Si la herramienta tiene abierto algún documento, no lo leas, no lo cambies y no lo guardes: crea otro, y si no puedes, para y dímelo.
Cambia el documento SOLO con las funciones de la herramienta indicada arriba: no leas ni escribas su archivo con scripts, unzip ni editando su contenido. Si una herramienta no te permite hacer algo, para y dímelo.

ESTILO
- Blanco, negro y grises. Rojo solo para mensajes de error, flechas de error y los botones "Delete" (S3) y "Delete user" (S5).
- Textos de pantalla en inglés, exactamente como en la historia. No añadas textos que no estén en la historia o en este prompt.
- Todas las pantallas con la misma barra de estado (9:41, "Signal WiFi 100%" y batería, sin que el porcentaje toque la batería).
- Márgenes laterales de 24 px, campos de 48 px y botones de 44 px de alto, con el texto del botón a 16 px y centrado.
- Cada campo con su etiqueta a 14 px, entera encima del campo, con 6 px de separación, y con "(required)" u "(optional)". Ningún control pisa una etiqueta.
- El mensaje de error en rojo, 4 px debajo de su campo, sin tocar la etiqueta siguiente.
- Cada fila de usuario es una caja con borde gris. Los banners de error (E8, E9) van encima de los botones de abajo o de confirmación, con borde rojo y fondo rojo muy claro; nunca arriba de la pantalla.

DATOS (inventados, los mismos en todas las pantallas)
- Alex Example, alex@example.com, Admin (es el dueño que ha iniciado sesión), sin teléfono
- Maria Lopez, maria@example.com, Coach
- Dani Ruiz, dani@example.com, Athlete, 600 000 000
- Lucia Gomez, lucia@example.com, Athlete
- Pablo Martin, pablo@example.com, Staff
- Sara Diaz, sara@example.com, Coach
- Usuario nuevo que se crea: Nora Vega, nora@example.com, Athlete, sin teléfono

PANTALLAS
- S1: "Users", "6 users", "Filter by role" (All, Athlete, Coach, Staff, Admin; "All" marcado), los 6 usuarios como filas con nombre, email, rol y ">", y botón "Add user".
- S2: "Add user" relleno con Nora Vega, rol Athlete, teléfono vacío con el texto de ayuda "e.g. 600 000 000". El rol son cuatro botones en dos filas, no un desplegable. Abajo "Cancel" y "Create user", sin otro "Cancel" arriba.
- S3: "< Back to users", "Dani Ruiz", First name, Last name, Email, Mobile phone y Role como filas de solo lectura, y "Edit" y "Delete".
- S4: "Edit user" con los datos de Dani Ruiz; "Cancel" y "Save changes".
- S5: pantalla completa con "Delete Dani Ruiz?", debajo "dani@example.com · Athlete", "This cannot be undone.", "Cancel" y "Delete user".
- S6: S1 con Nora Vega añadida, "7 users" y un banner gris "User created".
- E1: S1 con "Staff" marcado, sin resultados: "No users with this role" y "Show all".
- E2: "Users", "We could not load the users." y "Try again".
- E3 a E7: variantes de S2, una por error, con el texto de la historia y el resto de campos con los valores de S2. E3: First name vacío. E4: email "not-an-email". E5: email "dani@example.com". E6: teléfono "abc". E7: ningún rol marcado.
- E8: S2 con todos los datos, banner "We could not save the user. Your data is safe." y "Try again" en lugar de "Create user".
- E9: S5 con banner "We could not delete the user.", "Cancel" y "Try again".
- E10: detalle de Alex Example con "Delete" desactivado y, debajo de los botones, "You cannot delete your own account" completo, en gris (es una explicación, no un error).

DISPOSICIÓN
- Deja 300 px libres a la izquierda de la columna de S1.
- Fila principal: S1 a S6 de izquierda a derecha, con 400 px entre pantallas.
- Errores 600 px más abajo, en la columna de la pantalla donde ocurren: S1: E1 y E2 (en vertical); S2: E3 a E8 (en vertical); S3: E10; S5: E9. Un título corto sobre cada columna.
- Notas de diseño en gris, cursiva y entre corchetes, fuera de las pantallas: encima del título de S4 "[same validations and save error as S2: E3-E8]", en líneas de 220 px como máximo; debajo del título de S6 "[also shows "Changes saved" or "User deleted"]".

FLECHAS ("S1+340" significa: x del borde izquierdo de S1 más 340)
- Todos los puntos van en coordenadas de página: al punto de un control súmale la x y la y de su pantalla. Una flecha que sale de un botón o de una fila empieza en el borde de la pantalla A LA ALTURA de ese control, nunca por encima de la pantalla.
- "Add user", "Edit" y "Delete user" van a la altura de su botón; las de las filas de usuario, a la altura de su fila.
- Entre pantallas vecinas, rectas, por el hueco: S1 "Add user" → S2; S3 "Edit" → S4; S5 "Delete user" → S6.
- Hacia delante saltando pantallas, por debajo de la fila principal, cada una a una altura distinta y separadas al menos 80 px: S1 fila de Dani Ruiz → S3; S3 "Delete" → S5; S2 "Create user" → S6; S4 "Save changes" → S6.
- De vuelta, por encima de la fila principal, cada una a una altura distinta; salen del borde superior del origen y bajan hasta el borde superior del destino con la punta tocándolo: S2 "Cancel" de S2+250 a S1+340; S3 "Back to users" de S3+250 a S1+250; S4 "Cancel" de S4+250 a S3+340; S5 "Cancel" de S5+250 a S3+300.
- Rojas: S1 filtro → E1 (recta hacia abajo); S1 → E2 (sale del borde izquierdo de S1, baja por el hueco izquierdo y entra en el borde izquierdo de E2); S1 fila de Alex Example → E10; S2 "Create user" → E3 a E8 (una línea vertical común a la derecha de S2, con una rama y punta en cada pantalla); S5 → E9.
- Toda flecha empieza tocando su origen y termina con punta visible tocando su destino. Ninguna pasa por encima de una pantalla.

ANOTACIONES (una por flecha, a 24 px, negras para las flechas negras y rojas para las rojas, completas y junto a su flecha, sin tocar pantallas ni líneas; escribe SOLO el texto entre comillas simples)
- S1→S2: 'tap "Add user"'. S3→S4: 'tap "Edit"'. S5→S6: 'tap "Delete user" (confirm)'.
- S1→S3: 'tap Dani Ruiz row'. S3→S5: 'tap "Delete"'. S2→S6: 'tap "Create user" (valid data)'. S4→S6: 'tap "Save changes" (valid data)'.
- S2→S1 y S4→S3: 'tap "Cancel"' en cada una. S3→S1: 'tap "Back to users"'. S5→S3: 'tap "Cancel" (back to detail, user kept)'.
- S1→E1: 'filter returns no users for selected role'. S1→E2: 'users list fails to load' (debajo de E1 y encima de E2). S1→E10: 'tap own user row'. S5→E9: 'deleting fails (network/server error)'.
- Línea común de S2: 'tap "Create user"' en el origen; en cada rama, de E3 a E8: 'first or last name is empty', 'email is empty or invalid format', 'email already used by another user', 'mobile phone has invalid format', 'no role is selected', 'saving fails (network/server error)'.

ENTREGA
Guarda en stories/02-club-users-crud/2-wireframes/final/ el documento de diseño (con la extensión de la herramienta, por ejemplo .figcraft) y la imagen storyboard.png. Antes de terminar, mira la imagen exportada: ninguna flecha puede empezar o acabar en el vacío; deben verse las 16 pantallas, los títulos, todas las flechas y todas las anotaciones, sin texto cortado ni tapado. Para cada flecha de vuelta, escribe la x de la punta y el rango de x de la pantalla de destino.
```

Tested in a new session on: 07/12/2026 (first attempt). Result: las 16 pantallas, con los datos, los textos y los cambios de la v6. Diferencias: las flechas de las dos filas de usuario (a S3 y a E10) y la de "Edit" quedaron sueltas por encima de las pantallas, la anotación de "Cancel" salió con "(S2 y S4)" y el estilo cambia en detalles (anotaciones pequeñas y en gris, filas sin caja, banners arriba). Resultado en `prompt-test-1/`.

Nota: las pruebas guardaron el resultado en `prompt-test*/` para no pisar `final/`; es lo único que cambia respecto al prompt probado, además de que la herramienta ahora se indica en la línea `HERRAMIENTA` (antes decía "con FigCraft" en el texto) para que el prompt valga también con otra herramienta de diseño.

Second attempt: 08/12/2026. Result: no válido. FigCraft tenía abierto un storyboard anterior y el agente lo retocó y lo guardó como resultado, aunque dijo que no había abierto ninguna versión previa. Está en `prompt-test-2/`.

Third attempt: 08/12/2026. Result: válido, en `prompt-test/`. Storyboard dibujado desde cero, con las 16 pantallas, los mismos datos y textos, y todas las flechas conectadas. Diferencias con la v6: sin título general ni "Happy path"; anotaciones pequeñas; las líneas de "Delete" y "Create user" (datos válidos) salen como ramas de la flecha vecina en vez de su botón; "Delete" de S3 relleno en rojo; detalle del usuario en una tarjeta; E1 dice "0 users".

## Iterations

One line per change: what you changed, why, and the feedback that led to it. The full sessions are in `transcripts/`.

| Version | What I changed | Why / feedback (from whom) |
| --- | --- | --- |
| v1 | Primer prompt: storyboard móvil en baja fidelidad con las pantallas, los datos inventados y las flechas | Punto de partida, aplicando lo aprendido en la historia 01. Antes corregí la historia: E1 pedía "No users yet", que era imposible porque el dueño siempre está en la lista |
| v2 | Etiquetas encima de los campos, barra de estado, botones centrados, texto de E10 completo, quitados textos que no estaban en la historia y el "Cancel" duplicado; flechas rehechas | Revisión con asistente de IA: los campos tapaban las etiquetas, E10 salía cortado y las flechas se pisaban |
| v3 | Flecha de E2, flechas de vuelta que tocan sus pantallas, anotaciones sin cruces | Revisión con asistente de IA: faltaba la flecha de E2 y las de vuelta quedaban en el aire |
| v4 | Flechas de vuelta con coordenadas exactas. **Versión descartada**: la imagen salió sin flechas, títulos ni anotaciones | Revisión con asistente de IA: las flechas de vuelta seguían sin llegar. El documento tenía nodos en un formato que FigCraft no dibuja (parece que el agente los escribió a mano) y el agente no revisó la imagen |
| v5 | Mismos cambios en una sesión nueva, obligando a usar solo las herramientas de FigCraft y a revisar la imagen. Versión aceptada en ese momento | La v4 rota. Acepté la v5 tras la revisión con asistente de IA |
| v6 | Anotación de E3 "first or last name is empty", email y rol bajo el nombre en S5 y E9, y explicación de E10 en gris. **Versión aceptada** | Compañero de grupo (07/12/2026). Acepté estos tres puntos |
| v6 | (sin cambios) | Compañero de grupo: no acepté el buscador por texto (fuera de alcance), el estado con 0 usuarios (imposible, el dueño siempre está), la nota de invitación (fuera de alcance), quitar S6 (la define la historia) ni la nota del aviso temporal. Lo de desactivar "Delete" ya estaba hecho, y el rol sí estaba marcado en E3 |
| Prompt final | Alturas de las flechas en coordenadas de página, texto exacto de cada anotación, tamaño y color de las anotaciones | Primera prueba en sesión nueva (revisión con asistente de IA): tres flechas sueltas y una anotación con texto en español |
| Prompt final | Obligar a empezar en un documento nuevo y vacío | Segunda prueba (revisión con asistente de IA): el agente reutilizó el documento que ya estaba abierto |
