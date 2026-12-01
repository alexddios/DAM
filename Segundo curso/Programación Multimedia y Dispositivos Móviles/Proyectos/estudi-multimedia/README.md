# Estudio Multimedia

App de la UT3 con React Native y Expo SDK 58.

## Ejecución

```bash
npm install
npx expo start
```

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

## Microejercicio 2 · Laboratorio de formatos

### Conclusiones

> Pendiente de comprobar con las medidas propias (botón «Laboratorio de formatos»).

1. La resolución es el factor que más reduce el tamaño: pasar de 800 a 400 px de ancho deja la cuarta parte de los píxeles, y el archivo se reduce mucho.
2. A la misma resolución, JPEG 0.4 y WebP 0.6 pesan menos que JPEG 0.8. Las escalas de calidad de JPEG y WebP no son equivalentes, así que también hay que comparar el resultado visual.
