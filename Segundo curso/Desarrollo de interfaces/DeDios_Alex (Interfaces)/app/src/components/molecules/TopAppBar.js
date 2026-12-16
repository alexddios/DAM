import React from 'react';
import { Pressable, StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import Divider from '../atoms/Divider';
import Icon from '../atoms/Icon';

export default function TopAppBar({
  title,
  onBack,
  backLabel,
  backTestID,
}) {
  return (
    <View style={styles.wrapper}>
      <View style={styles.bar}>
        {onBack ? (
          <Pressable
            onPress={onBack}
            accessibilityRole="button"
            accessibilityLabel={backLabel || 'Back'}
            testID={backTestID}
            hitSlop={theme.spacing.sm}
            style={({ pressed }) => [
              styles.backButton,
              pressed && styles.pressed,
            ]}
          >
            <Icon
              name="arrow-back"
              size={24}
              color={theme.colors.onSurface}
            />
            {backLabel ? (
              <Text style={styles.backLabel}>{backLabel}</Text>
            ) : null}
          </Pressable>
        ) : null}
        <Text
          accessibilityRole="header"
          style={[styles.title, onBack && styles.titleWithBack]}
        >
          {title}
        </Text>
      </View>
      <Divider />
    </View>
  );
}

const styles = StyleSheet.create({
  wrapper: {
    backgroundColor: theme.colors.surface,
  },
  bar: {
    minHeight: theme.layout.topAppBarHeight,
    justifyContent: 'center',
    paddingHorizontal: theme.spacing.md,
    paddingVertical: theme.spacing.sm,
  },
  backButton: {
    alignSelf: 'flex-start',
    flexDirection: 'row',
    alignItems: 'center',
    minHeight: theme.layout.minTouchTarget,
    minWidth: theme.layout.minTouchTarget,
    paddingVertical: theme.spacing.xs,
    marginBottom: theme.spacing.xs,
  },
  pressed: {
    opacity: 0.7,
  },
  backLabel: {
    ...theme.typography.labelLg,
    color: theme.colors.onSurface,
    marginLeft: theme.spacing.xs,
  },
  title: {
    ...theme.typography.titleLg,
    color: theme.colors.onSurface,
  },
  titleWithBack: {
    marginTop: theme.spacing.xs,
  },
});
