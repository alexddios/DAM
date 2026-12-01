import { useEffect, useRef, useState } from 'react';
import { Animated, Button, Easing, StyleSheet, Text, View } from 'react-native';
import { colores } from '../constants/colores';

// Demo 5: entrada animada y bucle con limpieza (CA f)
export default function DemoAnimacion() {
  const [mensaje, setMensaje] = useState('sin empezar');

  // Animated.Value es el número que cambia. useRef lo conserva entre repintados
  const progreso = useRef(new Animated.Value(0)).current; // de 0 a 1
  const escala = useRef(new Animated.Value(1)).current;

  // Animación 1: entrada
  function entrar() {
    progreso.setValue(0); // volver al principio
    setMensaje('en marcha');
    Animated.timing(progreso, {
      toValue: 1,
      duration: 800, // milisegundos
      easing: Easing.out(Easing.cubic), // frena al final
      useNativeDriver: true,
    }).start(({ finished }) => setMensaje(finished ? 'finalizada' : 'interrumpida'));
  }

  // Interpolación: el mismo valor 0 → 1 mueve la caja de 80 a 0
  const translateY = progreso.interpolate({ inputRange: [0, 1], outputRange: [80, 0] });

  // Animación 2: bucle que crece y encoge mientras la pantalla está abierta
  useEffect(() => {
    const bucle = Animated.loop(
      Animated.sequence([
        Animated.timing(escala, { toValue: 1.15, duration: 600, useNativeDriver: true }),
        Animated.timing(escala, { toValue: 1, duration: 600, useNativeDriver: true }),
      ])
    );
    bucle.start();
    return () => bucle.stop(); // limpieza al desmontar
  }, [escala]);

  return (
    <View style={styles.contenedor}>
      <Button title="Entrar" onPress={entrar} />
      <Text style={styles.texto}>Entrada: {mensaje}</Text>

      {/* Solo un Animated.View puede usar valores animados */}
      <Animated.View style={[styles.caja, { opacity: progreso, transform: [{ translateY }] }]} />

      <Text style={styles.texto}>Bucle</Text>
      <Animated.View style={[styles.circulo, { transform: [{ scale: escala }] }]} />
    </View>
  );
}

const styles = StyleSheet.create({
  contenedor: {
    gap: 16,
  },
  texto: {
    textAlign: 'center',
    color: colores.textoSuave,
  },
  caja: {
    width: 120,
    height: 120,
    alignSelf: 'center',
    backgroundColor: colores.textoSuave,
  },
  circulo: {
    width: 20,
    height: 20,
    borderRadius: 10,
    alignSelf: 'center',
    marginVertical: 8,
    backgroundColor: colores.peligro,
  },
});
