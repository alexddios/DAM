import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Chip from '../atoms/Chip';

export default function RoleFilterBar({
  value,
  onChange,
  options = [],
}) {
  return (
    <View style={styles.container}>
      <Text style={styles.label}>Filter by role</Text>
      <View style={styles.chips}>
        {options.map((option) => (
          <Chip
            key={option.value}
            label={option.label}
            selected={value === option.value}
            onPress={() => onChange(option.value)}
            accessibilityLabel={`Filter by role: ${option.label}`}
            testID={`role-filter-${option.value}`}
          />
        ))}
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    marginBottom: theme.spacing.md,
  },
  label: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.sm,
  },
  chips: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: theme.spacing.sm,
  },
});
