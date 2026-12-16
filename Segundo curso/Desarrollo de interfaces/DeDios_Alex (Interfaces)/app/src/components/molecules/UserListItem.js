import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Badge from '../atoms/Badge';
import Divider from '../atoms/Divider';

const ROLE_LABELS = {
  athlete: 'Athlete',
  coach: 'Coach',
  staff: 'Staff',
  admin: 'Admin',
};

export default function UserListItem({ user, onPress, testID }) {
  const fullName = `${user.firstName} ${user.lastName}`.trim();
  const roleLabel = ROLE_LABELS[user.role] || user.role;

  return (
    <Pressable
      onPress={onPress}
      accessibilityRole="button"
      accessibilityLabel={`Open ${fullName}`}
      testID={testID}
      style={({ pressed }) => [styles.row, pressed && styles.pressed]}
    >
      <View style={styles.content}>
        <View style={styles.main}>
          <Text style={styles.name}>{fullName}</Text>
          <Text style={styles.email}>{user.email}</Text>
        </View>
        <Badge label={roleLabel} />
      </View>
      <Divider />
    </Pressable>
  );
}

const styles = StyleSheet.create({
  row: {
    backgroundColor: theme.colors.surface,
  },
  pressed: {
    opacity: 0.82,
  },
  content: {
    minHeight: theme.layout.fieldHeight,
    paddingVertical: theme.spacing.md,
    paddingHorizontal: theme.spacing.md,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    gap: theme.spacing.sm,
  },
  main: {
    flex: 1,
  },
  name: {
    ...theme.typography.titleMd,
    color: theme.colors.onSurface,
  },
  email: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    marginTop: theme.spacing.xs,
  },
});
