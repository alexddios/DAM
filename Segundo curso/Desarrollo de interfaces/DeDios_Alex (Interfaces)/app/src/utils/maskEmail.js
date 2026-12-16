export function maskEmail(email) {
  if (typeof email !== 'string') {
    return '';
  }

  const value = email.trim();
  const atIndex = value.indexOf('@');

  if (atIndex <= 0) {
    return value;
  }

  const localPart = value.slice(0, atIndex);
  const domain = value.slice(atIndex);
  const visible = localPart.slice(0, 1);
  const hidden = '*'.repeat(Math.max(4, localPart.length - 1));

  return `${visible}${hidden}${domain}`;
}
