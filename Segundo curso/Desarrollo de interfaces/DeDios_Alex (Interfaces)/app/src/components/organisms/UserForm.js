import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import FormField from '../molecules/FormField';
import RoleSelectorField from '../molecules/RoleSelectorField';

const ROLE_OPTIONS = [
  { value: 'athlete', label: 'Athlete' },
  { value: 'coach', label: 'Coach' },
  { value: 'staff', label: 'Staff' },
  { value: 'admin', label: 'Admin' },
];

export default function UserForm({
  values,
  errors = {},
  onChangeField,
  refs = {},
  roleDisabled = false,
  roleHelperText,
}) {
  return (
    <View style={styles.container}>
      <FormField
        label="First name"
        required
        value={values.firstName}
        onChangeText={(value) => onChangeField('firstName', value)}
        error={errors.firstName}
        inputRef={refs.firstName}
        nativeID="user-first-name"
        testID="user-first-name"
      />
      <FormField
        label="Last name"
        required
        value={values.lastName}
        onChangeText={(value) => onChangeField('lastName', value)}
        error={errors.lastName}
        inputRef={refs.lastName}
        nativeID="user-last-name"
        testID="user-last-name"
      />
      <FormField
        label="Email"
        required
        value={values.email}
        onChangeText={(value) => onChangeField('email', value)}
        error={errors.email}
        keyboardType="email-address"
        autoCapitalize="none"
        inputRef={refs.email}
        nativeID="user-email"
        testID="user-email"
      />
      <FormField
        label="Mobile phone (optional)"
        value={values.phone}
        onChangeText={(value) => onChangeField('phone', value)}
        error={errors.phone}
        keyboardType="phone-pad"
        inputRef={refs.phone}
        nativeID="user-phone"
        testID="user-phone"
      />
      <RoleSelectorField
        label="Role"
        required
        value={values.role}
        options={ROLE_OPTIONS}
        onChange={(value) => onChangeField('role', value)}
        error={errors.role}
        helperText={roleHelperText}
        disabled={roleDisabled}
        nativeID="user-role"
        testID="user-role"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
});
