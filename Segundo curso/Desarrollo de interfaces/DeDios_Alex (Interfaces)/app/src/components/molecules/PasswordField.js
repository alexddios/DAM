import React, { useState } from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import FieldLabel from '../atoms/FieldLabel';
import FieldMessage from '../atoms/FieldMessage';
import IconButton from './IconButton';
import Input from '../atoms/Input';

export default function PasswordField({
  label,
  required = false,
  value,
  onChangeText,
  placeholder,
  error,
  onBlur,
  inputRef,
  nativeID,
  testID,
}) {
  const [visible, setVisible] = useState(false);
  const messageID =
    error && (nativeID || testID)
      ? `${nativeID || testID}-message`
      : undefined;

  return (
    <View style={styles.container} testID={testID}>
      <FieldLabel label={label} required={required} />
      <View style={styles.row}>
        <View style={styles.inputWrapper}>
          <Input
            value={value}
            onChangeText={onChangeText}
            placeholder={placeholder}
            secureTextEntry={!visible}
            onBlur={onBlur}
            hasError={Boolean(error)}
            inputRef={inputRef}
            nativeID={nativeID}
            accessibilityLabel={label}
            accessibilityHint={error}
          />
        </View>
        <IconButton
          name={visible ? 'visibility-off' : 'visibility'}
          onPress={() => setVisible((previous) => !previous)}
          accessibilityLabel={visible ? 'Hide password' : 'Show password'}
          style={styles.eye}
        />
      </View>
      <FieldMessage
        message={error}
        variant="error"
        nativeID={messageID}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    marginBottom: theme.spacing.md,
  },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  inputWrapper: {
    flex: 1,
  },
  eye: {
    marginLeft: theme.spacing.md,
  },
});
