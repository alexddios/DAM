# Estudio Multimedia

App de la UT3 con React Native y Expo SDK 58.

## Ejecución

```bash
npm install
npx expo start
```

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

- **Expo Go** es una app ya instalada que solo incluye los módulos nativos que trae de serie. Sirve para probar rápido escaneando el QR de `npx expo start`.
- Un **development build** es una app generada con los módulos de este proyecto (`npx expo run:android` o `eas build --profile development`). Hace falta si se añade una librería con código nativo que Expo Go no incluya, o para comprobar los permisos tal y como los pide la app instalada.
- Las pruebas de este proyecto se han hecho con **Expo Go en un móvil Android** y con el **navegador** (`npx expo start --web`). No se ha probado en un development build ni en iOS.

## Permisos y justificación

| Permiso | Dónde se pide | Para qué | Si se deniega |
|---|---|---|---|
| Galería | Pantalla Imágenes, «Elegir de la galería» | Elegir hasta 3 fotos | Mensaje «Permiso denegado: sin acceso a la galería» |
| Cámara | Pantalla Imágenes, «Hacer una foto» | Hacer una foto | Mensaje «Permiso denegado: sin acceso a la cámara» |
| Micrófono | Pantalla Audio, al abrirla | Grabar notas de voz | Botón «Grabar» desactivado y texto que explica el motivo |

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
docs/
└── UT3_practica_final.md  # Enunciado de la práctica
```

## Recursos y fuentes

| Recurso | Origen |
|---|---|
| `assets/video.mp4` | Generado con ffmpeg (patrón de prueba y un tono) |
| Vídeo remoto | `media.w3.org`, tráiler de *Sintel* (Blender Foundation, CC BY 3.0) |
| Vídeo HLS | Emisión de prueba de `test-streams.mux.dev` |

## Animaciones (F5)

Las dos usan `Animated` de React Native.

| Animación | Dónde | Inicio | Final | Limpieza |
|---|---|---|---|---|
| Punto rojo que late | `DemoAudio.jsx` | Al empezar a grabar | Al detener la grabación (aviso por consola) | `bucle.stop()` al dejar de grabar o salir de la pantalla |
| Imagen procesada con fundido y escala (300 ms) | `Laboratorio.jsx` | Al aparecer un resultado nuevo | Aviso por consola «finalizada» o «interrumpida» | `fundido.stop()` si llega otra imagen o se sale de la pantalla |

La escala usa una **interpolación**: el mismo valor `aparicion` (de 0 a 1) controla la transparencia y, con `interpolate`, el tamaño (de 0.5 a 1). `DemoAnimacion.jsx` es la demo 5 de las diapositivas (entrada animada y bucle).

## Vídeo (F4)

Controles propios (`nativeControls={false}`): Reproducir / Pausa, −10 s y +10 s. Muestra estado, tiempo y duración. Si la fuente falla (botón «Roto», que apunta a una dirección que no existe), se ve un mensaje comprensible y un botón **Reintentar** que vuelve a cargar la última fuente pedida.

## Microejercicio 2 · Laboratorio de formatos

### Conclusiones

> Pendiente de comprobar con las medidas propias (botón «Laboratorio de formatos»).

1. La resolución es el factor que más reduce el tamaño: pasar de 800 a 400 px de ancho deja la cuarta parte de los píxeles, y el archivo se reduce mucho.
2. A la misma resolución, JPEG 0.4 y WebP 0.6 pesan menos que JPEG 0.8. Las escalas de calidad de JPEG y WebP no son equivalentes, así que también hay que comparar el resultado visual.

## Pruebas

> Solo están rellenadas las pruebas confirmadas. Las celdas «Sin probar» o «Por confirmar» hay que completarlas con las pruebas propias antes de entregar.

| Caso | Emulador | Dispositivo | Resultado |
|---|---|---|---|
| Fuente rota (botón «Roto») | Android Studio (Medium Phone, Android 17), Expo Go: estado `error`, mensaje y botón «Reintentar» visibles | Android, Expo Go | Estado `error` y mensaje en rojo, sin alerta; la app no se cierra |
| Cargar «Local» después del error | Sin probar | Android, Expo Go | Se recupera y reproduce |
| Cambiar de fuente mientras reproduce | Sin probar | Android, Expo Go | Carga bien y empieza a reproducirse sola |
| Cambiar de fuente mientras reproduce | Navegador | — | Falla: se queda en el primer fotograma, el botón sigue en «Pausa» y la duración sale `NaN`. Ver limitaciones |
| −10 s y +10 s | Emulador: −10 desde 40 s lleva a ~30 s; +10 salta hacia delante | Sin probar | Funcionan |
| −10 s antes del segundo 10 | Por confirmar | Por confirmar | Vuelve al segundo 0 |
| Pulsar «Reintentar» tras el error | Sin probar | Sin probar | Por confirmar |
| Latido al grabar | Sin probar | Por confirmar | Aviso por consola al pulsar Detener |
| Fundido de la imagen procesada | Sin probar | Sin probar | Por confirmar |
| Permiso de micrófono denegado | Sin probar | Sin probar | Por confirmar |
| Permiso de galería o cámara denegado | Sin probar | Sin probar | Por confirmar |

## Limitaciones conocidas

- **Navegador:** al cambiar de vídeo mientras se reproduce, `expo-video` carga la fuente dos veces y el navegador interrumpe la reproducción (`AbortError: The play() request was interrupted by a new load request`). La causa se ha deducido leyendo el código de `expo-video` para web (`VideoPlayer.web.tsx` y `VideoView.web.tsx`). En Android no ocurre. Solución provisional: recargar la página.
- **Reproducir al terminar el vídeo (emulador):** con el vídeo ya acabado, el primer toque en «Reproducir» no lo arrancó y hizo falta un segundo toque. Observado una vez en el emulador; sin confirmar en el móvil.
- **HLS en la web:** puede no reproducirse en algunos navegadores.
- **Vídeos remotos:** dependen de que los servidores de `media.w3.org` y `test-streams.mux.dev` estén disponibles.
- **Sin development build:** no se han comprobado los textos de permisos en una app instalada ni en iOS.
- **Estado entre pantallas:** al volver al inicio se pierden las imágenes elegidas y la lista de notas, porque cada pantalla guarda su propio estado.
