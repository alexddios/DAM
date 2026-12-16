import React from 'react';
import { StyleSheet, Text } from 'react-native';
import theme from '../../theme';

export default function FieldLabel({ label, required = false }) {
  return (
    <Text style={styles.label}>
      {required ? `${label} (required)` : label}
    </Text>
  );
}

const styles = StyleSheet.create({
  label: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.sm,
  },
});
