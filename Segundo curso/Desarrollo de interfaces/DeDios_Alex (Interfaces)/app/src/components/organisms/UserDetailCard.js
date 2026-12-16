import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';

const ROLE_LABELS = {
  athlete: 'Athlete',
  coach: 'Coach',
  staff: 'Staff',
  admin: 'Admin',
};

function DetailRow({ label, value, testID }) {
  return (
    <View style={styles.row}>
      <Text style={styles.label}>{label}</Text>
      <Text style={styles.value} testID={testID}>
        {value}
      </Text>
    </View>
  );
}

export default function UserDetailCard({ user }) {
  const roleLabel = ROLE_LABELS[user.role] || user.role;
  const phone = user.phone && user.phone.trim() ? user.phone : '-';

  return (
    <View style={styles.card}>
      <DetailRow label="Email" value={user.email} testID="user-detail-email" />
      <DetailRow
        label="Mobile phone"
        value={phone}
        testID="user-detail-phone"
      />
      <DetailRow label="Role" value={roleLabel} testID="user-detail-role" />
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
  row: {
    marginBottom: theme.spacing.md,
  },
  label: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.xs,
  },
  value: {
    ...theme.typography.bodyLg,
    color: theme.colors.onSurface,
  },
});
