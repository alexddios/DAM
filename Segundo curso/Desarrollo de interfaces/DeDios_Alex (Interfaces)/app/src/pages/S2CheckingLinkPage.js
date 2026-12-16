// S2
import React, { useEffect } from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { useNavigation, useRoute } from '@react-navigation/native';
import CenteredMessageTemplate from '../components/templates/CenteredMessageTemplate';
import Spinner from '../components/atoms/Spinner';
import settings from '../mocks/settings.json';
import { checkLoginLink } from '../services/api';
import theme from '../theme';
import { useOnboarding } from '../onboarding/OnboardingContext';

export default function S2CheckingLinkPage() {
  const navigation = useNavigation();
  const route = useRoute();
  const { setStatus, setOwnerEmail } = useOnboarding();
  const linkKey = route.params?.linkKey || settings.openedLink;

  useEffect(() => {
    let active = true;

    setStatus('checking');

    checkLoginLink(linkKey)
      .then((result) => {
        if (!active) {
          return;
        }

        if (result.status === 'valid') {
          setOwnerEmail(result.ownerEmail);
          setStatus('password');
          navigation.replace('CreatePassword', {
            ownerEmail: result.ownerEmail,
          });
          return;
        }

        setStatus('email');
        navigation.replace('LinkProblem', {
          reason: result.status,
          ownerEmail: result.ownerEmail,
        });
      })
      .catch(() => {
        if (!active) {
          return;
        }

        setStatus('email');
        navigation.replace('LinkProblem', { reason: 'invalid' });
      });

    return () => {
      active = false;
    };
  }, [linkKey, navigation, setOwnerEmail, setStatus]);

  return (
    <CenteredMessageTemplate testID="checking-link">
      <View style={styles.content}>
        <Spinner />
        <Text style={styles.message}>Checking your link…</Text>
      </View>
    </CenteredMessageTemplate>
  );
}

const styles = StyleSheet.create({
  content: {
    alignItems: 'center',
    gap: theme.spacing.md,
  },
  message: {
    ...theme.typography.bodyLg,
    color: theme.colors.onSurfaceVariant,
    textAlign: 'center',
  },
});
