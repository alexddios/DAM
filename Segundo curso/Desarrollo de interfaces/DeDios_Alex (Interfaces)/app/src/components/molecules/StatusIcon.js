import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import Icon from '../atoms/Icon';

export default function StatusIcon({
  variant = 'error',
  name,
  size = 80,
}) {
  const isSuccess = variant === 'success';
  const iconName = name || (isSuccess ? 'check' : 'error-outline');
  const iconSize = isSuccess ? size : Math.round(size / 2);
  const color = isSuccess ? theme.colors.success : theme.colors.error;

  return (
    <View
      style={[
        styles.base,
        { width: size, height: size },
        isSuccess
          ? null
          : {
              backgroundColor: theme.colors.errorContainer,
              borderRadius: size / 2,
            },
      ]}
      accessibilityElementsHidden
      importantForAccessibility="no"
    >
      <Icon name={iconName} size={iconSize} color={color} />
    </View>
  );
}

const styles = StyleSheet.create({
  base: {
    alignItems: 'center',
    justifyContent: 'center',
  },
});
