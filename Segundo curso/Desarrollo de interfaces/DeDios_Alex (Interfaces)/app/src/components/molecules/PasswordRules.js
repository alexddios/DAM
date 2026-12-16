import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Icon from '../atoms/Icon';

export default function PasswordRules({ rules = [] }) {
  return (
    <View style={styles.box}>
      <Text style={styles.title}>Password rules:</Text>
      <View style={styles.list}>
        {rules.map((rule) => {
          const color = rule.met ? theme.colors.primary : theme.colors.error;

          return (
            <View key={rule.key} style={styles.row}>
              <Icon
                name={rule.met ? 'check-circle' : 'cancel'}
                size={16}
                color={color}
              />
              <Text style={[styles.rule, { color }]}>{rule.label}</Text>
            </View>
          );
        })}
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  box: {
    backgroundColor: theme.colors.surfaceContainer,
    borderRadius: theme.radius.sm,
    padding: theme.spacing.md,
    marginBottom: theme.spacing.md,
  },
  title: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurface,
    marginBottom: theme.spacing.sm,
  },
  list: {
    gap: theme.spacing.xs,
  },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: theme.spacing.sm,
  },
  rule: {
    ...theme.typography.bodySm,
    flex: 1,
  },
});
