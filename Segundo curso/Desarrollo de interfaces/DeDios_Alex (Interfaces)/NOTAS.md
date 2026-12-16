# Notas de trabajo (DeDios_Alex)

Actualizado: 2026-11-25

## Qué es
Práctica "AI Workflow": historia -> wireframes (FigCraft) -> componentes React/React Native.
Toolchain B: OpenCode 2 + FigCraft (Addendum_B_FigCraft.pdf). Entrega: DeDios_Alex.zip con la carpeta + DeDios_Alex_Report.pdf (plantilla: Report_Template.odt). Sin node_modules/, build ni .git.

## Decisiones
- Historia 01 (`stories/01-club-owner-first-login`) = SOLO PRUEBA con el profesor.
- Historia 02 (`stories/02-club-users-crud`) = la buena. Decidida el 2026-12-06: CRUD de usuarios con roles (athlete, coach, staff, admin). `1-story.md` aceptado. Pendiente: avisar al profesor del titulo "Club owner manages users" antes del paso 2.
- Plataforma de los wireframes: movil (390x844), baja fidelidad, sin DESIGN.md.
- Prompts en espanol; textos de pantalla en ingles, tal cual la historia.
- Reglas inventadas en la historia 01: contrasena min. 8 + mayuscula + numero; logo max. 2 MB.

## Estado historia 01
- [x] 1-story.md completado (E2-E12 y criterios 3-11)
- [x] Paso 2 v1: 18 PNG (S1-S6, E1-E12) en `2-wireframes/iterations/v1/`
- [x] Sesion exportada en `2-wireframes/transcripts/session-f26ec825-....md`
- [ ] Revisar v1 contra la historia y pedir cambios (v2)
- [ ] Rellenar `2-wireframes/prompt.md` (agente/modelo, plataforma, prompt final, tabla de iteraciones)
- [ ] Probar el prompt final en sesion nueva
- [ ] Guardar `final/storyboard.figcraft` + PNG por ID (y storyboard.png)
- [ ] Paso 3 (componentes): completar Stack y "Pages and components" en AGENTS.md antes

## Como arrancar
```
cd ~/Proyectos/DeDios_Alex
figcraft --control 7979 --automation-read-root "$PWD" --automation-write-root "$PWD"
opencode        # el MCP ya esta en opencode.json
```
En OpenCode: Tab = Plan/Build; al terminar cada paso `/export` (Markdown) y mover session-*.md a transcripts/.
No compartir documentos desde FigCraft (se suben a un servidor publico).

## Pendiente de otros
- `~/Descargas/SportClub_UserStories.drawio` no es del kit; origen desconocido.
