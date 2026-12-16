import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Icon from '../atoms/Icon';

export default function LinkSentPanel({ message }) {
  return (
    <View style={styles.container}>
      <View style={styles.iconWrapper}>
        <Icon
          name="mail-outline"
          size={48}
          color={theme.colors.primary}
        />
      </View>
      <Text style={styles.message}>{message}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
    alignItems: 'center',
  },
  iconWrapper: {
    width: 80,
    height: 80,
    alignItems: 'center',
    justifyContent: 'center',
    borderRadius: 40,
    backgroundColor: theme.colors.primaryContainer,
    marginBottom: theme.spacing.lg,
  },
  message: {
    ...theme.typography.titleMd,
    color: theme.colors.onSurface,
    textAlign: 'center',
  },
});
