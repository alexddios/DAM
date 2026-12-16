import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Icon from '../atoms/Icon';

export default function Banner({
  variant = 'error',
  message,
  nativeID,
}) {
  const isError = variant === 'error';

  return (
    <View
      nativeID={nativeID}
      accessibilityRole={isError ? 'alert' : 'text'}
      accessibilityLiveRegion="polite"
      style={[styles.banner, isError ? styles.error : styles.info]}
    >
      <Icon
        name={isError ? 'error-outline' : 'check-circle'}
        size={20}
        color={
          isError
            ? theme.colors.onErrorContainer
            : theme.colors.onPrimaryContainer
        }
      />
      <Text
        style={[
          styles.message,
          isError ? styles.errorText : styles.infoText,
        ]}
      >
        {message}
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  banner: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    gap: theme.spacing.sm,
    borderRadius: theme.radius.sm,
    padding: theme.spacing.md,
  },
  error: {
    backgroundColor: theme.colors.errorContainer,
  },
  info: {
    backgroundColor: theme.colors.primaryContainer,
  },
  message: {
    ...theme.typography.bodyMd,
    flex: 1,
  },
  errorText: {
    color: theme.colors.onErrorContainer,
  },
  infoText: {
    color: theme.colors.onPrimaryContainer,
  },
});
