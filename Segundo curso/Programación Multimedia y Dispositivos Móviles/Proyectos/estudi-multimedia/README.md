# Estudi Multimedia

App móvil de la UT3 del módulo 0489 (Programación Multimedia y Dispositivos Móviles, CFGS DAM) hecha con **React Native y Expo SDK 58** (JavaScript). Integra imágenes, audio, vídeo y animaciones. El enunciado está en [`docs/UT3_practica_final.md`](docs/UT3_practica_final.md).

## Qué hace la app

| Código | Funcionalidad | Pantalla | Archivos |
|---|---|---|---|
| F1 · Imágenes | Elegir hasta 3 imágenes de la galería o hacer una foto, con permisos y una ficha con ancho, alto, megapíxeles y tipo | Imágenes | `imagenes.jsx`, `FichaImagen.jsx` |
| F2 · Procesamiento | Redimensionar a 800 px, recortar un cuadrado, rotar, espejo y convertir a JPEG, PNG y WebP, mostrando dimensiones y KB | Imágenes | `Laboratorio.jsx` |
| F3 · Audio | Grabar notas de voz con contador, listarlas y reproducirlas con Reproducir / Pausa | Audio | `DemoAudio.jsx` |
| F4 · Vídeo | Vídeo local, remoto y HLS con controles propios y gestión de errores | Vídeo | `DemoVideo.jsx` |
| F5 · Animaciones | Latido al grabar y entrada con fundido y escala de la imagen procesada | Audio e Imágenes | `DemoAudio.jsx`, `Laboratorio.jsx` |
| F6 · Calidad | Este README: entorno, pruebas y limitaciones | — | `README.md` |

`DemoAnimacion.jsx` (pantalla «Animación») es la demo 5 de las diapositivas: entrada animada y bucle.

## Ejecución

Requisitos: Node.js, `npm` y, para probar en el móvil, la app **Expo Go** (Android) o un emulador de Android Studio.

```bash
npm install
npx expo start
```

Después, escanea el QR con Expo Go, o pulsa `a` para abrir el emulador de Android o `w` para la versión web.

## Versiones y librerías

| Paquete | Versión | Para qué se usa |
|---|---|---|
| `expo` | ~58.0.26 (SDK 58) | Base del proyecto |
| `react-native` / `react` | 0.88.1 / 19.3.0 | Interfaz y `Animated` (animaciones) |
| `expo-router` | ~58.0.33 | Navegación: cada archivo de `src/app` es una pantalla |
| `expo-image-picker` | ~58.0.10 | Galería y cámara |
| `expo-image-manipulator` | ~58.0.16 | Redimensionar, recortar, girar y convertir imágenes |
| `expo-file-system` | ~58.0.14 | Leer el tamaño de los archivos |
| `expo-audio` | ~58.0.12 | Grabar y reproducir notas de voz |
| `expo-video` | ~58.0.14 | Reproducir vídeo local, remoto y HLS |
| `expo-asset` | ~58.0.21 | Cargar el vídeo local de `assets/` |

## Entorno de ejecución (Expo Go o development build)

- **Expo Go** es una app ya instalada que solo incluye los módulos nativos que trae de serie. Sirve para probar rápido escaneando el QR de `npx expo start`. Todas las librerías de este proyecto funcionan en Expo Go.
- Un **development build** es una app generada con los módulos de este proyecto (`npx expo run:android` o `eas build --profile development`). Hace falta si se añade una librería con código nativo que Expo Go no incluya, o para comprobar los permisos tal y como los pide la app instalada.
- **Justificación del entorno de cada prueba:** el móvil Android con Expo Go se usa para lo que depende del hardware (cámara, micrófono, permisos). El emulador de Android Studio sirve para repetir pruebas sin el móvil. El navegador (`npx expo start --web`) se usó para comprobar la versión web y destapó una limitación del vídeo (ver más abajo).
- No se ha probado en un development build ni en iOS.

## Permisos y justificación

| Permiso | Dónde se pide | Para qué | Si se deniega |
|---|---|---|---|
| Galería | Pantalla Imágenes, «Elegir de la galería» | Elegir hasta 3 fotos | Mensaje «Permiso denegado: sin acceso a la galería» |
| Cámara | Pantalla Imágenes, «Hacer una foto» | Hacer una foto | Mensaje «Permiso denegado: sin acceso a la cámara» |
| Micrófono | Pantalla Audio, al abrirla | Grabar notas de voz | Botón «Grabar» desactivado y texto que explica el motivo |

No se pide ningún otro permiso. Los vídeos remotos solo necesitan conexión a internet.

## Gestión de errores

| Situación | Qué hace la app |
|---|---|
| Permiso denegado | Mensaje en pantalla; en el audio, «Grabar» queda desactivado con una explicación |
| Fuente de vídeo inexistente o sin conexión | Estado `error`, mensaje «No se ha podido cargar el vídeo. Revisa tu conexión y pulsa Reintentar» y botón **Reintentar**, que vuelve a pedir la última fuente |
| Cargar otra fuente tras un error | Se recupera con solo pulsar `Local`, `Remoto` o `HLS` |
| Fallo al procesar, recortar o girar una imagen | Alerta con el motivo y los botones vuelven a activarse |
| Fallo al abrir la galería o la cámara | Alerta «Error de galería» o «Error de cámara» |
| Fallo al grabar o detener una nota | Alerta con el motivo |
| Cancelar la galería o la cámara | No es un error: se vacía la lista de imágenes |

Para provocar un error de vídeo basta pulsar el botón **Roto**, que apunta a una dirección que no existe.

## Estructura del proyecto

```
src/
├── app/                   # Pantallas (Expo Router: cada archivo es una ruta)
│   ├── _layout.jsx        # Navegación Stack
│   ├── index.jsx          # Inicio
│   ├── imagenes.jsx       # Galería, cámara y procesado
│   ├── audio.jsx          # Notas de voz
│   ├── video.jsx          # Reproductor de vídeo
│   └── animacion.jsx      # Animaciones
├── components/
│   ├── FichaImagen.jsx    # Imagen con sus datos
│   ├── Laboratorio.jsx    # Redimensionar, recortar y convertir
│   ├── DemoAudio.jsx      # Grabar y reproducir
│   ├── DemoVideo.jsx      # Vídeo local, remoto y HLS
│   └── DemoAnimacion.jsx  # Entrada animada y bucle
└── constants/
    └── colores.js         # Colores comunes
assets/                    # Iconos y vídeo local
docs/
└── UT3_practica_final.md  # Enunciado de la práctica
```

## Audio (F3)

Graba con `expo-audio` y muestra un contador mientras se graba. Cada grabación se añade a una lista con su duración y un botón Reproducir / Pausa. El botón Grabar se desactiva si falta el permiso del micrófono.

## Vídeo (F4)

Controles propios (`nativeControls={false}`): Reproducir / Pausa, −10 s y +10 s. Muestra estado, tiempo y duración. Si el vídeo ya había terminado, Reproducir lo reinicia desde el principio. Si la fuente falla, se ve un mensaje comprensible y un botón **Reintentar**.

## Animaciones (F5)

Las dos usan `Animated` de React Native.

| Animación | Dónde | Inicio | Final | Limpieza |
|---|---|---|---|---|
| Punto rojo que late | `DemoAudio.jsx` | Al empezar a grabar | Al detener la grabación (aviso por consola) | `bucle.stop()` al dejar de grabar o salir de la pantalla |
| Imagen procesada con fundido y escala (300 ms) | `Laboratorio.jsx` | Al aparecer un resultado nuevo | Aviso por consola «finalizada» o «interrumpida» | `fundido.stop()` si llega otra imagen o se sale de la pantalla |

La escala usa una **interpolación**: el mismo valor `aparicion` (de 0 a 1) controla la transparencia y, con `interpolate`, el tamaño (de 0.5 a 1).

## Laboratorio de formatos (F2)

El botón «Laboratorio de formatos» genera 9 versiones de la imagen: tres anchos (1600, 800 y 400 px) y, para cada uno, JPEG con calidad 0.8, JPEG con calidad 0.4 y WebP con calidad 0.6. Cada fila muestra formato, calidad, dimensiones y KB.

### Medidas

Imagen original vertical hecha con el móvil. Resultado del botón «Laboratorio de formatos»:

| Formato y calidad | Ancho | Dimensiones | Tamaño |
|---|---|---|---|
| JPEG 0.8 | 1600 px | 1600 × 2844 | 534 KB |
| JPEG 0.4 | 1600 px | 1600 × 2844 | 294 KB |
| WebP 0.6 | 1600 px | 1600 × 2844 | 222 KB |
| JPEG 0.8 | 800 px | 800 × 1422 | 209 KB |
| JPEG 0.4 | 800 px | 800 × 1422 | 115 KB |
| WebP 0.6 | 800 px | 800 × 1422 | 109 KB |
| JPEG 0.8 | 400 px | 400 × 711 | 75 KB |
| JPEG 0.4 | 400 px | 400 × 711 | 40 KB |
| WebP 0.6 | 400 px | 400 × 711 | 45 KB |

### Conclusiones

1. **La resolución es lo que más reduce el tamaño.** Pasar de 1600 a 800 px (la cuarta parte de los píxeles) baja JPEG 0.8 de 534 a 209 KB (queda el 39 %), y de 800 a 400 px baja de 209 a 75 KB (el 36 %). No llega al 25 % porque el archivo no es exactamente proporcional a los píxeles.
2. **Bajar la calidad de JPEG de 0.8 a 0.4 ahorra casi la mitad** a cualquier resolución: 534 a 294 KB (−45 %), 209 a 115 KB (−45 %) y 75 a 40 KB (−47 %), a costa de más pérdida visible.
3. **WebP 0.6 es el más pequeño a 1600 y 800 px.** Pesa un 58 % menos que JPEG 0.8 a 1600 px (222 frente a 534 KB) y un 48 % menos a 800 px (109 frente a 209 KB). Frente a JPEG 0.4 la ventaja es del 24 % a 1600 px y solo del 5 % a 800 px. A 400 px ocurre lo contrario: JPEG 0.4 (40 KB) pesa menos que WebP 0.6 (45 KB).
4. **Las escalas de calidad de JPEG y WebP no son equivalentes**, así que el tamaño no basta para elegir: hay que comparar también el resultado visual.

### Formato elegido

Para fotos que se van a mostrar en el móvil a unos 800 px de ancho, la mejor opción es **WebP con calidad 0.6**: a 800 px pesa 109 KB frente a los 209 KB de JPEG 0.8, y el aprovechamiento es mayor cuanto más grande es la imagen. **JPEG** sigue siendo preferible cuando se necesita máxima compatibilidad con otros programas o a resoluciones muy pequeñas, donde WebP deja de ahorrar.

## Recursos y fuentes

| Recurso | Origen y licencia |
|---|---|
| `assets/video.mp4` | Generado con ffmpeg (patrón de prueba y un tono); sin derechos de terceros |
| Vídeo remoto | `media.w3.org`, tráiler de *Sintel* (Blender Foundation, CC BY 3.0) |
| Vídeo HLS | Emisión de prueba de `test-streams.mux.dev` |
| Iconos de `assets/` | Plantilla de Expo (`create-expo-app`) |
| Librerías | Expo y React Native, licencia MIT |

Las imágenes y las notas de voz las aporta el usuario; no se incluyen en el repositorio.

## Historial de trabajo

El trabajo se hizo por sesiones (S1 a S5), con una rama por microejercicio y commits pequeños que se juntaron en `main`:

| Sesión | Contenido |
|---|---|
| S1 | Galería, cámara, permisos y ficha de la imagen |
| S2 | Procesar y convertir imágenes, laboratorio de formatos |
| S3 | Grabar y reproducir notas de voz |
| S4 | Vídeo local, remoto y HLS con controles propios y animaciones |
| S5 | README, pruebas y limitaciones |

## Pruebas

Dispositivo: móvil Android con Expo Go. Emulador: Android Studio (Medium Phone, Android 17) con Expo Go. Navegador: `npx expo start --web`. Los resultados los ha comprobado el autor.

| Caso | Emulador | Dispositivo | Resultado |
|---|---|---|---|
| Elegir imágenes de la galería (hasta 3) | Correcto| Android | Correcto: se muestran con su ficha |
| Hacer una foto | Correcto | Android | Correcto |
| Permiso de galería o cámara denegado | Correcto | Android | Correcto: mensaje «Permiso denegado…» |
| Redimensionar a 800 px en JPEG, WebP y PNG | Correcto | Android | Correcto: muestra formato, dimensiones y KB |
| Recortar, rotar y espejo | Correcto | Android | Correcto |
| Laboratorio de formatos | Correcto | Android | Correcto: tabla de 9 filas |
| Grabar notas de voz y reproducirlas | Correcto | Android | Correcto: lista con Reproducir / Pausa en cada nota |
| Permiso de micrófono denegado | Correcto | Android | Correcto: «Grabar» desactivado y texto que explica el motivo |
| Vídeo local, remoto y HLS | Correcto | Android | Correcto |
| Reproducir / Pausa | Correcto | Android | Correcto |
| −10 s y +10 s | Correcto: desde 40 s, −10 lleva a ~30 s | Android | Correcto; antes del segundo 10, −10 vuelve al 0 |
| Reproducir con el vídeo terminado | Correcto: un toque lo reinicia (antes hacían falta dos; corregido en `reproducirOPausar`) | Android | Correcto |
| Fuente rota (botón «Roto») | Estado `error`, mensaje y botón «Reintentar» visibles | Android | Estado `error` y mensaje en rojo, sin alerta; la app no se cierra |
| Pulsar «Reintentar» tras el error | Correcto | Android | Correcto |
| Cargar «Local» después del error | Se recupera y reproduce | Android | Se recupera y reproduce |
| Cambiar de fuente mientras reproduce | Correcto| Android | Carga bien y empieza a reproducirse sola |
| Cambiar de fuente mientras reproduce | Navegador | — | Falla: se queda en el primer fotograma, el botón sigue en «Pausa» y la duración sale `NaN`. Ver limitaciones |
| Latido al grabar y aviso al detener | Correcto | Android | Correcto: aviso por consola al pulsar Detener |
| Fundido y escala de la imagen procesada | Correcto | Android | Correcto |

## Limitaciones conocidas

- **Navegador:** al cambiar de vídeo mientras se reproduce, `expo-video` carga la fuente dos veces y el navegador interrumpe la reproducción (`AbortError: The play() request was interrupted by a new load request`). La causa se ha deducido leyendo el código de `expo-video` para web (`VideoPlayer.web.tsx` y `VideoView.web.tsx`). En Android no ocurre. Solución provisional: recargar la página.
- **HLS en la web:** puede no reproducirse en algunos navegadores.
- **Vídeos remotos:** dependen de que los servidores de `media.w3.org` y `test-streams.mux.dev` estén disponibles.
- **Sin development build ni iOS:** no se han comprobado los textos de permisos en una app instalada ni en iOS. En `app.json` solo están configurados los plugins `expo-audio`, `expo-asset`, `expo-video` y `expo-router`; para una app instalada habría que revisar los textos de permisos de cámara y galería.
- **Estado entre pantallas:** al volver al inicio se pierden las imágenes elegidas y la lista de notas, porque cada pantalla guarda su propio estado.
- **Medidas de la web:** en el navegador el tamaño de los archivos se lee con `fetch`, porque `File` de `expo-file-system` no funciona allí.
