import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Button from '../atoms/Button';
import ClubSummaryCard from '../molecules/ClubSummaryCard';
import StatusIcon from '../molecules/StatusIcon';

export default function FirstVisitDashboard({
  clubName,
  city,
  postalCode,
  onAddUsers,
}) {
  return (
    <View style={styles.container}>
      <View style={styles.hero}>
        <StatusIcon variant="success" />
        <Text style={styles.title}>Your club is ready</Text>
        <Text style={styles.subtitle}>Club setup complete</Text>
      </View>
      <View style={styles.card}>
        <ClubSummaryCard
          name={clubName}
          city={city}
          postalCode={postalCode}
        />
      </View>
      <View style={styles.spacer} />
      <Button
        label="Add your first users"
        onPress={onAddUsers}
        style={styles.action}
        testID="add-first-users"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    width: '100%',
  },
  hero: {
    alignItems: 'center',
    marginTop: theme.spacing.xl,
  },
  title: {
    ...theme.typography.headlineSm,
    color: theme.colors.onSurface,
    textAlign: 'center',
    marginTop: theme.spacing.lg,
  },
  subtitle: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    textAlign: 'center',
    marginTop: theme.spacing.sm,
  },
  card: {
    marginTop: theme.spacing.xl,
  },
  spacer: {
    flex: 1,
    minHeight: theme.spacing.lg,
  },
  action: {
    width: '100%',
    marginTop: theme.spacing.lg,
  },
});
