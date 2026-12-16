import React from 'react';
import { StyleSheet, View } from 'react-native';
import FormField from '../molecules/FormField';

export default function ProfileForm({
  firstName,
  lastName,
  phone,
  errors = {},
  onChangeField,
  onBlurField,
  refs = {},
}) {
  return (
    <View style={styles.container}>
      <FormField
        label="First name"
        required
        value={firstName}
        onChangeText={(value) => onChangeField('firstName', value)}
        onBlur={() => onBlurField('firstName')}
        error={errors.firstName}
        inputRef={refs.firstName}
        nativeID="profile-first-name"
        testID="profile-first-name"
      />
      <FormField
        label="Last name"
        required
        value={lastName}
        onChangeText={(value) => onChangeField('lastName', value)}
        onBlur={() => onBlurField('lastName')}
        error={errors.lastName}
        inputRef={refs.lastName}
        nativeID="profile-last-name"
        testID="profile-last-name"
      />
      <FormField
        label="Mobile phone (optional)"
        value={phone}
        onChangeText={(value) => onChangeField('phone', value)}
        onBlur={() => onBlurField('phone')}
        error={errors.phone}
        inputRef={refs.phone}
        nativeID="profile-phone"
        testID="profile-phone"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
});
