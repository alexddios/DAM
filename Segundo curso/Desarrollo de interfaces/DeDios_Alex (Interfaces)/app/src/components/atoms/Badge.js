// Badge atom: small role label.
import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';

export default function Badge({ label, style }) {
  return (
    <View style={[styles.badge, style]}>
      <Text style={styles.label}>{label}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  badge: {
    alignSelf: 'flex-start',
    backgroundColor: theme.colors.tertiary,
    borderRadius: theme.radius.full,
    paddingHorizontal: theme.spacing.sm,
    paddingVertical: theme.spacing.xs,
  },
  label: {
    ...theme.typography.labelMd,
    color: theme.colors.onTertiary,
  },
});
