import React, { useCallback, useEffect } from 'react';
import {
  NavigationContainer,
  useNavigationContainerRef,
} from '@react-navigation/native';
import settings from '../mocks/settings.json';
import { useOnboarding } from '../onboarding/OnboardingContext';

export const ONBOARDING_ROUTES = [
  'WelcomeEmail',
  'CheckingLink',
  'CreatePassword',
  'YourProfile',
  'YourClub',
  'LinkProblem',
];

export const USERS_ROUTES = [
  'UsersList',
  'AddUser',
  'UserDetail',
  'EditUser',
  'DeleteUser',
];

export function routeForStatus(status) {
  switch (status) {
    case 'checking':
      return {
        name: 'CheckingLink',
        params: { linkKey: settings.openedLink },
      };
    case 'password':
      return { name: 'CreatePassword' };
    case 'profile':
      return { name: 'YourProfile' };
    case 'club':
      return { name: 'YourClub' };
    case 'complete':
      return { name: 'DashboardFirstVisit' };
    case 'email':
    default:
      return { name: 'WelcomeEmail' };
  }
}

export default function OnboardingGuard({ children }) {
  const { status } = useOnboarding();
  const navigationRef = useNavigationContainerRef();

  const enforce = useCallback(() => {
    if (!navigationRef.isReady()) {
      return;
    }

    const currentRoute = navigationRef.getCurrentRoute();

    if (!currentRoute) {
      return;
    }

    if (status !== 'complete' && USERS_ROUTES.includes(currentRoute.name)) {
      navigationRef.reset({
        index: 0,
        routes: [routeForStatus(status)],
      });
      return;
    }

    if (
      status !== 'complete' &&
      !ONBOARDING_ROUTES.includes(currentRoute.name)
    ) {
      navigationRef.reset({
        index: 0,
        routes: [routeForStatus(status)],
      });
    }
  }, [navigationRef, status]);

  useEffect(() => {
    enforce();
  }, [enforce]);

  return (
    <NavigationContainer
      ref={navigationRef}
      onReady={enforce}
      onStateChange={enforce}
    >
      {children}
    </NavigationContainer>
  );
}
