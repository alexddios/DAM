import React from 'react';
import { StyleSheet, View } from 'react-native';
import theme from '../../theme';

export default function Divider({ style }) {
  return <View style={[styles.divider, style]} />;
}

const styles = StyleSheet.create({
  divider: {
    height: 1,
    backgroundColor: theme.colors.outlineVariant,
  },
});
