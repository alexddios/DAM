import { StatusBar } from 'expo-status-bar';
import { useFonts } from 'expo-font';
import { Roboto_400Regular } from '@expo-google-fonts/roboto/400Regular';
import { Roboto_500Medium } from '@expo-google-fonts/roboto/500Medium';
import { ActivityIndicator, StyleSheet, View } from 'react-native';
import { SafeAreaProvider } from 'react-native-safe-area-context';
import {
  OnboardingProvider,
  useOnboarding,
} from './src/onboarding/OnboardingContext';
import OnboardingGuard from './src/navigation/OnboardingGuard';
import AppNavigator from './src/navigation/AppNavigator';
import theme from './src/theme';

function LoadingScreen() {
  return (
    <View style={styles.loading}>
      <ActivityIndicator size="large" color={theme.colors.primary} />
    </View>
  );
}

function RootNavigator() {
  const { hydrated } = useOnboarding();

  if (!hydrated) {
    return <LoadingScreen />;
  }

  return (
    <OnboardingGuard>
      <AppNavigator />
    </OnboardingGuard>
  );
}

export default function App() {
  const [fontsLoaded, fontError] = useFonts({
    Roboto_400Regular,
    Roboto_500Medium,
  });

  if (!fontsLoaded && !fontError) {
    return <LoadingScreen />;
  }

  return (
    <SafeAreaProvider>
      <OnboardingProvider>
        <RootNavigator />
        <StatusBar style="dark" />
      </OnboardingProvider>
    </SafeAreaProvider>
  );
}

const styles = StyleSheet.create({
  loading: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: theme.colors.surface,
  },
});
