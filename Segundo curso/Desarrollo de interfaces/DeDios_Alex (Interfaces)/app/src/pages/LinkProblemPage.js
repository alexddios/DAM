// E1, E1b, E2, E2b, E3, E3b
import React, { useRef, useState } from 'react';
import { AccessibilityInfo } from 'react-native';
import { useRoute } from '@react-navigation/native';
import CenteredMessageTemplate from '../components/templates/CenteredMessageTemplate';
import LinkProblemPanel from '../components/organisms/LinkProblemPanel';
import LinkSentPanel from '../components/organisms/LinkSentPanel';
import { requestNewLink } from '../services/api';
import { isEmailValid, isRequired } from '../utils/validators';

export default function LinkProblemPage() {
  const route = useRoute();
  const reason = route.params?.reason || 'invalid';
  const ownerEmail = route.params?.ownerEmail || '';
  const [mode, setMode] = useState('problem');
  const [email, setEmail] = useState(ownerEmail);
  const [emailError, setEmailError] = useState('');
  const [sentMessage, setSentMessage] = useState('');
  const emailRef = useRef(null);

  function handleChangeEmail(value) {
    setEmail(value);

    if (emailError) {
      setEmailError('');
    }
  }

  async function handleSend() {
    let targetEmail = ownerEmail;

    if (reason === 'invalid') {
      if (!isRequired(email) || !isEmailValid(email)) {
        setEmailError('Enter a valid email address');
        setTimeout(() => {
          if (emailRef.current) {
            emailRef.current.focus();
          }
        }, 0);
        return;
      }

      targetEmail = email;
    }

    const result = await requestNewLink({ email: targetEmail });
    const message = `We have sent a new link to ${result.maskedEmail}`;

    setSentMessage(message);
    setMode('sent');
    AccessibilityInfo.announceForAccessibility(message);
  }

  if (mode === 'sent') {
    return (
      <CenteredMessageTemplate testID="link-problem-sent">
        <LinkSentPanel message={sentMessage} />
      </CenteredMessageTemplate>
    );
  }

  return (
    <CenteredMessageTemplate testID="link-problem">
      <LinkProblemPanel
        reason={reason}
        email={email}
        emailError={emailError}
        onChangeEmail={handleChangeEmail}
        onBlurEmail={() => {}}
        emailRef={emailRef}
        onSend={handleSend}
        onContactSupport={() => {}}
      />
    </CenteredMessageTemplate>
  );
}
