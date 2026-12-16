// S1, S6, E1, E2
import React, { useCallback, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { useFocusEffect, useNavigation, useRoute } from '@react-navigation/native';
import theme from '../theme';
import Button from '../components/atoms/Button';
import Spinner from '../components/atoms/Spinner';
import Banner from '../components/molecules/Banner';
import UsersList from '../components/organisms/UsersList';
import ScreenTemplate from '../components/templates/ScreenTemplate';
import { getUsers } from '../services/api';

export default function UsersListPage() {
  const navigation = useNavigation();
  const route = useRoute();
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [loadError, setLoadError] = useState('');
  const [selectedRole, setSelectedRole] = useState('all');
  const [successMessage, setSuccessMessage] = useState(
    route.params?.successMessage || '',
  );

  const loadUsers = useCallback(async () => {
    setLoading(true);
    setLoadError('');

    try {
      const result = await getUsers();
      setUsers(result);
    } catch (error) {
      setLoadError('We could not load the users.');
    } finally {
      setLoading(false);
    }
  }, []);

  useFocusEffect(
    useCallback(() => {
      const message = route.params?.successMessage || '';
      setSuccessMessage(message);
      loadUsers();
    }, [loadUsers, route.params?.successMessage]),
  );

  function clearSuccessMessage() {
    if (successMessage || route.params?.successMessage) {
      setSuccessMessage('');
      navigation.setParams({ successMessage: undefined });
    }
  }

  function handleChangeRole(role) {
    clearSuccessMessage();
    setSelectedRole(role);
  }

  function handleShowAll() {
    clearSuccessMessage();
    setSelectedRole('all');
  }

  function handleAddUser() {
    clearSuccessMessage();
    navigation.navigate('AddUser');
  }

  function handleOpenUser(user) {
    clearSuccessMessage();
    navigation.navigate('UserDetail', { userId: user.id });
  }

  const filteredUsers =
    selectedRole === 'all'
      ? users
      : users.filter((user) => user.role === selectedRole);

  return (
    <ScreenTemplate
      title="Users"
      contentVariant="content"
      banner={
        successMessage ? (
          <Banner variant="info" message={successMessage} />
        ) : null
      }
      footer={
        !loading && !loadError ? (
          <Button
            label="Add user"
            onPress={handleAddUser}
            testID="users-add-user"
          />
        ) : null
      }
    >
      {loading ? (
        <View style={styles.centered}>
          <Spinner />
        </View>
      ) : loadError ? (
        <View style={styles.centered}>
          <Text style={styles.errorMessage}>{loadError}</Text>
          <Button
            label="Try again"
            variant="outlined"
            onPress={loadUsers}
            testID="users-try-again"
          />
        </View>
      ) : (
        <UsersList
          users={filteredUsers}
          totalCount={users.length}
          selectedRole={selectedRole}
          onChangeRole={handleChangeRole}
          onPressUser={handleOpenUser}
          onShowAll={handleShowAll}
        />
      )}
    </ScreenTemplate>
  );
}

const styles = StyleSheet.create({
  centered: {
    paddingVertical: theme.spacing.xl,
    alignItems: 'center',
  },
  errorMessage: {
    ...theme.typography.bodyLg,
    color: theme.colors.onSurface,
    textAlign: 'center',
    marginBottom: theme.spacing.md,
  },
});
