export const colors = {
  primary: '#0B3D91',
  onPrimary: '#FFFFFF',
  primaryContainer: '#D8E2FF',
  onPrimaryContainer: '#002A6E',
  secondary: '#625B71',
  onSecondary: '#FFFFFF',
  secondaryContainer: '#E8DEF8',
  onSecondaryContainer: '#4A4458',
  tertiary: '#7D5260',
  onTertiary: '#FFFFFF',
  error: '#B3261E',
  onError: '#FFFFFF',
  errorContainer: '#F9DEDC',
  onErrorContainer: '#8C1D18',
  success: '#2E7D32',
  surface: '#FEF7FF',
  onSurface: '#1D1B20',
  surfaceContainer: '#F3EDF7',
  onSurfaceVariant: '#49454F',
  outline: '#79747E',
  outlineVariant: '#CAC4D0',
};

export const typography = {
  headlineLg: {
    fontFamily: 'Roboto_400Regular',
    fontSize: 32,
    fontWeight: '400',
    lineHeight: 40,
  },
  headlineSm: {
    fontFamily: 'Roboto_400Regular',
    fontSize: 24,
    fontWeight: '400',
    lineHeight: 32,
  },
  titleLg: {
    fontFamily: 'Roboto_400Regular',
    fontSize: 22,
    fontWeight: '400',
    lineHeight: 28,
  },
  titleMd: {
    fontFamily: 'Roboto_500Medium',
    fontSize: 16,
    fontWeight: '500',
    lineHeight: 24,
    letterSpacing: 0.15,
  },
  bodyLg: {
    fontFamily: 'Roboto_400Regular',
    fontSize: 16,
    fontWeight: '400',
    lineHeight: 24,
    letterSpacing: 0.5,
  },
  bodyMd: {
    fontFamily: 'Roboto_400Regular',
    fontSize: 14,
    fontWeight: '400',
    lineHeight: 20,
    letterSpacing: 0.25,
  },
  bodySm: {
    fontFamily: 'Roboto_400Regular',
    fontSize: 12,
    fontWeight: '400',
    lineHeight: 16,
    letterSpacing: 0.4,
  },
  labelLg: {
    fontFamily: 'Roboto_500Medium',
    fontSize: 14,
    fontWeight: '500',
    lineHeight: 20,
    letterSpacing: 0.1,
  },
  labelMd: {
    fontFamily: 'Roboto_500Medium',
    fontSize: 12,
    fontWeight: '500',
    lineHeight: 16,
    letterSpacing: 0.5,
  },
};

export const spacing = {
  xs: 4,
  sm: 8,
  md: 16,
  lg: 24,
  xl: 32,
  xxl: 48,
  marginMobile: 16,
  marginDesktop: 24,
  formMaxWidth: 480,
  contentMaxWidth: 1200,
};

export const radius = {
  none: 0,
  xs: 4,
  sm: 8,
  md: 12,
  lg: 16,
  xl: 28,
  full: 9999,
};

export const layout = {
  minTouchTarget: 48,
  topAppBarHeight: 64,
  fieldHeight: 56,
  buttonHeight: 40,
  screenMaxWidth: 1200,
};

const theme = {
  colors,
  typography,
  spacing,
  radius,
  layout,
};

export default theme;
