import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import Chip from '../atoms/Chip';
import FieldLabel from '../atoms/FieldLabel';
import FieldMessage from '../atoms/FieldMessage';

export default function RoleSelectorField({
  label,
  required = false,
  value,
  options = [],
  onChange,
  error,
  helperText,
  disabled = false,
  nativeID,
  testID,
}) {
  const message = error || helperText;
  const messageID = message && nativeID ? `${nativeID}-message` : undefined;

  return (
    <View style={styles.container} testID={testID}>
      <FieldLabel label={label} required={required} />
      <View style={styles.options}>
        {options.map((option) => (
          <View key={option.value} style={styles.optionSlot}>
            <Chip
              label={option.label}
              selected={value === option.value}
              disabled={disabled}
              onPress={() => onChange(option.value)}
              accessibilityLabel={`${label}: ${option.label}`}
              testID={testID ? `${testID}-${option.value}` : undefined}
              style={styles.optionChip}
            />
          </View>
        ))}
      </View>
      <FieldMessage
        message={message}
        variant={error ? 'error' : 'helper'}
        nativeID={messageID}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    marginBottom: theme.spacing.md,
  },
  options: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    marginHorizontal: -theme.spacing.xs,
  },
  optionSlot: {
    width: '50%',
    paddingHorizontal: theme.spacing.xs,
    marginBottom: theme.spacing.sm,
  },
  optionChip: {
    width: '100%',
  },
});
