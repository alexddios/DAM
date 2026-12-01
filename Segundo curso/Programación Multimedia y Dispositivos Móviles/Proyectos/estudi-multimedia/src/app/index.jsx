// Pantalla de inicio: un botón para cada apartado
import { router } from 'expo-router';
import { Button, StyleSheet, View } from 'react-native';

export default function Inicio() {
  return (
    <View style={styles.pantalla}>
      {/* router.push abre la pantalla con ese nombre de archivo */}
      <Button title="Imágenes" onPress={() => router.push('/imagenes')} />
      <Button title="Audio" onPress={() => router.push('/audio')} />
      <Button title="Vídeo" onPress={() => router.push('/video')} />
      <Button title="Animación" onPress={() => router.push('/animacion')} />
    </View>
  );
}

const styles = StyleSheet.create({
  pantalla: {
    flex: 1,
    padding: 16,
    gap: 12,
  },
});
