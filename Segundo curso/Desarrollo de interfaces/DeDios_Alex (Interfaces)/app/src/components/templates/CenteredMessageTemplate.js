import React from 'react';
import { StyleSheet, View } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import theme from '../../theme';

export default function CenteredMessageTemplate({
  children,
  footer,
  testID,
}) {
  return (
    <SafeAreaView style={styles.safeArea} testID={testID}>
      <View style={styles.content}>{children}</View>
      {footer ? <View style={styles.footer}>{footer}</View> : null}
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  safeArea: {
    flex: 1,
    backgroundColor: theme.colors.surface,
  },
  content: {
    flex: 1,
    width: '100%',
    maxWidth: theme.spacing.formMaxWidth,
    alignSelf: 'center',
    alignItems: 'center',
    justifyContent: 'center',
    padding: theme.spacing.lg,
  },
  footer: {
    width: '100%',
    maxWidth: theme.spacing.formMaxWidth,
    alignSelf: 'center',
    paddingHorizontal: theme.spacing.marginMobile,
    paddingBottom: theme.spacing.lg,
  },
});
