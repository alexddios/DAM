// S1
import React from 'react';
import { useNavigation } from '@react-navigation/native';
import EmailPreviewTemplate from '../components/templates/EmailPreviewTemplate';
import WelcomeEmailBody from '../components/organisms/WelcomeEmailBody';
import identity from '../mocks/identity.json';
import welcomeEmail from '../mocks/welcomeEmail.json';
import settings from '../mocks/settings.json';
import { useOnboarding } from '../onboarding/OnboardingContext';

export default function S1WelcomeEmailPage() {
  const navigation = useNavigation();
  const { setStatus } = useOnboarding();

  function handleOpenLink() {
    setStatus('checking');
    navigation.navigate('CheckingLink', { linkKey: settings.openedLink });
  }

  return (
    <EmailPreviewTemplate
      senderName={welcomeEmail.sender}
      senderInitials={welcomeEmail.senderInitials}
      subject={welcomeEmail.subject}
      receivedTime={welcomeEmail.receivedTime}
    >
      <WelcomeEmailBody
        greeting={`Hello ${identity.firstName},`}
        paragraphs={welcomeEmail.paragraphs}
        validityNote={welcomeEmail.validityNote}
        ctaLabel={welcomeEmail.ctaLabel}
        onOpenLink={handleOpenLink}
      />
    </EmailPreviewTemplate>
  );
}
