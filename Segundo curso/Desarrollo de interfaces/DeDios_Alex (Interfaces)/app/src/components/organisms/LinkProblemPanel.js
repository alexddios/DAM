import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Button from '../atoms/Button';
import FormField from '../molecules/FormField';
import StatusIcon from '../molecules/StatusIcon';

const COPY = {
  expired: {
    title: 'This link has expired',
    description: 'Request a new link to continue.',
  },
  used: {
    title: 'This link has already been used',
    description: 'Request a new link to continue.',
  },
  invalid: {
    title: 'This link is not valid',
    description: 'Enter the email address for your club.',
  },
};

export default function LinkProblemPanel({
  reason,
  email,
  emailError,
  onChangeEmail,
  onBlurEmail,
  emailRef,
  onSend,
  onContactSupport,
}) {
  const copy = COPY[reason] || COPY.invalid;

  return (
    <View style={styles.container}>
      <StatusIcon variant="error" />
      <Text style={styles.title}>{copy.title}</Text>
      <Text style={styles.description}>{copy.description}</Text>
      {reason === 'invalid' ? (
        <View style={styles.form}>
          <FormField
            label="Email"
            required
            value={email}
            onChangeText={onChangeEmail}
            onBlur={onBlurEmail}
            placeholder="you@example.com"
            error={emailError}
            keyboardType="email-address"
            autoCapitalize="none"
            inputRef={emailRef}
            nativeID="link-problem-email"
            testID="link-problem-email"
          />
        </View>
      ) : null}
      <Button
        label="Send me a new link"
        onPress={onSend}
        style={styles.send}
      />
      {reason === 'invalid' ? (
        <Button
          label="contact support"
          variant="text"
          onPress={onContactSupport}
          style={styles.support}
        />
      ) : null}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
    alignItems: 'center',
  },
  title: {
    ...theme.typography.headlineSm,
    color: theme.colors.onSurface,
    textAlign: 'center',
    marginTop: theme.spacing.lg,
  },
  description: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    textAlign: 'center',
    marginTop: theme.spacing.sm,
  },
  form: {
    width: '100%',
    marginTop: theme.spacing.lg,
  },
  send: {
    width: '100%',
    marginTop: theme.spacing.lg,
  },
  support: {
    marginTop: theme.spacing.xs,
  },
});
