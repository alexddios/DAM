// Pantalla de audio (demos 3a, 3b y microejercicio 3)
import { ScrollView, StyleSheet } from 'react-native';
import DemoAudio from '../components/DemoAudio';

export default function Audio() {
  return (
    <ScrollView contentContainerStyle={styles.pantalla}>
      <DemoAudio />
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  pantalla: {
    padding: 16,
  },
});
