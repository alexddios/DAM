import React from 'react';
import { StyleSheet, View } from 'react-native';
import FormField from '../molecules/FormField';
import PasswordField from '../molecules/PasswordField';
import PasswordRules from '../molecules/PasswordRules';
import theme from '../../theme';

export default function PasswordSetupForm({
  email,
  password,
  repeatPassword,
  passwordError,
  repeatError,
  rules,
  onChangePassword,
  onChangeRepeat,
  onBlurPassword,
  onBlurRepeat,
  passwordRef,
  repeatRef,
}) {
  return (
    <View style={styles.container}>
      <FormField
        label="Email (read-only)"
        value={email}
        editable={false}
        nativeID="password-email"
      />
      <PasswordField
        label="Password"
        required
        value={password}
        onChangeText={onChangePassword}
        placeholder="Enter password"
        error={passwordError}
        onBlur={onBlurPassword}
        inputRef={passwordRef}
        nativeID="password-new"
        testID="password-field"
      />
      <PasswordRules rules={rules} />
      <PasswordField
        label="Repeat password"
        required
        value={repeatPassword}
        onChangeText={onChangeRepeat}
        placeholder="Repeat password"
        error={repeatError}
        onBlur={onBlurRepeat}
        inputRef={repeatRef}
        nativeID="password-repeat"
        testID="repeat-password-field"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
});
