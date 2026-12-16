import React from 'react';
import {
  KeyboardAvoidingView,
  Platform,
  ScrollView,
  StyleSheet,
  View,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import theme from '../../theme';
import TopAppBar from '../molecules/TopAppBar';

export default function ScreenTemplate({
  title,
  onBack,
  backLabel,
  children,
  footer,
  banner,
  scroll = true,
  contentVariant = 'form',
  testID,
}) {
  const contentStyle = [
    styles.content,
    contentVariant === 'content' ? styles.contentWide : styles.contentForm,
  ];

  return (
    <SafeAreaView style={styles.safeArea} testID={testID}>
      <KeyboardAvoidingView
        style={styles.flex}
        behavior={Platform.OS === 'ios' ? 'padding' : undefined}
      >
        <TopAppBar title={title} onBack={onBack} backLabel={backLabel} />
        {scroll ? (
          <ScrollView
            style={styles.flex}
            contentContainerStyle={styles.scroll}
            keyboardShouldPersistTaps="handled"
            automaticallyAdjustKeyboardInsets
          >
            <View style={contentStyle}>
              {banner ? <View style={styles.banner}>{banner}</View> : null}
              {children}
            </View>
          </ScrollView>
        ) : (
          <View style={styles.body}>
            <View style={contentStyle}>
              {banner ? <View style={styles.banner}>{banner}</View> : null}
              {children}
            </View>
          </View>
        )}
        {footer ? <View style={styles.footer}>{footer}</View> : null}
      </KeyboardAvoidingView>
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
    paddingHorizontal: theme.spacing.marginMobile,
    paddingTop: theme.spacing.md,
    paddingBottom: theme.spacing.lg,
  },
  body: {
    flex: 1,
    paddingHorizontal: theme.spacing.marginMobile,
    paddingTop: theme.spacing.md,
    paddingBottom: theme.spacing.lg,
  },
  content: {
    width: '100%',
    alignSelf: 'center',
  },
  contentForm: {
    maxWidth: theme.spacing.formMaxWidth,
  },
  contentWide: {
    maxWidth: theme.spacing.contentMaxWidth,
  },
  banner: {
    marginBottom: theme.spacing.md,
  },
  footer: {
    width: '100%',
    maxWidth: theme.spacing.formMaxWidth,
    alignSelf: 'center',
    paddingHorizontal: theme.spacing.marginMobile,
    paddingTop: theme.spacing.sm,
    paddingBottom: theme.spacing.md,
    gap: theme.spacing.sm,
    backgroundColor: theme.colors.surface,
  },
});
