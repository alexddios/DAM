import React from 'react';
import MaterialIcons from '@expo/vector-icons/MaterialIcons';
import theme from '../../theme';

export default function Icon({
  name,
  size = 24,
  color = theme.colors.onSurface,
}) {
  return (
    <MaterialIcons
      name={name}
      size={size}
      color={color}
      accessibilityElementsHidden
      importantForAccessibility="no"
    />
  );
}
