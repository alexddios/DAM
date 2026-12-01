// useEffect ejecuta código solo cuando aparece el componente
import {useEffect, useRef, useState} from 'react';
import {Alert, Animated, Button, StyleSheet, Text, View} from 'react-native';
// Librería de los apuntes para grabar y reproducir audio
import {
  RecordingPresets,
  requestRecordingPermissionsAsync,
  setAudioModeAsync,
  useAudioPlayer,
  useAudioPlayerStatus,
  useAudioRecorder,
  useAudioRecorderState,
} from 'expo-audio';
import { colores } from '../constants/colores';

export default function DemoAudio() {
  // Demo 3a: la grabadora y su estado (isRecording, durationMillis)
  const grabadora = useAudioRecorder(RecordingPresets.HIGH_QUALITY);
  const estadoGrabadora = useAudioRecorderState(grabadora);
  const escala = useRef(new Animated.Value(1)).current;


  const [uriGrabacion, setUriGrabacion] = useState(null); // dónde está el audio
  // Microejercicio 3
  const [listaNotas,setListaNotas] = useState([]);          // notas grabadas: { uri, duracion }
  const [uriNotaPuesta,setUriNotaPuesta] = useState(null);  // nota cargada en el reproductor
  const [sinPermiso,setSinPermiso] = useState(true);        // true hasta tener permiso

  // Demo 3b: el reproductor de esa grabación y su estado
  const reproductor = useAudioPlayer(uriGrabacion);
  const estado = useAudioPlayerStatus(reproductor);

  // Al aparecer el componente: pedir permiso y preparar el audio
  useEffect(() => {
    async function pedirPermiso() {
      const permiso = await requestRecordingPermissionsAsync();
      if (!permiso.granted) {
        Alert.alert('Sin micrófono no se puede grabar');
        setSinPermiso(true);
        return;
      }
      setSinPermiso(false);
      await setAudioModeAsync({ playsInSilentMode: true, allowsRecording: true });
    }
    pedirPermiso();
  }, []); // [] = solo una vez

  // Demo 3a · Grabar (CA b, e)
  async function iniciar() {
    try {
      await grabadora.prepareToRecordAsync(); // 1. preparar
      grabadora.record();                     // 2. grabar
    } catch (error) {
      Alert.alert('No se puede grabar', error.message);
    }
  }

  async function detener() {
    try {
      // La duración se lee antes de parar, para no perder el contador
      const duracion = estadoGrabadora.durationMillis;
      await grabadora.stop();          // 3. parar
      setUriGrabacion(grabadora.uri);  // 4. guardar dónde ha quedado
      setUriNotaPuesta(grabadora.uri); // la grabación nueva queda como nota puesta
      // "...listaNotas" copia las notas anteriores y añade la nueva al final
      setListaNotas([...listaNotas,{uri: grabadora.uri,duracion: duracion}]);
    } catch (error) {
      Alert.alert('No se puede detener', error.message);
    }
  }

  // Demo 3b · Reproducir (CA e, g)
  function reproducir() {
    // Si ya había llegado al final, volver al principio (no lo hace solo)
    if (estado.didJustFinish || estado.currentTime >= estado.duration) {
      reproductor.seekTo(0);
    }
    reproductor.play();
  }

  // Microejercicio 3 · Reproducir o pausar una nota de la lista
  function reproducirNota(nota) {
    // Caso 1: es la nota puesta Y está sonando
    if (nota.uri === uriNotaPuesta && estado.playing) {
      reproductor.pause();
      return;
    }

    // Caso 2: es la nota puesta (si llegas aquí, está parada)
    if (nota.uri === uriNotaPuesta) {
      reproducir();
      return;
    }

    // Caso 3: es otra nota
    reproductor.replace(nota.uri);
    reproducir();
    setUriNotaPuesta(nota.uri);
  }
  useEffect(() => {
    if (!estadoGrabadora.isRecording){
      return;
    }
    const bucle = Animated.loop(
        Animated.sequence([
          Animated.timing(escala, { toValue: 1.15, duration: 1200, useNativeDriver: true }),
          Animated.timing(escala, { toValue: 1, duration: 1200, useNativeDriver: true }),
        ])
    );
    bucle.start(()=> console.log("La grabación ha terminado"));
    return () => bucle.stop(); // limpieza al desmontar
  }, [escala,estadoGrabadora.isRecording]);

  return (
    <View style={styles.audio}>
      <Text style={styles.subtitulo}>Grabar y reproducir</Text>

      <Button title="Grabar" onPress={iniciar} disabled={sinPermiso}/>
      <Button title="Detener" onPress={detener} disabled={!estadoGrabadora.isRecording} />
      {/* Contador: solo se ve mientras se graba */}
      {estadoGrabadora.isRecording && (
          <View>
            <Text style={styles.texto}>Grabando... {(estadoGrabadora.durationMillis/1000).toFixed(1)} s</Text>
            <Animated.View style={[styles.circulo, { transform: [{ scale: escala }] }]} />
          </View>
      )}
      {/* Explica por qué el botón Grabar está desactivado */}
      {sinPermiso && (
          <Text style={styles.texto}>
            No se puede grabar porque falta el permiso del micrófono. Actívalo en los
            ajustes del móvil (permisos de la app) y vuelve a abrir la aplicación.
          </Text>
      )}
      {uriGrabacion && (
        <View style={styles.audio}>
          <Button title="Reproducir" onPress={reproducir} />
          {/* toFixed(1) = mostrar con 1 decimal */}
          <Text style={styles.texto}>
            {estado.currentTime.toFixed(1)} / {estado.duration.toFixed(1)} s
          </Text>
        </View>
      )}
      {/* Lista de notas: cada una con su botón Reproducir / Pausa */}
      {listaNotas.map((nota) =>(
          <View key={nota.uri}>
            <Text style={styles.texto}>
              Nota {(nota.duracion/1000).toFixed(1)} s
            </Text>
            <Button title= {nota.uri === uriNotaPuesta && estado.playing ? 'Pausa': 'Reproducir'} onPress={() => reproducirNota(nota)}></Button>
          </View>
        ))}
    </View>
  );
}

const styles = StyleSheet.create({
  audio: {
    width: '100%',
    gap: 12,
  },
  subtitulo: {
    fontSize: 18,
    fontWeight: 'bold',
    textAlign: 'center',
  },
  texto: {
    textAlign: 'center',
    color: colores.textoSuave,
  },
  circulo: {
    width: 60,
    height: 60,
    borderRadius: 30,
    alignSelf: 'center',
    marginVertical: 8,
    backgroundColor: colores.peligro,
  },
});
