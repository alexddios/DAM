import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';

const ROLE_LABELS = {
  athlete: 'Athlete',
  coach: 'Coach',
  staff: 'Staff',
  admin: 'Admin',
};

export default function DeleteUserConfirmation({ user }) {
  const fullName = `${user.firstName} ${user.lastName}`.trim();
  const roleLabel = ROLE_LABELS[user.role] || user.role;

  return (
    <View style={styles.container}>
      <Text style={styles.question}>{`Delete ${fullName}?`}</Text>
      <Text style={styles.meta}>{`${user.email} · ${roleLabel}`}</Text>
      <Text style={styles.note}>This cannot be undone.</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
  question: {
    ...theme.typography.titleLg,
    color: theme.colors.onSurface,
    marginBottom: theme.spacing.md,
  },
  meta: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.xs,
  },
  note: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
  },
});
