// S3, E4, E5
import React, { useEffect, useState } from 'react';
import { useNavigation, useRoute } from '@react-navigation/native';
import OnboardingStepTemplate from '../components/templates/OnboardingStepTemplate';
import PasswordSetupForm from '../components/organisms/PasswordSetupForm';
import { isPasswordValid, passwordRules } from '../utils/validators';
import { useOnboarding } from '../onboarding/OnboardingContext';

const RULE_LABELS = {
  minLength: 'min. 8 characters',
  uppercase: 'one uppercase letter',
  number: 'one number',
};

export default function S3CreatePasswordPage() {
  const navigation = useNavigation();
  const route = useRoute();
  const {
    draft,
    ownerEmail,
    setOwnerEmail,
    setStatus,
    updatePassword,
  } = useOnboarding();
  const [repeatPassword, setRepeatPassword] = useState('');

  useEffect(() => {
    if (route.params?.ownerEmail && route.params.ownerEmail !== ownerEmail) {
      setOwnerEmail(route.params.ownerEmail);
    }

    setStatus('password');
  }, [ownerEmail, route.params?.ownerEmail, setOwnerEmail, setStatus]);

  const password = draft.password;
  const rulesByKey = passwordRules(password);
  const rules = Object.keys(RULE_LABELS).map((key) => ({
    key,
    label: RULE_LABELS[key],
    met: rulesByKey[key],
  }));
  const passwordError =
    password.length > 0 && !isPasswordValid(password)
      ? 'Does not meet the password rules'
      : '';
  const repeatError =
    repeatPassword.length > 0 && repeatPassword !== password
      ? 'Passwords do not match'
      : '';
  const canContinue =
    isPasswordValid(password) &&
    repeatPassword.length > 0 &&
    repeatPassword === password;

  function handleChangePassword(value) {
    updatePassword(value);
  }

  function handleContinue() {
    if (!canContinue) {
      return;
    }

    setStatus('profile');
    navigation.navigate('YourProfile');
  }

  return (
    <OnboardingStepTemplate
      title="Create your password"
      step={1}
      totalSteps={3}
      primaryAction={{
        label: 'Continue',
        onPress: handleContinue,
        disabled: !canContinue,
        testID: 'password-continue',
      }}
    >
      <PasswordSetupForm
        email={ownerEmail || route.params?.ownerEmail || ''}
        password={password}
        repeatPassword={repeatPassword}
        passwordError={passwordError}
        repeatError={repeatError}
        rules={rules}
        onChangePassword={handleChangePassword}
        onChangeRepeat={setRepeatPassword}
        onBlurPassword={() => {}}
        onBlurRepeat={() => {}}
      />
    </OnboardingStepTemplate>
  );
}
