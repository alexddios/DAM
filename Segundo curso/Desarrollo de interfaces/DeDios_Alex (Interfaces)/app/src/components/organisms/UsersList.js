import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Button from '../atoms/Button';
import RoleFilterBar from '../molecules/RoleFilterBar';
import UserListItem from '../molecules/UserListItem';

const ROLE_OPTIONS = [
  { value: 'all', label: 'All' },
  { value: 'athlete', label: 'Athlete' },
  { value: 'coach', label: 'Coach' },
  { value: 'staff', label: 'Staff' },
  { value: 'admin', label: 'Admin' },
];

export default function UsersList({
  users,
  totalCount,
  selectedRole,
  onChangeRole,
  onPressUser,
  onShowAll,
}) {
  return (
    <View style={styles.container}>
      <Text style={styles.count}>{totalCount} users</Text>
      <RoleFilterBar
        value={selectedRole}
        onChange={onChangeRole}
        options={ROLE_OPTIONS}
      />
      {users.length === 0 ? (
        <View style={styles.emptyState}>
          <Text style={styles.emptyMessage}>No users with this role</Text>
          <Button
            label="Show all"
            variant="outlined"
            onPress={onShowAll}
            style={styles.showAll}
            testID="users-show-all"
          />
        </View>
      ) : (
        <View style={styles.list}>
          {users.map((user) => (
            <UserListItem
              key={user.id}
              user={user}
              onPress={() => onPressUser(user)}
              testID={`user-row-${user.id}`}
            />
          ))}
        </View>
      )}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    width: '100%',
  },
  count: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    marginBottom: theme.spacing.md,
  },
  list: {
    width: '100%',
  },
  emptyState: {
    paddingVertical: theme.spacing.xl,
    alignItems: 'center',
  },
  emptyMessage: {
    ...theme.typography.bodyLg,
    color: theme.colors.onSurface,
    textAlign: 'center',
    marginBottom: theme.spacing.md,
  },
  showAll: {
    minWidth: 160,
  },
});
