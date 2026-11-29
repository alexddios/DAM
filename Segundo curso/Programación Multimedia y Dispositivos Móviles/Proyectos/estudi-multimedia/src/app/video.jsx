// Pantalla de vídeo (demo 4)
import { ScrollView, StyleSheet } from 'react-native';
import DemoVideo from '../components/DemoVideo';

export default function Video() {
  return (
    <ScrollView contentContainerStyle={styles.pantalla}>
      <DemoVideo />
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  pantalla: {
    padding: 16,
  },
});
