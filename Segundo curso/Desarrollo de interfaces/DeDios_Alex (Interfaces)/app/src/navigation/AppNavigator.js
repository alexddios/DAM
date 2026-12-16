import React from 'react';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import settings from '../mocks/settings.json';
import { useOnboarding } from '../onboarding/OnboardingContext';
import S1WelcomeEmailPage from '../pages/S1WelcomeEmailPage';
import S2CheckingLinkPage from '../pages/S2CheckingLinkPage';
import S3CreatePasswordPage from '../pages/S3CreatePasswordPage';
import S4YourProfilePage from '../pages/S4YourProfilePage';
import S5YourClubPage from '../pages/S5YourClubPage';
import S6DashboardFirstVisitPage from '../pages/S6DashboardFirstVisitPage';
import LinkProblemPage from '../pages/LinkProblemPage';
import UsersListPage from '../pages/UsersListPage';
import AddUserPage from '../pages/AddUserPage';
import UserDetailPage from '../pages/UserDetailPage';
import EditUserPage from '../pages/EditUserPage';
import DeleteUserPage from '../pages/DeleteUserPage';

const Stack = createNativeStackNavigator();

function getInitialRouteName(status) {
  if (settings.startAt === 'welcome') {
    return 'WelcomeEmail';
  }

  if (settings.startAt === 'dashboard') {
    return 'DashboardFirstVisit';
  }

  if (settings.startAt === 'usersList') {
    return 'UsersList';
  }

  switch (status) {
    case 'complete':
      return 'DashboardFirstVisit';
    case 'checking':
      return 'CheckingLink';
    case 'password':
      return 'CreatePassword';
    case 'profile':
      return 'YourProfile';
    case 'club':
      return 'YourClub';
    case 'email':
    default:
      return 'WelcomeEmail';
  }
}

export default function AppNavigator() {
  const { status } = useOnboarding();

  return (
    <Stack.Navigator
      initialRouteName={getInitialRouteName(status)}
      screenOptions={{ headerShown: false }}
    >
      <Stack.Screen name="WelcomeEmail" component={S1WelcomeEmailPage} />
      <Stack.Screen name="CheckingLink" component={S2CheckingLinkPage} />
      <Stack.Screen name="CreatePassword" component={S3CreatePasswordPage} />
      <Stack.Screen name="YourProfile" component={S4YourProfilePage} />
      <Stack.Screen name="YourClub" component={S5YourClubPage} />
      <Stack.Screen
        name="DashboardFirstVisit"
        component={S6DashboardFirstVisitPage}
      />
      <Stack.Screen name="UsersList" component={UsersListPage} />
      <Stack.Screen name="AddUser" component={AddUserPage} />
      <Stack.Screen name="UserDetail" component={UserDetailPage} />
      <Stack.Screen name="EditUser" component={EditUserPage} />
      <Stack.Screen name="DeleteUser" component={DeleteUserPage} />
      <Stack.Screen name="LinkProblem" component={LinkProblemPage} />
    </Stack.Navigator>
  );
}
