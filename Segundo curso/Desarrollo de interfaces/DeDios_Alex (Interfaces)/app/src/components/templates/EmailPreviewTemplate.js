import React from 'react';
import { ScrollView, StyleSheet, Text, View } from 'react-native';
import { SafeAreaView } from 'react-native-safe-area-context';
import theme from '../../theme';
import Divider from '../atoms/Divider';
import Icon from '../atoms/Icon';

export default function EmailPreviewTemplate({
  senderName,
  senderInitials,
  subject,
  receivedTime,
  children,
}) {
  return (
    <SafeAreaView style={styles.safeArea}>
      <View style={styles.topBar}>
        <Text accessibilityRole="header" style={styles.inbox}>
          Inbox
        </Text>
        <Icon
          name="search"
          size={24}
          color={theme.colors.onSurfaceVariant}
        />
      </View>
      <Divider />
      <ScrollView
        style={styles.flex}
        contentContainerStyle={styles.scroll}
      >
        <View style={styles.senderRow}>
          <View style={styles.avatar}>
            <Text style={styles.initials}>{senderInitials}</Text>
          </View>
          <View style={styles.senderInfo}>
            <View style={styles.senderLine}>
              <Text style={styles.senderName}>{senderName}</Text>
              <Text style={styles.time}>{receivedTime}</Text>
            </View>
            <Text style={styles.subject}>{subject}</Text>
          </View>
        </View>
        <Divider />
        <View style={styles.body}>{children}</View>
      </ScrollView>
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  safeArea: {
    flex: 1,
    backgroundColor: theme.colors.surface,
  },
  flex: {
    flex: 1,
  },
  topBar: {
    minHeight: theme.layout.topAppBarHeight,
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    paddingHorizontal: theme.spacing.md,
  },
  inbox: {
    ...theme.typography.titleLg,
    color: theme.colors.onSurface,
  },
  scroll: {
    paddingBottom: theme.spacing.lg,
  },
  senderRow: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    gap: theme.spacing.md,
    padding: theme.spacing.md,
  },
  avatar: {
    width: 40,
    height: 40,
    alignItems: 'center',
    justifyContent: 'center',
    borderRadius: 20,
    backgroundColor: theme.colors.primaryContainer,
  },
  initials: {
    ...theme.typography.labelLg,
    color: theme.colors.onPrimaryContainer,
  },
  senderInfo: {
    flex: 1,
  },
  senderLine: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    gap: theme.spacing.sm,
  },
  senderName: {
    ...theme.typography.titleMd,
    color: theme.colors.onSurface,
    flex: 1,
  },
  time: {
    ...theme.typography.bodySm,
    color: theme.colors.onSurfaceVariant,
  },
  subject: {
    ...theme.typography.bodyMd,
    color: theme.colors.onSurfaceVariant,
    marginTop: theme.spacing.xs,
  },
  body: {
    padding: theme.spacing.lg,
  },
});
