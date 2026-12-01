import { useState } from 'react';
import { Alert, Button, StyleSheet, Text, View } from 'react-native';
// Librería de los apuntes para reproducir vídeo
import { useVideoPlayer, VideoView } from 'expo-video';
// Sirven para escuchar los eventos del reproductor
import { useEvent, useEventListener } from 'expo';
import { colores } from '../constants/colores';

// Las tres fuentes que pide la práctica (F4)
const VIDEO_LOCAL = require('../../assets/video.mp4'); // archivo de la app
const VIDEO_REMOTO = 'https://media.w3.org/2010/05/sintel/trailer.mp4';
const VIDEO_HLS = 'https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8'; // streaming
const VIDEO_ROTO = 'https://example.invalid/no-existe.mp4'; // para probar errores

export default function DemoVideo() {
  const [tiempo, setTiempo] = useState(0);   // segundo actual
  const [finales, setFinales] = useState(0); // veces que ha llegado al final
  const [fuenteActual,setFuenteActual] = useState(VIDEO_LOCAL);

  // Demo 4: crear el reproductor
  const player = useVideoPlayer(VIDEO_LOCAL, (p) => {
    p.timeUpdateEventInterval = 0.5; // avisa del tiempo cada medio segundo
  });

  // useEvent guarda el último dato de un evento y repinta la pantalla
  const { isPlaying } = useEvent(player, 'playingChange', { isPlaying: player.playing });
  const { status, error } = useEvent(player, 'statusChange', { status: player.status });

  // useEventListener ejecuta una función cada vez que ocurre el evento
  useEventListener(player, 'timeUpdate', (e) => setTiempo(e.currentTime));
  useEventListener(player, 'playToEnd', () => setFinales((n) => n + 1));

  // Cambiar de vídeo sin crear otro reproductor
  async function cambiarFuente(fuente) {
    setFuenteActual(fuente);
    try {
      await player.replaceAsync(fuente);
      setTiempo(0);
    } catch (e) {
      Alert.alert('No se puede cargar el vídeo', e.message);
    }
  }
  function reproducirOPausar(){
    if(isPlaying){
      player.pause();
    }else {
      // Si el vídeo ya había llegado al final, volver al principio (no lo hace solo)
      if (player.duration > 0 && player.currentTime >= player.duration - 0.1) {
        player.currentTime = 0;
      }
      player.play();
    }
  }

  return (
    <View style={styles.video}>
      <VideoView player={player} nativeControls={false} contentFit="contain" style={styles.pantalla} />

      <Button title={isPlaying ? 'Pausa':'Reproducir'} onPress={reproducirOPausar}></Button>

      <View style={styles.fila}>
        <Button title="-10" onPress={()=>player.seekBy(-10)}/>
        <Button title="+10" onPress={() => player.seekBy(10)}/>
      </View>
      {/* Los tres botones en una fila para ahorrar espacio */}
      <View style={styles.fila}>
        <Button title="Local" onPress={() => cambiarFuente(VIDEO_LOCAL)} />
        <Button title="Remoto" onPress={() => cambiarFuente(VIDEO_REMOTO)} />
        <Button title="HLS" onPress={() => cambiarFuente(VIDEO_HLS)} />
        <Button title="Roto" onPress={() => cambiarFuente(VIDEO_ROTO)}/>
      </View>

      {/* status puede ser: idle, loading, readyToPlay o error */}
      <Text style={styles.texto}>
        Estado: {status} · {isPlaying ? 'Reproduciendo' : 'Parado'}
      </Text>
      <Text style={styles.texto}>
        Tiempo: {tiempo.toFixed(1)} / {player.duration.toFixed(1)} s · Veces terminado: {finales}
      </Text>


      {status === 'error' && (
          <View>
            <Text style={styles.error}>No se ha podido cargar el vídeo. Revisa tu conexión y pulsa Reintentar.</Text>
            <Button title="Reintentar" onPress={() => cambiarFuente(fuenteActual)} />
          </View>
      )}
    </View>
  );
}

const styles = StyleSheet.create({
  video: {
    width: '100%',
    maxWidth: 400,       // en la web o en tablet no crece más
    alignSelf: 'center', // centrado
    gap: 12,
  },
  pantalla: {
    width: '100%',
    aspectRatio: 16 / 9,
  },
  fila: {
    flexDirection: 'row',
    justifyContent: 'center',
    gap: 8,
  },
  texto: {
    textAlign: 'center',
    color: colores.textoSuave,
  },
  error: {
    textAlign: 'center',
    color: colores.peligro,
  },
});
