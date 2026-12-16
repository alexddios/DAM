// S2, E3, E4, E5, E6, E7, E8
import React, { useRef, useState } from 'react';
import { StyleSheet, View } from 'react-native';
import { useNavigation } from '@react-navigation/native';
import theme from '../theme';
import Button from '../components/atoms/Button';
import Banner from '../components/molecules/Banner';
import UserForm from '../components/organisms/UserForm';
import ScreenTemplate from '../components/templates/ScreenTemplate';
import { createUser, getUsersSnapshot } from '../services/api';
import { validateUserForm } from '../utils/validators';

const EMPTY_FORM = {
  firstName: '',
  lastName: '',
  email: '',
  phone: '',
  role: '',
};

const FIELD_ORDER = ['firstName', 'lastName', 'email', 'phone', 'role'];

export default function AddUserPage() {
  const navigation = useNavigation();
  const [values, setValues] = useState(EMPTY_FORM);
  const [errors, setErrors] = useState({});
  const [saveError, setSaveError] = useState('');
  const [saving, setSaving] = useState(false);
  const refs = {
    firstName: useRef(null),
    lastName: useRef(null),
    email: useRef(null),
    phone: useRef(null),
  };

  function handleChangeField(field, value) {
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
    const nextErrors = validateUserForm(values, { users });
    setErrors(nextErrors);

    if (Object.keys(nextErrors).length > 0) {
      focusFirstError(nextErrors);
      return;
    }

    setSaving(true);

    try {
      await createUser(values);
      navigation.reset({
        index: 0,
        routes: [{ name: 'UsersList', params: { successMessage: 'User created' } }],
      });
    } catch (error) {
      setSaveError('We could not save the user. Your data is safe.');
      setSaving(false);
    }
  }

  function handleCancel() {
    navigation.goBack();
  }

  return (
    <ScreenTemplate
      title="Add user"
      banner={
        saveError ? <Banner variant="error" message={saveError} /> : null
      }
      footer={
        <View style={styles.footer}>
          <Button
            label="Cancel"
            variant="text"
            onPress={handleCancel}
            disabled={saving}
            testID="add-user-cancel"
          />
          <Button
            label={saveError ? 'Try again' : 'Create user'}
            onPress={handleSubmit}
            disabled={saving}
            testID="add-user-submit"
          />
        </View>
      }
    >
      <UserForm
        values={values}
        errors={errors}
        onChangeField={handleChangeField}
        refs={refs}
      />
    </ScreenTemplate>
  );
}

const styles = StyleSheet.create({
  footer: {
    gap: theme.spacing.sm,
  },
});
