import React from 'react';
import {
  KeyboardAvoidingView,
  Platform,
  ScrollView,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import theme from '../../theme';
import Button from '../atoms/Button';
import StepProgress from '../molecules/StepProgress';

export default function OnboardingStepTemplate({
  title,
  step,
  totalSteps = 3,
  children,
  banner,
  primaryAction,
  secondaryAction,
}) {
  return (
    <SafeAreaView style={styles.safeArea}>
      <KeyboardAvoidingView
        style={styles.flex}
        behavior={Platform.OS === 'ios' ? 'padding' : undefined}
      >
        <ScrollView
          style={styles.flex}
          contentContainerStyle={styles.scroll}
          keyboardShouldPersistTaps="handled"
          automaticallyAdjustKeyboardInsets
        >
          <View style={styles.content}>
            {banner ? <View style={styles.banner}>{banner}</View> : null}
            <Text accessibilityRole="header" style={styles.title}>
              {title}
            </Text>
            <Text style={styles.step}>
              Step {step} of {totalSteps}
            </Text>
            <StepProgress current={step} total={totalSteps} />
            <View style={styles.body}>{children}</View>
          </View>
        </ScrollView>
        <View style={styles.footer}>
          {secondaryAction ? (
            <Button
              label={secondaryAction.label}
              variant="text"
              onPress={secondaryAction.onPress}
              style={styles.secondaryAction}
            />
          ) : null}
          {primaryAction ? (
            <Button
              label={primaryAction.label}
              onPress={primaryAction.onPress}
              disabled={primaryAction.disabled}
              testID={primaryAction.testID}
              style={styles.primaryAction}
            />
          ) : null}
        </View>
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
    paddingHorizontal: theme.spacing.marginMobile,
    paddingTop: theme.spacing.md,
    paddingBottom: theme.spacing.lg,
  },
  content: {
    width: '100%',
    maxWidth: theme.spacing.formMaxWidth,
    alignSelf: 'center',
  },
  banner: {
    marginBottom: theme.spacing.md,
  },
  title: {
    ...theme.typography.headlineSm,
    color: theme.colors.onSurface,
    marginBottom: theme.spacing.xs,
  },
  step: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.sm,
  },
  body: {
    marginTop: theme.spacing.lg,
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
  secondaryAction: {
    width: '100%',
  },
  primaryAction: {
    width: '100%',
  },
});
