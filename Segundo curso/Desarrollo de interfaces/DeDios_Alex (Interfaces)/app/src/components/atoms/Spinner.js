import React from 'react';
import { ActivityIndicator } from 'react-native';
import theme from '../../theme';

export default function Spinner({
  size = 'large',
  color = theme.colors.primary,
  accessibilityLabel = 'Loading',
}) {
  return (
    <ActivityIndicator
      size={size}
      color={color}
      accessibilityLabel={accessibilityLabel}
      accessibilityRole="progressbar"
    />
  );
}
