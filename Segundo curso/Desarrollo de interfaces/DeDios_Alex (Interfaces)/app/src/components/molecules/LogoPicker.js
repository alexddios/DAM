import React from 'react';
import { Image, Pressable, StyleSheet, Text, View } from 'react-native';
import theme from '../../theme';
import FieldLabel from '../atoms/FieldLabel';
import FieldMessage from '../atoms/FieldMessage';
import Icon from '../atoms/Icon';
import IconButton from './IconButton';

export default function LogoPicker({
  fileName,
  previewUri,
  error,
  onPick,
  onRemove,
  inputRef,
  nativeID,
}) {
  return (
    <View style={styles.container}>
      <FieldLabel label="Logo (optional)" />
      <View style={styles.row}>
        <Pressable
          ref={inputRef}
          onPress={onPick}
          accessibilityRole="button"
          accessibilityLabel="Choose logo file"
          hitSlop={4}
          style={({ pressed }) => [
            styles.box,
            error && styles.boxError,
            pressed && styles.pressed,
          ]}
        >
          {previewUri ? (
            <Image source={{ uri: previewUri }} style={styles.thumbnail} />
          ) : (
            <Icon
              name="upload-file"
              size={24}
              color={theme.colors.onSurfaceVariant}
            />
          )}
          <Text style={styles.fileName} numberOfLines={1}>
            {fileName || 'Choose file'}
          </Text>
        </Pressable>
        {fileName ? (
          <IconButton
            name="close"
            onPress={onRemove}
            accessibilityLabel="Remove logo"
            style={styles.remove}
          />
        ) : null}
      </View>
      <FieldMessage
        message={error}
        variant="error"
        nativeID={nativeID}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    marginBottom: theme.spacing.md,
  },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  box: {
    flex: 1,
    minHeight: theme.layout.fieldHeight,
    flexDirection: 'row',
    alignItems: 'center',
    gap: theme.spacing.sm,
    borderRadius: theme.radius.xs,
    borderWidth: 1,
    borderColor: theme.colors.outline,
    backgroundColor: theme.colors.surface,
    paddingHorizontal: theme.spacing.md,
  },
  boxError: {
    borderColor: theme.colors.error,
  },
  pressed: {
    opacity: 0.8,
  },
  thumbnail: {
    width: 40,
    height: 40,
    borderRadius: theme.radius.sm,
  },
  fileName: {
    ...theme.typography.bodyLg,
    color: theme.colors.onSurface,
    flex: 1,
  },
  remove: {
    marginLeft: theme.spacing.sm,
  },
});
