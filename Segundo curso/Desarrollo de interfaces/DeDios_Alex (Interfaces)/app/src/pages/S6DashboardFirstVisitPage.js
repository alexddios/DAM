// S6
import React, { useEffect, useState } from 'react';
import { StyleSheet, View } from 'react-native';
import DashboardTemplate from '../components/templates/DashboardTemplate';
import FirstVisitDashboard from '../components/organisms/FirstVisitDashboard';
import Spinner from '../components/atoms/Spinner';
import { getClub } from '../services/api';
import theme from '../theme';

export default function S6DashboardFirstVisitPage({ navigation }) {
  const [club, setClub] = useState(null);

  useEffect(() => {
    let active = true;

    getClub().then((savedClub) => {
      if (active) {
        setClub(savedClub);
      }
    });

    return () => {
      active = false;
    };
  }, []);

  return (
    <DashboardTemplate title="Club Manager">
      {club ? (
        <FirstVisitDashboard
          clubName={club.name}
          city={club.city}
          postalCode={club.postalCode}
          onAddUsers={() => navigation.navigate('UsersList')}
        />
      ) : (
        <View style={styles.loading}>
          <Spinner />
        </View>
      )}
    </DashboardTemplate>
  );
}

const styles = StyleSheet.create({
  loading: {
    flex: 1,
    alignItems: 'center',
    paddingTop: theme.spacing.xl,
  },
});
