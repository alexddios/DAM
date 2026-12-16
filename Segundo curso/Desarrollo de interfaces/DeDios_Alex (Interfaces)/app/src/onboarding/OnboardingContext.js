import React, {
  createContext,
  useCallback,
  useContext,
  useEffect,
  useMemo,
  useState,
} from 'react';
import AsyncStorage from '@react-native-async-storage/async-storage';
import settings from '../mocks/settings.json';
import identity from '../mocks/identity.json';

const STORAGE_KEY = 'club-manager:onboarding';
const USERS_LIST_TEST_MODE = settings.startAt === 'usersList';

const OnboardingContext = createContext(null);

function createEmptyClub() {
  return {
    name: '',
    city: '',
    address: '',
    postalCode: '',
    contactEmail: '',
    logo: null,
  };
}

function createInitialDraft() {
  return {
    password: '',
    firstName: '',
    lastName: '',
    phone: '',
    club: createEmptyClub(),
  };
}

function createInitialState() {
  return {
    status: 'email',
    ownerEmail: '',
    draft: createInitialDraft(),
  };
}

function normalizeSavedState(saved) {
  const savedDraft = saved && saved.draft ? saved.draft : {};
  const savedClub = savedDraft.club ? savedDraft.club : {};
  const ownerEmail = typeof saved?.ownerEmail === 'string' ? saved.ownerEmail : '';
  const isComplete = saved?.status === 'complete';

  return {
    status: isComplete ? 'complete' : ownerEmail ? 'password' : 'email',
    ownerEmail,
    draft: {
      password: '',
      firstName: savedDraft.firstName || '',
      lastName: savedDraft.lastName || '',
      phone: savedDraft.phone || '',
      club: {
        name: savedClub.name || '',
        city: savedClub.city || '',
        address: savedClub.address || '',
        postalCode: savedClub.postalCode || '',
        contactEmail: savedClub.contactEmail || '',
        logo: savedClub.logo || null,
      },
    },
  };
}

export function OnboardingProvider({ children }) {
  const [state, setState] = useState(() => {
    if (USERS_LIST_TEST_MODE) {
      return {
        status: 'complete',
        ownerEmail: identity.email || '',
        draft: createInitialDraft(),
      };
    }

    return createInitialState();
  });
  const [hydrated, setHydrated] = useState(USERS_LIST_TEST_MODE);

  useEffect(() => {
    if (USERS_LIST_TEST_MODE) {
      return undefined;
    }

    let mounted = true;

    async function hydrate() {
      try {
        const raw = await AsyncStorage.getItem(STORAGE_KEY);

        if (mounted && raw) {
          setState(normalizeSavedState(JSON.parse(raw)));
        }
      } catch (error) {
        // A broken or unavailable storage starts a fresh onboarding.
      } finally {
        if (mounted) {
          setHydrated(true);
        }
      }
    }

    hydrate();

    return () => {
      mounted = false;
    };
  }, []);

  useEffect(() => {
    if (!hydrated || USERS_LIST_TEST_MODE) {
      return;
    }

    const persisted = {
      status: state.status,
      ownerEmail: state.ownerEmail,
      draft: {
        firstName: state.draft.firstName,
        lastName: state.draft.lastName,
        phone: state.draft.phone,
        club: state.draft.club,
      },
    };

    AsyncStorage.setItem(STORAGE_KEY, JSON.stringify(persisted)).catch(() => {
      // Persistence is best effort; the in-memory draft keeps working.
    });
  }, [hydrated, state]);

  const setStatus = useCallback((status) => {
    setState((previous) => ({ ...previous, status }));
  }, []);

  const setOwnerEmail = useCallback((ownerEmail) => {
    setState((previous) => ({ ...previous, ownerEmail }));
  }, []);

  const updateProfile = useCallback((profile) => {
    setState((previous) => ({
      ...previous,
      draft: {
        ...previous.draft,
        firstName:
          profile.firstName !== undefined
            ? profile.firstName
            : previous.draft.firstName,
        lastName:
          profile.lastName !== undefined
            ? profile.lastName
            : previous.draft.lastName,
        phone:
          profile.phone !== undefined ? profile.phone : previous.draft.phone,
      },
    }));
  }, []);

  const updatePassword = useCallback((password) => {
    setState((previous) => ({
      ...previous,
      draft: { ...previous.draft, password },
    }));
  }, []);

  const updateClub = useCallback((club) => {
    setState((previous) => ({
      ...previous,
      draft: {
        ...previous.draft,
        club: { ...previous.draft.club, ...club },
      },
    }));
  }, []);

  const completeOnboarding = useCallback(() => {
    setState((previous) => ({ ...previous, status: 'complete' }));
  }, []);

  const reset = useCallback(async () => {
    setState(createInitialState());

    try {
      await AsyncStorage.removeItem(STORAGE_KEY);
    } catch (error) {
      // Nothing else to do: the in-memory state is already reset.
    }
  }, []);

  const value = useMemo(
    () => ({
      ...state,
      draft: state.draft,
      hydrated,
      setStatus,
      setOwnerEmail,
      updateProfile,
      updatePassword,
      updateClub,
      completeOnboarding,
      reset,
    }),
    [
      state,
      hydrated,
      setStatus,
      setOwnerEmail,
      updateProfile,
      updatePassword,
      updateClub,
      completeOnboarding,
      reset,
    ],
  );

  return (
    <OnboardingContext.Provider value={value}>
      {children}
    </OnboardingContext.Provider>
  );
}

export function useOnboarding() {
  const context = useContext(OnboardingContext);

  if (!context) {
    throw new Error('useOnboarding must be used inside OnboardingProvider');
  }

  return context;
}
