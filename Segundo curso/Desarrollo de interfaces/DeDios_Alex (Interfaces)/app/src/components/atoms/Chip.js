// Chip atom: selectable filter/role option. Uses theme tokens only.
import React from 'react';
import { Pressable, StyleSheet, Text } from 'react-native';
import theme from '../../theme';

export default function Chip({
  label,
  selected = false,
  onPress,
  disabled = false,
  testID,
  accessibilityLabel,
  style,
}) {
  return (
    <Pressable
      onPress={onPress}
      disabled={disabled}
      accessibilityRole="button"
      accessibilityLabel={accessibilityLabel || label}
      accessibilityState={{ selected, disabled }}
      testID={testID}
      style={({ pressed }) => [
        styles.base,
        selected ? styles.selected : styles.unselected,
        disabled && !selected && styles.disabled,
        pressed && !disabled && styles.pressed,
        style,
      ]}
    >
      <Text
        style={[
          styles.label,
          selected ? styles.selectedLabel : styles.unselectedLabel,
          disabled && !selected && styles.disabledLabel,
        ]}
      >
        {label}
      </Text>
    </Pressable>
  );
}

const styles = StyleSheet.create({
  base: {
    minHeight: theme.layout.minTouchTarget,
    paddingHorizontal: theme.spacing.md,
    paddingVertical: theme.spacing.sm,
    borderRadius: theme.radius.sm,
    borderWidth: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
  selected: {
    backgroundColor: theme.colors.secondaryContainer,
    borderColor: theme.colors.secondaryContainer,
  },
  unselected: {
    backgroundColor: theme.colors.surface,
    borderColor: theme.colors.outlineVariant,
  },
  disabled: {
    backgroundColor: theme.colors.surfaceContainer,
    borderColor: theme.colors.outlineVariant,
  },
  pressed: {
    opacity: 0.82,
  },
  label: {
    ...theme.typography.labelLg,
  },
  selectedLabel: {
    color: theme.colors.onSecondaryContainer,
  },
  unselectedLabel: {
    color: theme.colors.onSurface,
  },
  disabledLabel: {
    color: theme.colors.onSurfaceVariant,
  },
});
