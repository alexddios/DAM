// S3, E10
import React, { useCallback, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { useFocusEffect, useNavigation, useRoute } from '@react-navigation/native';
import theme from '../theme';
import Button from '../components/atoms/Button';
import Spinner from '../components/atoms/Spinner';
import UserDetailCard from '../components/organisms/UserDetailCard';
import ScreenTemplate from '../components/templates/ScreenTemplate';
import { getUser } from '../services/api';

const OWNER_USER_ID = 'u1';

export default function UserDetailPage() {
  const navigation = useNavigation();
  const route = useRoute();
  const { userId } = route.params || {};
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const [notFound, setNotFound] = useState(false);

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

  function handleBack() {
    if (navigation.canGoBack()) {
      navigation.goBack();
      return;
    }

    navigation.navigate('UsersList');
  }

  function handleEdit() {
    navigation.navigate('EditUser', { userId });
  }

  function handleDelete() {
    navigation.navigate('DeleteUser', { userId });
  }

  const isOwner = user && user.id === OWNER_USER_ID;

  const title = user ? `${user.firstName} ${user.lastName}`.trim() : 'User';

  return (
    <ScreenTemplate
      title={title}
      onBack={handleBack}
      backLabel="Back to users"
      footer={
        user ? (
          <View style={styles.footer}>
            <Button
              label="Edit"
              onPress={handleEdit}
              testID="user-detail-edit"
            />
            <Button
              label="Delete"
              variant="danger"
              onPress={handleDelete}
              disabled={isOwner}
              testID="user-detail-delete"
            />
            {isOwner ? (
              <Text style={styles.ownerMessage}>
                You cannot delete your own account
              </Text>
            ) : null}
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
          <Button
            label="Back to users"
            variant="outlined"
            onPress={handleBack}
          />
        </View>
      ) : (
        <UserDetailCard user={user} />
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
  ownerMessage: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
    textAlign: 'center',
  },
});
