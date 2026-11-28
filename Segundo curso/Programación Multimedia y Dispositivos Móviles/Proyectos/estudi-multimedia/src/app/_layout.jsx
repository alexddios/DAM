// Navegación de la app: cada archivo de src/app es una pantalla
import { Stack } from 'expo-router';
import { StatusBar } from 'expo-status-bar';
import { colores } from '../constants/colores';

export default function Layout() {
  return (
    <>
      <StatusBar style="auto" />
      {/* Stack apila las pantallas y pone la barra con el botón de volver */}
      <Stack screenOptions={{ contentStyle: { backgroundColor: colores.fondo } }}>
        <Stack.Screen name="index" options={{ title: 'Estudio Multimedia' }} />
        <Stack.Screen name="imagenes" options={{ title: 'Imágenes' }} />
        <Stack.Screen name="audio" options={{ title: 'Audio' }} />
      </Stack>
    </>
  );
}
