import React, { useState } from 'react';
import { StyleSheet, TextInput } from 'react-native';
import theme from '../../theme';

export default function Input({
  value,
  onChangeText,
  placeholder,
  secureTextEntry = false,
  editable = true,
  keyboardType = 'default',
  autoCapitalize = 'sentences',
  onBlur,
  onFocus,
  hasError = false,
  inputRef,
  nativeID,
  accessibilityLabel,
  accessibilityHint,
  maxLength,
}) {
  const [focused, setFocused] = useState(false);

  function handleFocus(event) {
    setFocused(true);
    if (onFocus) {
      onFocus(event);
    }
  }

  function handleBlur(event) {
    setFocused(false);
    if (onBlur) {
      onBlur(event);
    }
  }

  return (
    <TextInput
      ref={inputRef}
      value={value}
      onChangeText={onChangeText}
      placeholder={placeholder}
      placeholderTextColor={theme.colors.onSurfaceVariant}
      selectionColor={theme.colors.primary}
      secureTextEntry={secureTextEntry}
      editable={editable}
      keyboardType={keyboardType}
      autoCapitalize={autoCapitalize}
      autoCorrect={false}
      onFocus={handleFocus}
      onBlur={handleBlur}
      maxLength={maxLength}
      nativeID={nativeID}
      accessibilityLabel={accessibilityLabel}
      accessibilityHint={accessibilityHint}
      style={[
        styles.input,
        focused && editable && styles.focused,
        hasError && styles.error,
        !editable && styles.readOnly,
      ]}
    />
  );
}

const styles = StyleSheet.create({
  input: {
    ...theme.typography.bodyLg,
    minHeight: theme.layout.fieldHeight,
    borderRadius: theme.radius.xs,
    borderWidth: 1,
    borderColor: theme.colors.outline,
    backgroundColor: theme.colors.surface,
    color: theme.colors.onSurface,
    paddingHorizontal: theme.spacing.md,
    paddingVertical: theme.spacing.sm,
  },
  focused: {
    borderColor: theme.colors.primary,
    borderWidth: 2,
  },
  error: {
    borderColor: theme.colors.error,
  },
  readOnly: {
    backgroundColor: theme.colors.surfaceContainer,
    color: theme.colors.onSurfaceVariant,
  },
});
