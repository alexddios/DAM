import AsyncStorage from '@react-native-async-storage/async-storage';
import settings from '../mocks/settings.json';
import links from '../mocks/links.json';
import initialClub from '../mocks/club.json';
import initialUsers from '../mocks/users.json';
import { maskEmail } from '../utils/maskEmail';
import { normalizeEmail } from '../utils/validators';

const CLUB_STORAGE_KEY = 'club-manager:saved-club';
const USERS_STORAGE_KEY = 'club-manager:users';
const consumedTokens = new Set();
let storedClub = null;
let storedUsers = null;
let loadUsersFailedOnce = false;
let saveUserFailedOnce = false;
let deleteUserFailedOnce = false;
let usersResetApplied = false;

function wait(milliseconds) {
  return new Promise((resolve) => {
    setTimeout(resolve, milliseconds);
  });
}

function cloneUsers(users) {
  return users.map((user) => ({ ...user }));
}

function getUsersDelay() {
  return typeof settings.usersDelayMs === 'number' ? settings.usersDelayMs : 800;
}

function createUserId() {
  return `u${Date.now().toString(36)}${Math.random().toString(36).slice(2, 7)}`;
}

async function loadStoredUsers() {
  if (storedUsers) {
    return cloneUsers(storedUsers);
  }

  if (settings.resetUsers && !usersResetApplied) {
    usersResetApplied = true;
    storedUsers = cloneUsers(initialUsers);

    try {
      await AsyncStorage.setItem(USERS_STORAGE_KEY, JSON.stringify(storedUsers));
    } catch (error) {
      // The in-memory copy still keeps the session consistent.
    }

    return cloneUsers(storedUsers);
  }

  try {
    const raw = await AsyncStorage.getItem(USERS_STORAGE_KEY);

    if (raw) {
      const parsed = JSON.parse(raw);

      if (Array.isArray(parsed)) {
        storedUsers = parsed.map((user) => ({ ...user }));
        return cloneUsers(storedUsers);
      }
    }
  } catch (error) {
    // A broken storage falls back to the seed users.
  }

  storedUsers = cloneUsers(initialUsers);
  return cloneUsers(storedUsers);
}

async function persistUsers(users) {
  storedUsers = cloneUsers(users);

  try {
    await AsyncStorage.setItem(USERS_STORAGE_KEY, JSON.stringify(storedUsers));
  } catch (error) {
    // The in-memory copy still keeps the session consistent.
  }

  return cloneUsers(storedUsers);
}

export async function checkLoginLink(linkKey = settings.openedLink) {
  await wait(settings.linkCheckDelayMs);

  const link = links[linkKey];

  if (!link || link.status === 'invalid') {
    return { status: 'invalid' };
  }

  if (link.status === 'expired') {
    return { status: 'expired', ownerEmail: link.ownerEmail };
  }

  if (link.status === 'used') {
    return { status: 'used', ownerEmail: link.ownerEmail };
  }

  if (consumedTokens.has(link.token)) {
    return { status: 'used', ownerEmail: link.ownerEmail };
  }

  consumedTokens.add(link.token);

  return {
    status: 'valid',
    ownerEmail: link.ownerEmail,
  };
}

export async function requestNewLink({ email } = {}) {
  await wait(settings.linkCheckDelayMs);

  const targetEmail = email || links.valid.ownerEmail;

  return {
    maskedEmail: maskEmail(targetEmail),
  };
}

export async function saveClub(club) {
  await wait(settings.saveDelayMs);

  if (settings.saveClubFails) {
    const error = new Error('SAVE_FAILED');
    error.code = 'SAVE_FAILED';
    throw error;
  }

  storedClub = { ...club };

  try {
    await AsyncStorage.setItem(CLUB_STORAGE_KEY, JSON.stringify(storedClub));
  } catch (error) {
    // The in-memory copy still keeps the session consistent.
  }

  return storedClub;
}

export async function getClub() {
  if (storedClub) {
    return storedClub;
  }

  try {
    const raw = await AsyncStorage.getItem(CLUB_STORAGE_KEY);

    if (raw) {
      storedClub = JSON.parse(raw);
      return storedClub;
    }
  } catch (error) {
    // A broken storage falls back to the seed club.
  }

  return { ...initialClub };
}

export async function getUsers() {
  await wait(getUsersDelay());

  if (settings.loadUsersFailsOnce && !loadUsersFailedOnce) {
    loadUsersFailedOnce = true;
    const error = new Error('LOAD_USERS_FAILED');
    error.code = 'LOAD_USERS_FAILED';
    throw error;
  }

  return loadStoredUsers();
}

export async function getUsersSnapshot() {
  return loadStoredUsers();
}

export async function getUser(userId) {
  await wait(getUsersDelay());

  const users = await loadStoredUsers();
  return users.find((user) => user.id === userId) || null;
}

export async function createUser(input) {
  await wait(getUsersDelay());

  if (settings.saveUserFailsOnce && !saveUserFailedOnce) {
    saveUserFailedOnce = true;
    const error = new Error('SAVE_USER_FAILED');
    error.code = 'SAVE_USER_FAILED';
    throw error;
  }

  const users = await loadStoredUsers();
  const email = normalizeEmail(input.email);
  const emailExists = users.some((user) => normalizeEmail(user.email) === email);

  if (emailExists) {
    const error = new Error('EMAIL_EXISTS');
    error.code = 'EMAIL_EXISTS';
    throw error;
  }

  const user = {
    id: createUserId(),
    firstName: input.firstName.trim(),
    lastName: input.lastName.trim(),
    email: input.email.trim(),
    phone: typeof input.phone === 'string' ? input.phone.trim() : '',
    role: input.role,
  };

  const nextUsers = [...users, user];
  await persistUsers(nextUsers);
  return user;
}

export async function updateUser(userId, input) {
  await wait(getUsersDelay());

  if (settings.saveUserFailsOnce && !saveUserFailedOnce) {
    saveUserFailedOnce = true;
    const error = new Error('SAVE_USER_FAILED');
    error.code = 'SAVE_USER_FAILED';
    throw error;
  }

  const users = await loadStoredUsers();
  const index = users.findIndex((user) => user.id === userId);

  if (index === -1) {
    const error = new Error('USER_NOT_FOUND');
    error.code = 'USER_NOT_FOUND';
    throw error;
  }

  const email = normalizeEmail(input.email);
  const emailExists = users.some(
    (user) => user.id !== userId && normalizeEmail(user.email) === email,
  );

  if (emailExists) {
    const error = new Error('EMAIL_EXISTS');
    error.code = 'EMAIL_EXISTS';
    throw error;
  }

  const current = users[index];
  const updatedUser = {
    ...current,
    firstName: input.firstName.trim(),
    lastName: input.lastName.trim(),
    email: input.email.trim(),
    phone: typeof input.phone === 'string' ? input.phone.trim() : '',
    role: userId === 'u1' ? 'admin' : input.role,
  };

  const nextUsers = [...users];
  nextUsers[index] = updatedUser;
  await persistUsers(nextUsers);
  return updatedUser;
}

export async function deleteUser(userId) {
  await wait(getUsersDelay());

  if (settings.deleteUserFailsOnce && !deleteUserFailedOnce) {
    deleteUserFailedOnce = true;
    const error = new Error('DELETE_USER_FAILED');
    error.code = 'DELETE_USER_FAILED';
    throw error;
  }

  if (userId === 'u1') {
    const error = new Error('OWNER_DELETE_FORBIDDEN');
    error.code = 'OWNER_DELETE_FORBIDDEN';
    throw error;
  }

  const users = await loadStoredUsers();
  const nextUsers = users.filter((user) => user.id !== userId);

  if (nextUsers.length === users.length) {
    const error = new Error('USER_NOT_FOUND');
    error.code = 'USER_NOT_FOUND';
    throw error;
  }

  await persistUsers(nextUsers);
  return { deleted: true };
}
