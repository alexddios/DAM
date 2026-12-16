// S4, E6, E7
import React, { useEffect, useRef, useState } from 'react';
import { useNavigation } from '@react-navigation/native';
import OnboardingStepTemplate from '../components/templates/OnboardingStepTemplate';
import ProfileForm from '../components/organisms/ProfileForm';
import { isPhoneValid, isRequired } from '../utils/validators';
import { useOnboarding } from '../onboarding/OnboardingContext';

const FIELD_ORDER = ['firstName', 'lastName', 'phone'];

export default function S4YourProfilePage() {
  const navigation = useNavigation();
  const { draft, setStatus, updateProfile } = useOnboarding();
  const [errors, setErrors] = useState({});
  const refs = {
    firstName: useRef(null),
    lastName: useRef(null),
    phone: useRef(null),
  };

  useEffect(() => {
    setStatus('profile');
  }, [setStatus]);

  function handleChangeField(field, value) {
    updateProfile({ [field]: value });

    if (errors[field]) {
      setErrors((previous) => ({ ...previous, [field]: undefined }));
    }
  }

  function validate() {
    const nextErrors = {};

    if (!isRequired(draft.firstName)) {
      nextErrors.firstName = 'This field is required';
    }

    if (!isRequired(draft.lastName)) {
      nextErrors.lastName = 'This field is required';
    }

    if (isRequired(draft.phone) && !isPhoneValid(draft.phone)) {
      nextErrors.phone = 'Enter a valid phone number';
    }

    return nextErrors;
  }

  function focusFirstError(nextErrors) {
    const field = FIELD_ORDER.find((name) => nextErrors[name]);

    if (!field) {
      return;
    }

    setTimeout(() => {
      const input = refs[field].current;

      if (input) {
        input.focus();
      }
    }, 0);
  }

  function handleContinue() {
    const nextErrors = validate();
    setErrors(nextErrors);

    if (Object.keys(nextErrors).length > 0) {
      focusFirstError(nextErrors);
      return;
    }

    setStatus('profile');
    navigation.navigate('YourClub');
  }

  function handleBack() {
    setStatus('password');
    navigation.navigate('CreatePassword');
  }

  return (
    <OnboardingStepTemplate
      title="Your profile"
      step={2}
      totalSteps={3}
      primaryAction={{
        label: 'Continue',
        onPress: handleContinue,
        testID: 'profile-continue',
      }}
      secondaryAction={{
        label: 'Back',
        onPress: handleBack,
      }}
    >
      <ProfileForm
        firstName={draft.firstName}
        lastName={draft.lastName}
        phone={draft.phone}
        errors={errors}
        onChangeField={handleChangeField}
        onBlurField={() => {}}
        refs={refs}
      />
    </OnboardingStepTemplate>
  );
}
