import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Button from '../atoms/Button';

export default function WelcomeEmailBody({
  greeting,
  paragraphs = [],
  validityNote,
  ctaLabel,
  onOpenLink,
}) {
  return (
    <View style={styles.container}>
      <Text style={styles.greeting}>{greeting}</Text>
      {paragraphs.map((paragraph, index) => (
        <Text key={index} style={styles.paragraph}>
          {paragraph}
        </Text>
      ))}
      <Text style={styles.note}>{validityNote}</Text>
      <Button
        label={ctaLabel}
        onPress={onOpenLink}
        style={styles.cta}
        testID="welcome-open-link"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
  greeting: {
    ...theme.typography.bodyLg,
    color: theme.colors.onSurface,
    marginBottom: theme.spacing.md,
  },
  paragraph: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurface,
    marginBottom: theme.spacing.md,
  },
  note: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.lg,
  },
  cta: {
    width: '100%',
  },
});
