import React from 'react';
import {
  ScrollView,
  StyleSheet,
  useWindowDimensions,
  View,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import theme from '../../theme';
import TopAppBar from '../molecules/TopAppBar';

export default function DashboardTemplate({ title, children }) {
  const { width } = useWindowDimensions();
  const horizontalPadding =
    width >= 768 ? theme.spacing.marginDesktop : theme.spacing.marginMobile;

  return (
    <SafeAreaView style={styles.safeArea}>
      <TopAppBar title={title} />
      <ScrollView
        style={styles.flex}
        contentContainerStyle={[
          styles.scroll,
          { paddingHorizontal: horizontalPadding },
        ]}
      >
        <View style={styles.content}>{children}</View>
      </ScrollView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  safeArea: {
    flex: 1,
    backgroundColor: theme.colors.surface,
  },
  flex: {
    flex: 1,
  },
  scroll: {
    flexGrow: 1,
    paddingTop: theme.spacing.md,
    paddingBottom: theme.spacing.lg,
  },
  content: {
    flexGrow: 1,
    width: '100%',
    maxWidth: theme.spacing.contentMaxWidth,
    alignSelf: 'center',
  },
});
