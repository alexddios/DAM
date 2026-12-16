# Step 2, wireframes: final prompt

- Agent and model: OpenCode 2 with Big Pickle (OpenCode free model) and FigCraft (MCP)
- Platform: mobile (390x844)
- Canvas link or design file: `final/storyboard.figcraft` (image: `final/storyboard.png`)

## Final prompt

The single prompt that, sent in a **new session**, produces the accepted result. Paste it exactly as you sent it, and try it in a new session before you deliver.

```text
HERRAMIENTA: FigCraft. (Con otra herramienta de diseño, cambia solo esta línea por su nombre: el resto del prompt no depende de ella.)
Lee stories/01-club-owner-first-login/1-story.md (es la fuente de verdad) y dibuja el storyboard completo de la historia, para móvil (frames de 390x844), en baja fidelidad. Empieza de cero: no copies versiones anteriores de la carpeta 2-wireframes/ y no uses DESIGN.md.

ESTILO
- Blanco, negro y grises. Solo dos colores más: rojo para los errores y las flechas de error, y verde para el tick de S6.
- Textos de pantalla en inglés, exactamente como en la historia. Datos inventados: Alex, Example, Example Club, Madrid, Calle Principal 1, 28001, alex@example.com.
- Todas las pantallas llevan la misma barra de estado (9:41, cobertura y batería). Márgenes laterales de 24 px y campos de 48 px de alto.
- Cada campo tiene su etiqueta visible, con "(required)" si es obligatorio, "(optional)" si es opcional y "(read-only)" en el email de S3. Sin leyenda al pie.
- En S3, S4, S5 y sus variantes, "Step X of 3" va alineado a la derecha, en la misma línea que el título.
- Las notas de diseño van en gris claro, cursiva y entre corchetes.
- Botones de 44 px de alto en S3, S4, S5 y E4-E12: el principal de y=788 a y=832; "Back", donde lo haya, encima, de y=736 a y=780.
- El mensaje de error va en rojo, 4 px debajo de su campo. El hueco hasta la etiqueta siguiente es de 28 px en S4, E6 y E7, y de 16 px en S5 y E8-E12.

PANTALLAS
- S1: correo con barra "< Inbox" y "Search", avatar "CM", remitente "Club Manager", hora 09:41, asunto "Welcome to Club Manager", "Hello Alex,", "Use the one-time link below to set up your club and start using Club Manager.", "This link is valid for 24 hours and can be used only once." y botón "Log in to Club Manager".
- S2: solo un spinner centrado y "Checking your link…". El spinner es un anillo gris claro sin relleno y, encima de su trazo, un arco negro abierto de 90 grados con extremos redondeados. Sin líneas hacia el centro: no es un sector ni un gráfico de tarta.
- S3: título "Create your password", "Step 1 of 3" y barra de progreso de tres tramos. Primer campo: etiqueta "Email (read-only)" y debajo una caja gris de 48 px de alto y todo el ancho (342 px) con alex@example.com escrito dentro. Después "Password", recuadro "Password rules:" (min. 8 characters, one uppercase letter, one number, en minúsculas tal cual) y "Repeat password". Los dos campos de contraseña tienen un icono de ojo y texto de ayuda ("Enter password" y "Repeat password"). Botón "Continue".
- S4: "Your profile", "Step 2 of 3". First name relleno con "Alex", Last name relleno con "Example" y Mobile phone (optional), que está vacío con el texto de ayuda "Add phone number" (también en E6). "Back" y "Continue".
- S5: "Your club", "Step 3 of 3". Todos los campos van rellenos: Club name "Example Club", City "Madrid", Address "Calle Principal 1", Postal code "28001" y Club contact email "alex@example.com". Después, Logo (optional): un campo de 48 px como los demás, con una flecha hacia arriba (una línea vertical y dos diagonales en la punta, de unos 20 px, centrada en vertical dentro del campo) y a su derecha "Choose file". Esta flecha se repite en E8-E12 y debe verse entera. "Back" y "Finish setup".
- S6: cabecera "Club Manager", tick verde, "Your club is ready", "Club setup complete", tarjeta con "Example Club" y "Madrid - 28001", y un solo botón "Add your first users".
- E1 y E2: círculo negro con una X negra, título en rojo ("This link has expired" / "This link has already been used"), "Request a new link to continue." y un único botón "Send me a new link".
- E3: círculo negro con una X negra, "This link is not valid" en rojo, "Enter the email address for your club.", campo Email, botón "Send me a new link", nota [asks for the email address first] y enlace "contact support". El orden de arriba abajo es campo, botón, nota y enlace: el botón va en la parte media de la pantalla, no pegado al borde inferior, y "contact support" queda debajo de él.
- E1b, E2b y E3b: icono de sobre y "We have sent a new link to m****@example.com", sin botón.
- E4: S3 con "short" en los dos campos, "Does not meet the password rules", reglas en rojo marcadas [unmet], "Continue" desactivado y, encima, [disabled until the password is valid].
- E5: S3 con "Example123" y "example123", recuadro de reglas, "Passwords do not match", "Continue" desactivado y, encima, [retype the password to continue].
- E6: S4 con First name vacío y "This field is required"; Last name sigue con "Example". E7: S4 con First name "Alex", Last name "Example", "abc" en el teléfono y "Enter a valid phone number". En ambas, "Continue" activo.
- En las variantes de S3, S4 y S5, todo campo que no se describa como vacío o erróneo conserva el valor de la pantalla original.
- E8: S5 con Club name, City, Address y Postal code vacíos, cada uno con "This field is required"; el email sigue relleno.
- E9: S5 con "ABCDE" y "Enter a valid postal code". E10: S5 con "not-an-email" y "Enter a valid email address". E11: S5 con "The logo must be an image smaller than 2 MB"; el campo Logo sigue mostrando "Choose file" y entre el error y "Back" quedan al menos 16 px.
- E8-E11 tienen "Back" y "Finish setup" activo.
- E12: S5 con todos los datos, Logo "logo.png", banner "We could not save your club. Your data is safe." bajo la barra de progreso (16 px de separación arriba y abajo), "Back" y "Try again".
- Nada se corta ni se solapa; comprueba especialmente E8 y E12.

STORYBOARD
- Fila superior: S1 a S6 de izquierda a derecha, con al menos 200 px entre pantallas.
- Debajo, cada error en la columna de la pantalla donde ocurre: S2: E1, E2, E3 (con E1b, E2b y E3b al lado); S3: E4, E5; S4: E6, E7; S5: E8, E9, E10, E11, E12. Un título sobre el camino principal y sobre cada columna.
- Flechas negras: S1 "Log in to Club Manager" → S2 → S3; S3 "Continue" → S4; S4 "Continue" → S5; S5 "Finish setup" → S6; S4 "Back" → S3; S5 "Back" → S4; "Send me a new link" de E1, E2 y E3 → E1b, E2b y E3b; E12 "Try again" → S6.
- Flechas rojas: S2 → E1, E2, E3; S3 "Password" → E4; S3 "Repeat password" → E5; S4 "Continue" → E6, E7; S5 "Finish setup" → E8, E9, E10, E12; S5 "Logo" → E11.
- Las flechas rojas de E4 y E5 salen del borde derecho de S3 a la altura del campo "Password" y del campo "Repeat password" respectivamente, nunca desde "Continue".
- Cada flecha sale del control indicado (o de su borde de pantalla más cercano) y lleva una anotación corta en inglés que dice cuándo ocurre. Cada anotación va pegada a su propia flecha y, en los errores, justo encima de la pantalla de destino o a su lado, nunca encima de otra pantalla ni cruzada por una línea (las de E4 y E5 van junto a E4 y E5, no junto a E1b y E2b). S3 → S4: "When the password is valid and both match". E12 → S6: "When Try again saves successfully".
- Notas: junto a "contact support", [opens contact support, not designed in this story]; junto al camino principal, [onboarding cannot be skipped: until S5 is finished, any page returns to the current step].
- Las flechas no pasan por encima de pantallas ni textos, tampoco de los títulos de columna: haz los títulos cortos y deja hueco para las flechas. Títulos y anotaciones de al menos 24 px.

ENTREGA
Guarda en stories/01-club-owner-first-login/2-wireframes/final/ el documento de diseño (con la extensión de la herramienta, por ejemplo .figcraft) y la imagen storyboard.png. Revisa la imagen y cada pantalla ampliada: deben estar las 21 pantallas y todas las flechas, la flecha del campo Logo debe verse entera, el spinner no debe parecer un sector y ningún texto debe quedar tapado, ningún campo relleno debe haber quedado vacío y cada anotación debe estar junto a su flecha.
```

Tested in a new session on: 05/12/2026 (third attempt). Result: 21 pantallas, datos y flujos como la versión aceptada. Diferencias: "Back" añadido en E4 y E5, campos de contraseña sin borde en S3, E4 y E5, banner de E12 en gris y detalles menores en E3. Las dos primeras pruebas fallaron (icono y flechas mal; campos vacíos) y llevaron a precisar el prompt.

Nota: las pruebas guardaron el resultado en `prompt-test*/` para no pisar `final/`; es lo único que cambia respecto al prompt probado, además de que la herramienta ahora se indica en la línea `HERRAMIENTA` (antes decía "con FigCraft" en el texto) para que el prompt valga también con otra herramienta de diseño.

## Iterations

One line per change: what you changed, why, and the feedback that led to it. The full sessions are in `transcripts/`.

| Version | What I changed | Why / feedback (from whom) |
| --- | --- | --- |
| v1 | Primer prompt: storyboard móvil en baja fidelidad a partir de la historia | Punto de partida |
| v2 | Más separación entre campos y errores en rojo | Mío: los errores quedaban pegados al campo siguiente y no destacaban |
| v2 | Icono de ojo en las contraseñas y tick verde en S6 | Mío: poder ver la contraseña y marcar mejor el éxito |
| v2 | E12 rehecha, botón duplicado de E1/E2 quitado, confirmaciones E1b-E3b, S2 sin texto de más, icono de subida en Logo | Revisión con asistente de IA contra la historia, aceptada por mí |
| v3 | "Back" en E6-E11, botón principal activo en E6-E11, separación y barra de estado uniformes | Revisión con asistente de IA: faltaba "Back" y había diferencias entre pantallas |
| v4 | Spinner en S2 | Mío: el círculo cerrado no parecía una carga |
| v4 | Email en E8, logo.png en E12, separación en E9/E10, botones iguales, leyenda "(required)" quitada | Revisión con asistente de IA: datos perdidos e incoherencias |
| v4 | (sin cambios) | Compañero de grupo: "lo ve todo bien" (enviada el 02/12/2026, respuesta el 03/12/2026) |
| v5 | Storyboard con flechas (rojas para errores) y anotaciones | Revisión contra el enunciado: las flechas se habían perdido desde la v2 |
| v5 | Dos anotaciones precisadas (S3→S4 y E12→S6) | Revisión con asistente de IA: la historia exige que las contraseñas coincidan y que el guardado funcione |
