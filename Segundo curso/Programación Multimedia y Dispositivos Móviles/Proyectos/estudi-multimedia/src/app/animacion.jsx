// Pantalla de animaciones (demo 5)
import { ScrollView, StyleSheet } from 'react-native';
import DemoAnimacion from '../components/DemoAnimacion';

export default function Animacion() {
  return (
    <ScrollView contentContainerStyle={styles.pantalla}>
      <DemoAnimacion />
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  pantalla: {
    padding: 16,
  },
});
