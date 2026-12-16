import React from 'react';
import { Pressable, StyleSheet, Text } from 'react-native';
import theme from '../../theme';

export default function Button({
  label,
  variant = 'filled',
  onPress,
  disabled = false,
  style,
  accessibilityLabel,
  testID,
}) {
  const variantStyle =
    variantStyles[variant] || variantStyles.filled;
  const labelStyle =
    labelStyles[variant] || labelStyles.filled;

  return (
    <Pressable
      onPress={onPress}
      disabled={disabled}
      accessibilityRole="button"
      accessibilityLabel={accessibilityLabel || label}
      accessibilityState={{ disabled }}
      testID={testID}
      hitSlop={{ top: 4, bottom: 4 }}
      style={({ pressed }) => [
        styles.base,
        variantStyle,
        disabled && styles.disabled,
        pressed && !disabled && styles.pressed,
        style,
      ]}
    >
      <Text style={[styles.label, labelStyle, disabled && styles.labelDisabled]}>
        {label}
      </Text>
    </Pressable>
  );
}

const styles = StyleSheet.create({
  base: {
    minHeight: theme.layout.buttonHeight,
    alignItems: 'center',
    justifyContent: 'center',
    borderRadius: theme.radius.full,
    paddingHorizontal: theme.spacing.lg,
    borderWidth: 0,
  },
  label: {
    ...theme.typography.labelLg,
    textAlign: 'center',
  },
  pressed: {
    opacity: 0.82,
  },
  disabled: {
    backgroundColor: theme.colors.surfaceContainer,
    borderColor: 'transparent',
  },
  labelDisabled: {
    color: theme.colors.onSurfaceVariant,
  },
});

const variantStyles = StyleSheet.create({
  filled: {
    backgroundColor: theme.colors.primary,
  },
  outlined: {
    backgroundColor: theme.colors.surface,
    borderWidth: 1,
    borderColor: theme.colors.outline,
  },
  text: {
    backgroundColor: 'transparent',
    paddingHorizontal: theme.spacing.md,
  },
  danger: {
    backgroundColor: theme.colors.error,
  },
});

const labelStyles = StyleSheet.create({
  filled: {
    color: theme.colors.onPrimary,
  },
  outlined: {
    color: theme.colors.primary,
  },
  text: {
    color: theme.colors.primary,
  },
  danger: {
    color: theme.colors.onError,
  },
});
