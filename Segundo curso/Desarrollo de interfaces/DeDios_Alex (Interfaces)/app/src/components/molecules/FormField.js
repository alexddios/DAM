import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import FieldLabel from '../atoms/FieldLabel';
import FieldMessage from '../atoms/FieldMessage';
import Input from '../atoms/Input';

export default function FormField({
  label,
  required = false,
  value,
  onChangeText,
  placeholder,
  error,
  helperText,
  editable = true,
  secureTextEntry = false,
  keyboardType = 'default',
  autoCapitalize = 'sentences',
  onBlur,
  inputRef,
  nativeID,
  testID,
}) {
  const message = error || helperText;
  const messageID = message && nativeID ? `${nativeID}-message` : undefined;

  return (
    <View style={styles.container} testID={testID}>
      <FieldLabel label={label} required={required} />
      <Input
        value={value}
        onChangeText={onChangeText}
        placeholder={placeholder}
        secureTextEntry={secureTextEntry}
        editable={editable}
        keyboardType={keyboardType}
        autoCapitalize={autoCapitalize}
        onBlur={onBlur}
        hasError={Boolean(error)}
        inputRef={inputRef}
        nativeID={nativeID}
        accessibilityLabel={label}
        accessibilityHint={message}
      />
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
});
