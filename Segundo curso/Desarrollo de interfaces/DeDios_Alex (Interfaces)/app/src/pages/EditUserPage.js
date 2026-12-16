// S4, E3, E4, E5, E6, E7, E8
import React, { useCallback, useRef, useState } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { useFocusEffect, useNavigation, useRoute } from '@react-navigation/native';
import theme from '../theme';
import Button from '../components/atoms/Button';
import Spinner from '../components/atoms/Spinner';
import Banner from '../components/molecules/Banner';
import UserForm from '../components/organisms/UserForm';
import ScreenTemplate from '../components/templates/ScreenTemplate';
import { getUser, getUsersSnapshot, updateUser } from '../services/api';
import { validateUserForm } from '../utils/validators';

const OWNER_USER_ID = 'u1';
const FIELD_ORDER = ['firstName', 'lastName', 'email', 'phone', 'role'];

const EMPTY_FORM = {
  firstName: '',
  lastName: '',
  email: '',
  phone: '',
  role: '',
};

export default function EditUserPage() {
  const navigation = useNavigation();
  const route = useRoute();
  const { userId } = route.params || {};
  const [values, setValues] = useState(EMPTY_FORM);
  const [errors, setErrors] = useState({});
  const [saveError, setSaveError] = useState('');
  const [saving, setSaving] = useState(false);
  const [loading, setLoading] = useState(true);
  const [notFound, setNotFound] = useState(false);
  const refs = {
    firstName: useRef(null),
    lastName: useRef(null),
    email: useRef(null),
    phone: useRef(null),
  };

  const loadUser = useCallback(async () => {
    setLoading(true);
    setNotFound(false);

    try {
      const result = await getUser(userId);

      if (!result) {
        setNotFound(true);
        return;
      }

      setValues({
        firstName: result.firstName || '',
        lastName: result.lastName || '',
        email: result.email || '',
        phone: result.phone || '',
        role: result.role || '',
      });
    } catch (error) {
      setNotFound(true);
    } finally {
      setLoading(false);
    }
  }, [userId]);

  useFocusEffect(
    useCallback(() => {
      loadUser();
    }, [loadUser]),
  );

  function handleChangeField(field, value) {
    if (userId === OWNER_USER_ID && field === 'role') {
      return;
    }

    setValues((previous) => ({ ...previous, [field]: value }));

    if (errors[field]) {
      setErrors((previous) => ({ ...previous, [field]: undefined }));
    }
  }

  function focusFirstError(nextErrors) {
    const firstField = FIELD_ORDER.find((field) => nextErrors[field]);

    if (firstField && refs[firstField] && refs[firstField].current) {
      refs[firstField].current.focus();
    }
  }

  async function handleSubmit() {
    setSaveError('');
    const users = await getUsersSnapshot();
    const nextErrors = validateUserForm(values, { users, currentUserId: userId });
    setErrors(nextErrors);

    if (Object.keys(nextErrors).length > 0) {
      focusFirstError(nextErrors);
      return;
    }

    setSaving(true);

    try {
      await updateUser(userId, values);
      navigation.reset({
        index: 0,
        routes: [{ name: 'UsersList', params: { successMessage: 'Changes saved' } }],
      });
    } catch (error) {
      setSaveError('We could not save the user. Your data is safe.');
      setSaving(false);
    }
  }

  function handleCancel() {
    navigation.goBack();
  }

  const isOwner = userId === OWNER_USER_ID;

  return (
    <ScreenTemplate
      title="Edit user"
      banner={
        saveError ? <Banner variant="error" message={saveError} /> : null
      }
      footer={
        !loading && !notFound ? (
          <View style={styles.footer}>
            <Button
              label="Cancel"
              variant="text"
              onPress={handleCancel}
              disabled={saving}
              testID="edit-user-cancel"
            />
            <Button
              label={saveError ? 'Try again' : 'Save changes'}
              onPress={handleSubmit}
              disabled={saving}
              testID="edit-user-submit"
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
        <UserForm
          values={values}
          errors={errors}
          onChangeField={handleChangeField}
          refs={refs}
          roleDisabled={isOwner}
          roleHelperText={isOwner ? 'Your admin role cannot be changed' : undefined}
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
  footer: {
    gap: theme.spacing.sm,
  },
});
