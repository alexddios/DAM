import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';

export default function ClubSummaryCard({ name, city, postalCode }) {
  const location = [city, postalCode].filter(Boolean).join(' - ');

  return (
    <View style={styles.card}>
      <Text style={styles.name}>{name}</Text>
      {location ? <Text style={styles.location}>{location}</Text> : null}
    </View>
  );
}

const styles = StyleSheet.create({
  card: {
    width: '100%',
    backgroundColor: theme.colors.surfaceContainer,
    borderRadius: theme.radius.md,
    padding: theme.spacing.md,
  },
  name: {
    ...theme.typography.titleMd,
    color: theme.colors.onSurface,
  },
  location: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    marginTop: theme.spacing.xs,
  },
});
