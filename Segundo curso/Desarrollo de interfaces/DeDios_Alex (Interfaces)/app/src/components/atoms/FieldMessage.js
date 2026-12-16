import React from 'react';
import { StyleSheet, Text } from 'react-native';
import theme from '../../theme';

export default function FieldMessage({
  message,
  variant = 'helper',
  nativeID,
}) {
  if (!message) {
    return null;
  }

  const isError = variant === 'error';

  return (
    <Text
      nativeID={nativeID}
      accessibilityLiveRegion={isError ? 'polite' : 'none'}
      style={[styles.message, isError ? styles.error : styles.helper]}
    >
      {message}
    </Text>
  );
}

const styles = StyleSheet.create({
  message: {
    ...theme.typography.bodySm,
    marginTop: theme.spacing.xs,
  },
  helper: {
    color: theme.colors.onSurfaceVariant,
  },
  error: {
    color: theme.colors.error,
  },
});
