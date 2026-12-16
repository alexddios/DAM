export const MAX_LOGO_BYTES = 2 * 1024 * 1024;

export function isRequired(value) {
  return typeof value === 'string' && value.trim().length > 0;
}

export function passwordRules(password) {
  const value = typeof password === 'string' ? password : '';

  return {
    minLength: value.length >= 8,
    uppercase: /[A-Z]/.test(value),
    number: /[0-9]/.test(value),
  };
}

export function isPasswordValid(password) {
  const rules = passwordRules(password);
  return rules.minLength && rules.uppercase && rules.number;
}

export function isEmailValid(email) {
  if (typeof email !== 'string') {
    return false;
  }

  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.trim());
}

export function isPhoneValid(phone) {
  if (typeof phone !== 'string' || phone.trim().length === 0) {
    return true;
  }

  const value = phone.trim();

  if (!/^\+?[0-9\s()-]+$/.test(value)) {
    return false;
  }

  const digits = value.replace(/\D/g, '');
  return digits.length >= 7 && digits.length <= 15;
}

export function isPostalCodeValid(postalCode) {
  if (typeof postalCode !== 'string') {
    return false;
  }

  return /^[0-9]{5}$/.test(postalCode.trim());
}

export function isLogoValid(file) {
  if (!file) {
    return true;
  }

  const mimeType = file.mimeType || file.type || '';
  const size = typeof file.size === 'number' ? file.size : 0;

  return mimeType.startsWith('image/') && size <= MAX_LOGO_BYTES;
}

export function normalizeEmail(email) {
  if (typeof email !== 'string') {
    return '';
  }

  return email.trim().toLowerCase();
}

export function isEmailUnique(email, users = [], currentUserId) {
  const normalized = normalizeEmail(email);

  if (!normalized) {
    return true;
  }

  return !users.some((user) => {
    if (!user) {
      return false;
    }

    if (currentUserId && user.id === currentUserId) {
      return false;
    }

    return normalizeEmail(user.email) === normalized;
  });
}

export function validateUserForm(values = {}, options = {}) {
  const errors = {};
  const users = Array.isArray(options.users) ? options.users : [];
  const currentUserId = options.currentUserId;
  const firstName = typeof values.firstName === 'string' ? values.firstName : '';
  const lastName = typeof values.lastName === 'string' ? values.lastName : '';
  const email = typeof values.email === 'string' ? values.email : '';
  const phone = typeof values.phone === 'string' ? values.phone : '';
  const role = typeof values.role === 'string' ? values.role : '';

  if (!isRequired(firstName)) {
    errors.firstName = 'This field is required';
  }

  if (!isRequired(lastName)) {
    errors.lastName = 'This field is required';
  }

  if (!isRequired(email) || !isEmailValid(email)) {
    errors.email = 'Enter a valid email address';
  } else if (!isEmailUnique(email, users, currentUserId)) {
    errors.email = 'A user with this email already exists';
  }

  if (isRequired(phone) && !isPhoneValid(phone)) {
    errors.phone = 'Enter a valid phone number';
  }

  if (!isRequired(role)) {
    errors.role = 'Choose a role';
  }

  return errors;
}
