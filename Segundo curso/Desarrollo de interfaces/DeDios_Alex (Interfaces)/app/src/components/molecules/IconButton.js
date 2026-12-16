import React from 'react';
import { Pressable, StyleSheet } from 'react-native';
import theme from '../../theme';
import Icon from '../atoms/Icon';

export default function IconButton({
  name,
  size = 24,
  onPress,
  accessibilityLabel,
  style,
}) {
  return (
    <Pressable
      onPress={onPress}
      accessibilityRole="button"
      accessibilityLabel={accessibilityLabel}
      hitSlop={theme.spacing.sm}
      style={({ pressed }) => [
        styles.button,
        pressed && styles.pressed,
        style,
      ]}
    >
      <Icon name={name} size={size} color={theme.colors.onSurfaceVariant} />
    </Pressable>
  );
}

const styles = StyleSheet.create({
  button: {
    width: theme.layout.minTouchTarget,
    height: theme.layout.minTouchTarget,
    alignItems: 'center',
    justifyContent: 'center',
    borderRadius: theme.radius.full,
  },
  pressed: {
    opacity: 0.7,
  },
});
