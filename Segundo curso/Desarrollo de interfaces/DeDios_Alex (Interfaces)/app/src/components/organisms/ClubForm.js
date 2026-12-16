import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import FormField from '../molecules/FormField';
import LogoPicker from '../molecules/LogoPicker';

export default function ClubForm({
  clubName,
  city,
  address,
  postalCode,
  contactEmail,
  logo,
  errors = {},
  onChangeField,
  onBlurField,
  onPickLogo,
  onRemoveLogo,
  refs = {},
}) {
  const fileName = logo ? logo.fileName || logo.name || '' : '';
  const previewUri = logo ? logo.uri || logo.previewUri : undefined;

  return (
    <View style={styles.container}>
      <FormField
        label="Club name"
        required
        value={clubName}
        onChangeText={(value) => onChangeField('name', value)}
        onBlur={() => onBlurField('name')}
        error={errors.name}
        inputRef={refs.name}
        nativeID="club-name"
        testID="club-name"
      />
      <FormField
        label="City"
        required
        value={city}
        onChangeText={(value) => onChangeField('city', value)}
        onBlur={() => onBlurField('city')}
        error={errors.city}
        inputRef={refs.city}
        nativeID="club-city"
        testID="club-city"
      />
      <FormField
        label="Address"
        required
        value={address}
        onChangeText={(value) => onChangeField('address', value)}
        onBlur={() => onBlurField('address')}
        error={errors.address}
        inputRef={refs.address}
        nativeID="club-address"
        testID="club-address"
      />
      <FormField
        label="Postal code"
        required
        value={postalCode}
        onChangeText={(value) => onChangeField('postalCode', value)}
        onBlur={() => onBlurField('postalCode')}
        error={errors.postalCode}
        inputRef={refs.postalCode}
        nativeID="club-postal-code"
        testID="club-postal-code"
      />
      <FormField
        label="Club contact email"
        required
        value={contactEmail}
        onChangeText={(value) => onChangeField('contactEmail', value)}
        onBlur={() => onBlurField('contactEmail')}
        error={errors.contactEmail}
        keyboardType="email-address"
        autoCapitalize="none"
        inputRef={refs.contactEmail}
        nativeID="club-contact-email"
        testID="club-contact-email"
      />
      <View style={styles.logo}>
        <LogoPicker
          fileName={fileName}
          previewUri={previewUri}
          error={errors.logo}
          onPick={onPickLogo}
          onRemove={onRemoveLogo}
          inputRef={refs.logo}
          nativeID="club-logo-error"
        />
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
  logo: {
    marginTop: theme.spacing.sm,
  },
});
