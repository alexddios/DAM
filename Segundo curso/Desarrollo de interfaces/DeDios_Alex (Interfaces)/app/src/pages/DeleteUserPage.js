// S5, E9
import React, { useCallback, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { useFocusEffect, useNavigation, useRoute } from '@react-navigation/native';
import theme from '../theme';
import Button from '../components/atoms/Button';
import Spinner from '../components/atoms/Spinner';
import Banner from '../components/molecules/Banner';
import DeleteUserConfirmation from '../components/organisms/DeleteUserConfirmation';
import ScreenTemplate from '../components/templates/ScreenTemplate';
import { deleteUser, getUser } from '../services/api';

export default function DeleteUserPage() {
  const navigation = useNavigation();
  const route = useRoute();
  const { userId } = route.params || {};
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const [notFound, setNotFound] = useState(false);
  const [deleteError, setDeleteError] = useState('');
  const [deleting, setDeleting] = useState(false);

  const loadUser = useCallback(async () => {
    setLoading(true);
    setNotFound(false);

    try {
      const result = await getUser(userId);

      if (!result) {
        setNotFound(true);
        setUser(null);
      } else {
        setUser(result);
      }
    } catch (error) {
      setNotFound(true);
      setUser(null);
    } finally {
      setLoading(false);
    }
  }, [userId]);

  useFocusEffect(
    useCallback(() => {
      loadUser();
    }, [loadUser]),
  );

  async function handleDelete() {
    setDeleteError('');
    setDeleting(true);

    try {
      await deleteUser(userId);
      navigation.reset({
        index: 0,
        routes: [{ name: 'UsersList', params: { successMessage: 'User deleted' } }],
      });
    } catch (error) {
      setDeleteError('We could not delete the user.');
      setDeleting(false);
    }
  }

  function handleCancel() {
    navigation.goBack();
  }

  return (
    <ScreenTemplate
      title="Delete user"
      banner={
        deleteError ? <Banner variant="error" message={deleteError} /> : null
      }
      footer={
        !loading && !notFound && user ? (
          <View style={styles.footer}>
            <Button
              label="Cancel"
              variant="text"
              onPress={handleCancel}
              disabled={deleting}
              testID="delete-user-cancel"
            />
            <Button
              label={deleteError ? 'Try again' : 'Delete user'}
              variant="danger"
              onPress={handleDelete}
              disabled={deleting}
              testID="delete-user-confirm"
            />
          </View>
        ) : null
      }
    >
      {loading ? (
        <View style={styles.centered}>
          <Spinner />
        </View>
      ) : notFound ? (
        <View style={styles.centered}>
          <Text style={styles.errorMessage}>User not found.</Text>
          <Button label="Cancel" variant="outlined" onPress={() => navigation.navigate('UsersList')} />
        </View>
      ) : (
        <DeleteUserConfirmation user={user} />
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
  footer: {
    gap: theme.spacing.sm,
  },
});
