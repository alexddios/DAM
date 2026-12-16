import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';

export default function ProgressSegment({ state = 'todo' }) {
  return (
    <View
      style={[
        styles.segment,
        state === 'todo' ? styles.todo : styles.active,
      ]}
    />
  );
}

const styles = StyleSheet.create({
  segment: {
    flex: 1,
    height: 4,
    borderRadius: theme.radius.full,
  },
  active: {
    backgroundColor: theme.colors.primary,
  },
  todo: {
    backgroundColor: theme.colors.outlineVariant,
  },
});
