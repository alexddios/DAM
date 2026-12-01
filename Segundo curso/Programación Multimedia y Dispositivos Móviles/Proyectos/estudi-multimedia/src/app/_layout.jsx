// Navegación de la app: cada archivo de src/app es una pantalla
import { router, Stack } from 'expo-router';
import { Button } from 'react-native';
import { StatusBar } from 'expo-status-bar';
import { colores } from '../constants/colores';

// Vuelve a la pantalla anterior. Si no hay (p. ej. al recargar la web), va al inicio
function volver() {
  if (router.canGoBack()) {
    router.back();
  } else {
    router.replace('/');
  }
}

// Opciones de las pantallas que llevan botón "Volver" en la barra
function conVolver(titulo) {
  return {
    title: titulo,
    headerBackVisible: false, // quitamos la flecha automática para no tener dos
    headerLeft: () => <Button title="← Volver" onPress={volver} />,
  };
}

export default function Layout() {
  return (
    <>
      <StatusBar style="auto" />
      {/* Stack apila las pantallas y pone la barra de arriba */}
      <Stack screenOptions={{ contentStyle: { backgroundColor: colores.fondo } }}>
        <Stack.Screen name="index" options={{ title: 'Estudio Multimedia' }} />
        <Stack.Screen name="imagenes" options={conVolver('Imágenes')} />
        <Stack.Screen name="audio" options={conVolver('Audio')} />
        <Stack.Screen name="video" options={conVolver('Vídeo')} />
        <Stack.Screen name="animacion" options={conVolver('Animación')} />
      </Stack>
    </>
  );
}
