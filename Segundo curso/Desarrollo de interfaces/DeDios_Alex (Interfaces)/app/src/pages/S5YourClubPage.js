// S5, E8, E9, E10, E11, E12
import React, { useEffect, useRef, useState } from 'react';
import { AccessibilityInfo } from 'react-native';
import { useNavigation } from '@react-navigation/native';
import * as DocumentPicker from 'expo-document-picker';
import OnboardingStepTemplate from '../components/templates/OnboardingStepTemplate';
import ClubForm from '../components/organisms/ClubForm';
import Banner from '../components/molecules/Banner';
import clubSeed from '../mocks/club.json';
import settings from '../mocks/settings.json';
import { saveClub } from '../services/api';
import {
  MAX_LOGO_BYTES,
  isEmailValid,
  isLogoValid,
  isPostalCodeValid,
  isRequired,
} from '../utils/validators';
import { useOnboarding } from '../onboarding/OnboardingContext';

const FIELD_ORDER = ['name', 'city', 'address', 'postalCode', 'contactEmail'];
const SAVE_ERROR = 'We could not save your club. Your data is safe.';
const LOGO_ERROR = 'The logo must be an image smaller than 2 MB';

// The seed email is filled only the first time S5 is opened. The flag lives
// outside the component so going back to S4 and returning does not refill an
// email the owner cleared on purpose.
let contactEmailSeeded = false;

export default function S5YourClubPage() {
  const navigation = useNavigation();
  const {
    draft,
    status,
    completeOnboarding,
    setStatus,
    updateClub,
  } = useOnboarding();
  const [errors, setErrors] = useState({});
  const [saving, setSaving] = useState(false);
  const [saveError, setSaveError] = useState('');
  const [saveSucceeded, setSaveSucceeded] = useState(false);
  const refs = {
    name: useRef(null),
    city: useRef(null),
    address: useRef(null),
    postalCode: useRef(null),
    contactEmail: useRef(null),
    logo: useRef(null),
  };
  const club = draft.club;

  useEffect(() => {
    setStatus('club');

    if (!contactEmailSeeded) {
      contactEmailSeeded = true;

      const isFreshClub =
        !club.name && !club.city && !club.address && !club.postalCode && !club.logo;

      if (!club.contactEmail && isFreshClub) {
        updateClub({ contactEmail: clubSeed.contactEmail });
      }
    }
  }, []);

  useEffect(() => {
    if (saveSucceeded && status === 'complete') {
      navigation.replace('DashboardFirstVisit');
    }
  }, [navigation, saveSucceeded, status]);

  function handleChangeField(field, value) {
    updateClub({ [field]: value });

    if (errors[field]) {
      setErrors((previous) => ({ ...previous, [field]: undefined }));
    }
  }

  function handleRemoveLogo() {
    updateClub({ logo: null });
    setErrors((previous) => ({ ...previous, logo: undefined }));
  }

  async function handlePickLogo() {
    try {
      const result = await DocumentPicker.getDocumentAsync({
        type: '*/*',
        copyToCacheDirectory: true,
        multiple: false,
      });

      if (result.canceled) {
        return;
      }

      const asset = result.assets[0];
      const picked = {
        uri: asset.uri,
        name: asset.name,
        fileName: asset.name,
        size: asset.size || 0,
        mimeType: asset.mimeType || 'application/octet-stream',
      };

      if (settings.logoProblem === 'tooLarge') {
        picked.size = MAX_LOGO_BYTES + 1;
      }

      if (settings.logoProblem === 'notImage') {
        picked.mimeType = 'application/pdf';
      }

      updateClub({ logo: picked });

      if (!isLogoValid(picked)) {
        setErrors((previous) => ({ ...previous, logo: LOGO_ERROR }));
        AccessibilityInfo.announceForAccessibility(LOGO_ERROR);
        return;
      }

      setErrors((previous) => ({ ...previous, logo: undefined }));
    } catch (error) {
      // If the picker cannot open, the optional logo stays as it was.
    }
  }

  function validate() {
    const nextErrors = {};

    if (!isRequired(club.name)) {
      nextErrors.name = 'This field is required';
    }

    if (!isRequired(club.city)) {
      nextErrors.city = 'This field is required';
    }

    if (!isRequired(club.address)) {
      nextErrors.address = 'This field is required';
    }

    if (!isRequired(club.postalCode)) {
      nextErrors.postalCode = 'This field is required';
    } else if (!isPostalCodeValid(club.postalCode)) {
      nextErrors.postalCode = 'Enter a valid postal code';
    }

    if (!isRequired(club.contactEmail) || !isEmailValid(club.contactEmail)) {
      nextErrors.contactEmail = 'Enter a valid email address';
    }

    if (club.logo && !isLogoValid(club.logo)) {
      nextErrors.logo = LOGO_ERROR;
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

  async function persistClub() {
    setSaving(true);
    setSaveError('');

    try {
      await saveClub(club);
      setSaving(false);
      completeOnboarding();
      setSaveSucceeded(true);
    } catch (error) {
      setSaving(false);
      setSaveError(SAVE_ERROR);
      AccessibilityInfo.announceForAccessibility(SAVE_ERROR);
    }
  }

  function handleFinish() {
    const nextErrors = validate();
    setErrors(nextErrors);

    if (Object.keys(nextErrors).length > 0) {
      focusFirstError(nextErrors);

      if (nextErrors.logo) {
        AccessibilityInfo.announceForAccessibility(nextErrors.logo);
      }

      return;
    }

    persistClub();
  }

  function handleBack() {
    setStatus('profile');
    navigation.navigate('YourProfile');
  }

  return (
    <OnboardingStepTemplate
      title="Your club"
      step={3}
      totalSteps={3}
      banner={
        saveError ? (
          <Banner
            variant="error"
            message={saveError}
            nativeID="club-save-error"
          />
        ) : null
      }
      primaryAction={{
        label: saveError ? 'Try again' : 'Finish setup',
        onPress: handleFinish,
        disabled: saving,
        testID: 'club-finish',
      }}
      secondaryAction={
        saving
          ? undefined
          : {
              label: 'Back',
              onPress: handleBack,
            }
      }
    >
      <ClubForm
        clubName={club.name}
        city={club.city}
        address={club.address}
        postalCode={club.postalCode}
        contactEmail={club.contactEmail}
        logo={club.logo}
        errors={errors}
        onChangeField={handleChangeField}
        onBlurField={() => {}}
        onPickLogo={handlePickLogo}
        onRemoveLogo={handleRemoveLogo}
        refs={refs}
      />
    </OnboardingStepTemplate>
  );
}
