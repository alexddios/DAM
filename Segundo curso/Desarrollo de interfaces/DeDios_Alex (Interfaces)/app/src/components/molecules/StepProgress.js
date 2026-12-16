import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';
import ProgressSegment from '../atoms/ProgressSegment';

export default function StepProgress({ current = 1, total = 3 }) {
  return (
    <View
      style={styles.row}
      accessibilityRole="progressbar"
      accessibilityValue={{ min: 1, max: total, now: current }}
    >
      {Array.from({ length: total }, (_, index) => {
        const position = index + 1;
        let state = 'todo';

        if (position < current) {
          state = 'done';
        } else if (position === current) {
          state = 'current';
        }

        return <ProgressSegment key={position} state={state} />;
      })}
    </View>
  );
}

const styles = StyleSheet.create({
  row: {
    flexDirection: 'row',
    gap: theme.spacing.sm,
  },
});
