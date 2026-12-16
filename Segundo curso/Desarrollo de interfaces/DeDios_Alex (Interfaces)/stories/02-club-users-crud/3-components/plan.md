# Plan: Story 02 - Club owner manages users

## Scope and constraints applied

- Story source of truth: `stories/02-club-users-crud/1-story.md`. Screen IDs S1-S6, E1-E10 are used in page comments and in this plan.
- Storyboard reference exists at `stories/02-club-users-crud/2-wireframes/final/storyboard.png`, but this model cannot render image input. The concrete storyboard details provided by the user are applied below as the visual source of truth.
- This is an addition to the existing Story 01 app. No backend. No Story 01 behavior is removed.
- The "Add your first users" button on S6 (Story 01) opens the users list (S1 of Story 02).
- User screens are only accessible when onboarding is complete. `settings.json` allows starting directly in the users list for testing, without overwriting saved onboarding state.
- Reuse before create: existing theme tokens (`app/src/theme.js`), validators (`app/src/utils/validators.js`), API pattern (`app/src/services/api.js`), atoms/molecules/templates, and the page/state style used by Story 01.
- User-facing text is English and matches the story exactly where the story provides it.
- Design measures come from `DESIGN.md` tokens; wireframe measurements do not override tokens.

## 1. Pages and navigation

### Navigation changes

- **`app/src/navigation/AppNavigator.js`** (modified): register the Story 02 routes and support a direct test start at the users list.
  - Add routes: `UsersList`, `AddUser`, `UserDetail`, `EditUser`, `DeleteUser`.
  - Add `settings.startAt === 'usersList'` handling in `getInitialRouteName()`: when set, return `UsersList`.
  - Keep all existing Story 01 routes and initial-route behavior unchanged.
- **`app/src/onboarding/OnboardingContext.js`** (modified, minimal): support `startAt: "usersList"` on a clean install.
  - When `settings.startAt === 'usersList'`, initialize onboarding state as complete **in memory only** (`status: 'complete'`, owner email from identity mock) so the guard allows users routes.
  - In this mode do not read/write onboarding AsyncStorage state (no persistence), so no saved onboarding state is created or overwritten. This makes the mode work on a clean install and keeps it test-only.
- **`app/src/navigation/OnboardingGuard.js`** (modified): allow Story 02 routes only when onboarding is complete.
  - Add `USERS_ROUTES = ['UsersList', 'AddUser', 'UserDetail', 'EditUser', 'DeleteUser']`.
  - In `enforce()`: if `status !== 'complete'` and the current route is in `USERS_ROUTES`, reset to `routeForStatus(status)` (same protection pattern already used for non-onboarding routes while onboarding is incomplete).
  - Do not add special logic that overwrites saved onboarding state. The guard only enforces navigation based on current onboarding status.
- **`app/src/pages/S6DashboardFirstVisitPage.js`** (modified, Story 01 page): wire `onAddUsers` to `navigation.navigate('UsersList')` instead of `() => {}`. Screen ID comment remains `// S6` (Story 01). This is the only Story 01 behavior change and it is the required entry point.

### Route / page map

| Route name | Page file | Screen IDs | Purpose / variants (states, not new pages) |
| --- | --- | --- | --- |
| `UsersList` | `app/src/pages/UsersListPage.js` | `S1, S6, E1, E2` | Users list. States: loading, loaded list (S1), role-filtered list, empty filter result (E1), load error (E2), success message after create/edit/delete (S6 message state: "User created" / "Changes saved" / "User deleted"). |
| `AddUser` | `app/src/pages/AddUserPage.js` | `S2, E3, E4, E5, E6, E7, E8` | Create-user screen. States: default, field validation errors (E3-E7), save error banner (E8), saving/submitting. Uses the shared user form. |
| `UserDetail` | `app/src/pages/UserDetailPage.js` | `S3, E10` | User detail. States: loading/not-found guard, normal detail, owner-own-account state where Delete is disabled and E10 explanation is shown. |
| `EditUser` | `app/src/pages/EditUserPage.js` | `S4, E3, E4, E5, E6, E7, E8` | Edit-user screen. States: default prefilled, field validation errors (E3-E7), save error banner (E8), saving/submitting, own-user role locked (AC13). Uses the shared user form. |
| `DeleteUser` | `app/src/pages/DeleteUserPage.js` | `S5, E9` | Delete confirmation. States: default confirmation, delete error banner (E9), deleting/submitting. |

### Navigation flow

- `DashboardFirstVisit` (Story 01 S6) -> **Add your first users** -> `UsersList` (S1).
- `UsersList` (S1) -> **Add user** -> `AddUser` (S2).
- `AddUser` **Cancel** -> back to `UsersList`.
- `AddUser` **Create user** success -> replace/reset navigation so the list is shown as S6 with success message `User created`, and the form is removed from the stack.
- `UsersList` tap user row -> `UserDetail` (S3) with `userId` param.
- `UserDetail` **Back to users** -> `UsersList`.
- `UserDetail` **Edit** -> `EditUser` (S4) with `userId` param.
- `EditUser` **Cancel** -> back to `UserDetail` (S3) for the same user, no changes.
- `EditUser` **Save changes** success -> replace/reset navigation so the list is shown as S6 with success message `Changes saved`, and the edit screen is removed from the stack.
- `UserDetail` **Delete** -> `DeleteUser` (S5) with `userId` param.
- `DeleteUser` **Cancel** -> back to `UserDetail` (S3) and the user is still in the list.
- `DeleteUser` **Delete user** success -> replace/reset navigation so the list is shown as S6 with success message `User deleted`, and the confirmation/detail of the deleted user are removed from the stack.
- `DeleteUser` delete fails (E9) -> stays on `DeleteUser`, shows banner, keeps user; **Try again** retries.

### Stack rule (back behavior)

- After a successful create, save, or delete, the transient screen (S2/S4/S5) must not remain in the back stack. The implementation uses `navigation.reset` or `replace`/stack reset to leave `UsersList` as the visible screen.
- Android hardware/back from the list after S6 must not return to S2, S4, S5, or to a deleted user's S3. The reset leaves only the appropriate route(s) (at minimum `UsersList`; keeping the Story 01 dashboard entry route before it is acceptable only if it does not expose deleted/transient user screens).

### Variant rule (explicit)

- E1 and E2 are render states inside `UsersListPage`, not routes.
- S6 ("Users (list) after a change") is the same `UsersListPage` route as S1, with a `successMessage` UI state passed as route param or equivalent page state.
- E3-E7 are field-error states inside `AddUserPage` / `EditUserPage`.
- E8 is a banner/error state inside `AddUserPage` / `EditUserPage`; entered data is kept.
- E9 is a banner/error state inside `DeleteUserPage`.
- E10 is a disabled-action + explanation state inside `UserDetailPage` when the viewed user is the logged-in owner (`u1`).

## 2. Components by level (Atomic Design)

Reuse means no file change unless noted. Modified means existing file gets a small compatible change. New means create one file.

### Atoms (`app/src/components/atoms/`)

| Component | Props (main) | Used by | Status |
| --- | --- | --- | --- |
| `Button` | existing (`label`, `variant`, `onPress`, `disabled`, `style`, `accessibilityLabel`, `testID`) | Existing screens + all Story 02 actions | Reuse. Its disabled style already communicates disabled state; E10 uses `disabled` + explanation text nearby. |
| `FieldLabel` | existing (`label`, `required`) | `FormField`, `RoleSelectorField` | Reuse. |
| `FieldMessage` | existing (`message`, `variant`, `nativeID`) | `FormField`, `RoleSelectorField` | Reuse for helper/error text including E3-E7 and the own-role lock message. |
| `Input` | existing | `FormField` | Reuse. |
| `Icon` | existing (`name`, `size`, `color`) | `TopAppBar`, banners | Reuse. |
| `Divider` | existing | `TopAppBar`, optional list separators | Reuse. |
| `Spinner` | existing | `UsersListPage`, `UserDetailPage` loading states | Reuse. |
| `ProgressSegment` | existing | Story 01 only | Reuse unchanged. |
| `Chip` | `label: string`, `selected: boolean`, `onPress: function`, `disabled?: boolean`, `testID?: string`, `accessibilityLabel?: string` | `RoleFilterBar`, `RoleSelectorField` | **New**. Pressable chip/button. Used for S1 filter chips and S2/S4 role selector options. Selected = `secondaryContainer`/`onSecondaryContainer`; unselected = surface with outline-variant border and on-surface text; disabled keeps readable on-surface-variant styling. Rounded `sm`, min touch target >= 48, label typography `labelLg`. |
| `Badge` | `label: string`, `style?` | `UserListItem`, `UserDetailCard` | **New**. Small role badge. Uses `badge` tokens (`tertiary`/`onTertiary`, `labelMd`, `full` radius, 8px padding). |

### Molecules (`app/src/components/molecules/`)

| Component | Props (main) | Used by | Status |
| --- | --- | --- | --- |
| `TopAppBar` | existing `title`; add optional `onBack?: function`, `backLabel?: string`, `backTestID?: string` | `DashboardTemplate`, `ScreenTemplate` | **Modified (compatible)**. Current use (`title` only) keeps rendering unchanged. When `onBack` is provided, render a left back action with min 48x48 touch target and `accessibilityLabel` = `backLabel` or "Back". Used only by S3 to show "Back to users". |
| `Banner` | existing (`variant`, `message`, `nativeID`) | S6 success message, E8, E9 | Reuse. S6 uses a neutral/info-style message (`variant="info"`, `primaryContainer`/`onPrimaryContainer`) because `success` color is not used in this story. |
| `FormField` | existing | `UserForm` (first name, last name, email, phone) | Reuse. |
| `IconButton` | existing | optional TopAppBar back action | Reuse if convenient; not required. |
| `RoleFilterBar` | `value: 'all'|'athlete'|'coach'|'staff'|'admin'`, `onChange: function`, `options: Array<{value,label}>` | `UsersList` organism | **New**. Horizontal row/wrap of `Chip` components for All/Athlete/Coach/Staff/Admin. Includes visible label context from page ("Filter by role"). Accessible labels like "Filter by role: Athlete". |
| `UserListItem` | `user: {id, firstName, lastName, email, role}`, `onPress: function`, `testID?: string` | `UsersList` organism | **New**. Tappable row showing full name, email, role badge. Uses `list-item` token mapping (surface, min 56px row height, 16px padding) plus divider. Entire row pressable with accessibilityRole "button" and label containing user name. |
| `RoleSelectorField` | `label: string`, `required?: boolean`, `value: string`, `options: Array<{value,label}>`, `onChange: function`, `error?: string`, `helperText?: string`, `disabled?: boolean`, `nativeID?: string`, `testID?: string` | `UserForm` | **New**. Labeled selector for one role out of four. Renders four `Chip` options in two rows (wrap layout) so it matches the storyboard. Exposes selected state accessibly. When `disabled` is true (owner editing own user), chips are not pressable and helper text shows "Your admin role cannot be changed". |
| `StatusIcon` | existing | not required by Story 02 | Reuse unchanged. |

### Organisms (`app/src/components/organisms/`)

| Component | Props (main) | Used by | Status |
| --- | --- | --- | --- |
| `UserForm` | `values: {firstName,lastName,email,phone,role}`, `errors: object`, `onChangeField: function`, `refs: object`, `roleDisabled?: boolean`, `roleHelperText?: string` | `AddUserPage` (S2), `EditUserPage` (S4) | **New**. Shared form for S2/S4. Fields: First name (required), Last name (required), Email (required), Mobile phone (optional), Role selector (required, four buttons in two rows). No data fetching, no navigation. When `roleDisabled` is true it passes disabled/helper text to `RoleSelectorField`. |
| `UsersList` | `users: array`, `totalCount: number`, `selectedRole: string`, `onChangeRole: function`, `onPressUser: function`, `onShowAll: function` | `UsersListPage` | **New**. Renders filter bar, total count label, and user rows. The total count shown is the total users in the club (not the filtered count). When filtered result is empty, renders E1 state: "No users with this role" and **Show all** action. Does not fetch. |
| `UserDetailCard` | `user: object` | `UserDetailPage` | **New**. Shows name, email, phone and role. Read-only. Phone value is `-` when empty. |
| `DeleteUserConfirmation` | `user: object` | `DeleteUserPage` | **New**. Shows "Delete Name Surname? This cannot be undone." content structure: question, then `email · Role` line, then "This cannot be undone." line (or equivalent layout matching the exact text). No action buttons inside; buttons are rendered by page/template. |
| `ClubForm`, `ProfileForm`, `FirstVisitDashboard`, `WelcomeEmailBody`, `PasswordSetupForm`, `LinkProblemPanel`, `LinkSentPanel` | existing | Story 01 pages | Reuse unchanged. |

### Templates (`app/src/components/templates/`)

| Component | Props (main) | Used by | Status |
| --- | --- | --- | --- |
| `ScreenTemplate` | `title: string`, `onBack?: function`, `backLabel?: string`, `children`, `footer?: node`, `banner?: node`, `scroll?: boolean`, `contentVariant?: 'form'|'content'`, `testID?: string` | `UsersListPage`, `UserDetailPage`, `AddUserPage`, `EditUserPage`, `DeleteUserPage` | **New**. Single reusable screen template for Story 02. SafeArea + TopAppBar (with optional back) + optional banner + scroll/content area + optional footer actions. Uses surface background and token max widths (`formMaxWidth` for form screens, `contentMaxWidth` for list/detail as appropriate). Also used by the list screen (no separate UsersListTemplate). |
| `DashboardTemplate`, `OnboardingStepTemplate`, `CenteredMessageTemplate`, `EmailPreviewTemplate` | existing | Story 01 | Reuse unchanged. |

### Pages (`app/src/pages/`)

| Component | Props / params | Uses | Status |
| --- | --- | --- | --- |
| `S6DashboardFirstVisitPage` | navigation | `DashboardTemplate`, `FirstVisitDashboard` | **Modified**: `onAddUsers` navigates to `UsersList`. |
| `UsersListPage` | route params may carry `successMessage` | `ScreenTemplate`, `UsersList`, `Banner`, `Button`, `Spinner`, API `getUsers` | **New**. |
| `AddUserPage` | none | `ScreenTemplate`, `UserForm`, `Banner`, `Button`, API `createUser` | **New**. |
| `UserDetailPage` | `route.params.userId` | `ScreenTemplate`, `UserDetailCard`, `Button`, `Spinner`, API `getUser` | **New**. |
| `EditUserPage` | `route.params.userId` | `ScreenTemplate`, `UserForm`, `Banner`, `Button`, API `getUser`, `updateUser` | **New**. |
| `DeleteUserPage` | `route.params.userId` | `ScreenTemplate`, `DeleteUserConfirmation`, `Banner`, `Button`, API `getUser`, `deleteUser` | **New**. |

## 3. Data

### New mock: `app/src/mocks/users.json`

Exactly the 6 users provided by the user. The owner is `u1` (Alex Example, admin).

```json
[
  { "id": "u1", "firstName": "Alex", "lastName": "Example", "email": "alex@example.com", "phone": "", "role": "admin" },
  { "id": "u2", "firstName": "Maria", "lastName": "Lopez", "email": "maria@example.com", "phone": "", "role": "coach" },
  { "id": "u3", "firstName": "Dani", "lastName": "Ruiz", "email": "dani@example.com", "phone": "600 000 000", "role": "athlete" },
  { "id": "u4", "firstName": "Lucia", "lastName": "Gomez", "email": "lucia@example.com", "phone": "", "role": "athlete" },
  { "id": "u5", "firstName": "Pablo", "lastName": "Martin", "email": "pablo@example.com", "phone": "", "role": "staff" },
  { "id": "u6", "firstName": "Sara", "lastName": "Diaz", "email": "sara@example.com", "phone": "", "role": "coach" }
]
```

Notes:
- IDs are stable strings for navigation params.
- `phone` is optional (`""` means not provided). S3 displays `-` when phone is empty.
- `u1` is the logged-in owner. Owner checks use `id === 'u1'`.

### Settings: `app/src/mocks/settings.json` (modified)

Add Story 02 test controls while keeping existing Story 01 keys:

```json
{
  "openedLink": "valid",
  "saveClubFails": false,
  "logoProblem": "none",
  "startAt": "resume",
  "linkCheckDelayMs": 1200,
  "saveDelayMs": 1200,
  "loadUsersFailsOnce": false,
  "saveUserFailsOnce": false,
  "deleteUserFailsOnce": false,
  "usersDelayMs": 800,
  "resetUsers": true
}
```

- Existing keys remain for Story 01.
- `startAt` accepts existing values plus `"usersList"` for Story 02 testing.
- `loadUsersFailsOnce`, `saveUserFailsOnce`, `deleteUserFailsOnce` control E2/E8/E9.
- `usersDelayMs` gives a short simulated delay for user API calls.
- `resetUsers: true` resets stored users to the 6 seed users once per app launch (through API initialization logic), so manual tests begin from a known state. After that reset, created/edited/deleted users are kept in memory and AsyncStorage while the app stays open; the reset must not run again on later API calls in the same app session.

### API: `app/src/services/api.js` (modified)

Add user functions following the existing pattern (`wait`, module-level state, AsyncStorage persistence, settings-driven failures).

**Storage/state:**
- `USERS_STORAGE_KEY = 'club-manager:users'`
- `let storedUsers = null;` (in-memory cache for current app session)
- `let loadUsersFailedOnce = false;`
- `let saveUserFailedOnce = false;`
- `let deleteUserFailedOnce = false;`

**Helpers:**
- `normalizeEmail(email)` = trim + lowercase for uniqueness checks.
- `loadStoredUsers()`:
  - if `settings.resetUsers` is true, seed from `users.json`, persist/keep as `storedUsers`, and return it (deterministic test start).
  - otherwise read AsyncStorage key; if missing seed from `users.json`; if parse fails fall back to seed.
  - returns array.
- `persistUsers(users)` sets `storedUsers = [...users]` and writes JSON to AsyncStorage (best effort, same as club).
- `getNextUserId()` creates a simple unique id (`u` + timestamp/random suffix or incrementing counter based on existing ids).

**New exported functions:**

| Function | Signature | Behavior |
| --- | --- | --- |
| `getUsers` | `getUsers()` | `wait(settings.usersDelayMs)`. If `settings.loadUsersFailsOnce && !loadUsersFailedOnce`, set flag true and throw `LOAD_USERS_FAILED` (E2). Otherwise return users list (loaded from memory/AsyncStorage/seed). |
| `getUser` | `getUser(userId)` | `wait(settings.usersDelayMs)`. Returns user by id or `null` (page handles missing/deleted user defensively). |
| `createUser` | `createUser(input)` | `wait(settings.usersDelayMs)`. If `settings.saveUserFailsOnce && !saveUserFailedOnce`, set flag true and throw `SAVE_USER_FAILED` (E8) before mutating data. Validate uniqueness case-insensitively (defensive). Create user record, append, persist, return created user. |
| `updateUser` | `updateUser(userId, input)` | `wait(settings.usersDelayMs)`. If save-fails-once condition applies, throw before mutating (E8). Validate uniqueness case-insensitively excluding the same user id. Update record, persist, return updated user. For `u1`, role remains admin (defensive guard even though UI locks it). |
| `deleteUser` | `deleteUser(userId)` | `wait(settings.usersDelayMs)`. If `settings.deleteUserFailsOnce && !deleteUserFailedOnce`, set flag true and throw `DELETE_USER_FAILED` (E9) before mutating. If `userId === 'u1'`, throw defensive error. Remove user, persist, return `{ deleted: true }`. |

### Where the list is stored

- **Source seed:** `app/src/mocks/users.json` (committed, read-only seed).
- **While the app is in use (current session):** module-level `storedUsers` array in `app/src/services/api.js`. Every successful create/edit/delete updates this array.
- **After restarting the app:** the list is persisted to AsyncStorage under `club-manager:users`. On next load, API reads AsyncStorage first unless `settings.resetUsers` is true.
- **Deterministic manual testing:** with `resetUsers: true`, app launch resets the list to the 6 seed users once. This is the default for this story's test setup. The reset happens on first users-data load in that app session only; later create/edit/delete operations persist normally for the rest of the session.

## 4. How to activate each error E1-E10 by hand

| ID | How to activate | Expected result | Recovery check |
| --- | --- | --- | --- |
| E1 | Start app with `startAt: "usersList"` and `resetUsers: true`. Open S1, delete Pablo Martin (u5, Staff) via S3->S5->Delete user. Back on S1, tap filter **Staff**. | "No users with this role" and **Show all**. | Click **Show all** or choose another role; list returns. |
| E2 | Set `settings.loadUsersFailsOnce: true` and `startAt: "usersList"`. Open/reload the users list. The first `getUsers()` call fails. | "We could not load the users." and **Try again**. | Click **Try again**. The API has already consumed the one-time failure flag, so the next load succeeds without editing JSON. |
| E3 | In S2 or S4, clear First name or Last name and submit. | "This field is required" under the empty field(s); cannot save; focus moves to first invalid field. | Fill field and submit again. |
| E4 | In S2 or S4, set email empty or invalid (e.g. `bad-email`) and submit. | "Enter a valid email address" under email; cannot save. | Fix email. |
| E5 | In S2 or S4, enter an email already used by another user, e.g. `maria@example.com` (case-insensitive also tested: `MARIA@EXAMPLE.COM`). | "A user with this email already exists" under email; cannot save. | Use another email. |
| E6 | In S2 or S4, enter invalid phone, e.g. `abc` or `12`. | "Enter a valid phone number" under the field; cannot save. | Fix number or clear it (optional). |
| E7 | In S2, leave role unselected and submit. | "Choose a role" under the role selector; cannot save. | Select a role. |
| E8 | Set `settings.saveUserFailsOnce: true`. Open S2 or S4, enter valid data, click **Create user** / **Save changes**. First save attempt fails. | Banner "We could not save the user. Your data is safe." Data entered remains in form. | Click **Try again**. The one-time save failure flag was consumed on first attempt, so retry succeeds without editing JSON. |
| E9 | Set `settings.deleteUserFailsOnce: true`. Open a non-owner user, click **Delete**, then click **Delete user**. First delete attempt fails. | Banner "We could not delete the user." User remains. | Click **Try again** (succeeds because one-time flag consumed) or **Cancel** (returns to S3 and user still in list). |
| E10 | Open the owner user (Alex Example, `u1`). | S3 shows Delete disabled with text "You cannot delete your own account". | No delete action possible; use another account/user to delete others. |

### One-time failure mechanism (E2/E8/E9)

- Settings flags (`*FailsOnce`) are configuration, read by API.
- API keeps module-level consumed flags (`loadUsersFailedOnce`, `saveUserFailedOnce`, `deleteUserFailedOnce`).
- First matching call: if setting is true and consumed flag is false, API sets consumed flag true and throws. The UI shows the error state.
- Second call (Try again): setting is still true but consumed flag is already true, so API proceeds normally. No JSON edit needed.
- App reload resets module-level consumed flags; with `resetUsers: true` the data also resets to the 6 seed users.

## 5. Styles

### Global (from `DESIGN.md` tokens, in `app/src/theme.js` / existing components)

- Colors: use existing `colors` tokens only. Primary/onPrimary for filled primary action (`Add user`, `Create user`, `Save changes`). Error/onError/errorContainer/onErrorContainer for error banners/messages and danger action (`Delete user`). Surface/surfaceContainer/onSurface/onSurfaceVariant/outline/outlineVariant for layout, cards, fields, dividers. SecondaryContainer/onSecondaryContainer for selected filter/role chips. Tertiary/onTertiary for role badge.
- **`success` token is not used in this story.** S6 success message ("User created" / "Changes saved" / "User deleted") is neutral/informational: use `Banner` info styling (`primaryContainer`/`onPrimaryContainer`). No green success icon/color.
- Typography: `headlineSm` for page titles, `titleLg` for top app bar, `titleMd` for user name/card title, `bodyLg` for inputs/list primary text, `bodyMd` for secondary text and banners, `bodySm` for helper/error/labels, `labelLg` for buttons/chips, `labelMd` for badges.
- Spacing/radius/layout: use `spacing.*`, `radius.*`, `layout.*` tokens only (4px grid). Mobile margin 16, desktop margin 24, form max width 480, content max width 1200, touch targets >= 48.
- Reused global style sources: `Button`, `Input`, `FieldLabel`, `FieldMessage`, `Banner`, `TopAppBar`, `ScreenTemplate`.

### Component-level styles (local `StyleSheet.create`)

| Component | Style notes |
| --- | --- |
| `Chip` | Horizontal padding 12-16 token-aligned, visual height 32 but touch area >= 48; `radius.sm`; border 1 outline-variant when unselected; selected background secondaryContainer. Disabled state uses surfaceContainer/onSurfaceVariant without implying error. |
| `Badge` | `radius.full`, horizontal padding 8, vertical 4, tertiary background, onTertiary labelMd. |
| `RoleFilterBar` | Label "Filter by role" in `bodySm`/`titleMd` as appropriate; chips in row/wrap layout, gap `spacing.sm`. |
| `UserListItem` | Min height 56, padding 16, row layout with text block + role badge; divider below; pressed opacity subtle. Name `titleMd`/`bodyLg` onSurface, email `bodyMd` onSurfaceVariant. |
| `UserForm` | Width 100%; role selector rendered as four chips in two rows with wrap/gap `spacing.sm`. |
| `UsersList` | Count text `6 users` / `N users` as `bodyMd` onSurfaceVariant below title area. Empty state centered with `spacing.lg` spacing and Show all button. |
| `UserDetailCard` | `card` token mapping: surfaceContainer, radius.md, padding 16. Labels/values use bodySm/bodyLg pairs; phone empty shows `-`. |
| `DeleteUserConfirmation` | Question uses `titleMd`/headline text style appropriate for screen; email+role line uses `bodyMd` onSurfaceVariant (`dani@example.com · Athlete` format); "This cannot be undone." uses bodyMd onSurfaceVariant. |
| `ScreenTemplate` | Surface background; content max widths from tokens; footer actions full width on mobile with spacing.sm gap. Top back action visible only when `onBack` passed (S3 only). |
| `UsersListPage` | S1 shows title "Users", "6 users" total count (not filtered count), "Filter by role", chips, rows and "Add user" action. S6 message spacing `spacing.md`; E2 centered with message + Try again button. |
| `AddUserPage` / `EditUserPage` | Footer has Cancel + primary action. No back button in top bar. Save error banner above form. |
| `DeleteUserPage` | No back button in top bar. Destructive primary action uses `Button` variant `danger` for **Delete user**; Cancel uses text/outlined. |

No hard-coded colors. No new color tokens.

## 6. Acceptance criteria coverage

| AC | Covered by | How to check by hand |
| --- | --- | --- |
| 1. S1 shows at least 6 users with name, email, role and total number | `users.json` seed (6 users), `getUsers()`, `UsersListPage` + `UsersList` + `UserListItem` | Open Users list (`startAt: "usersList"`, `resetUsers: true`). Confirm title "Users", total "6 users", 6 rows, each with name/email/role badge. |
| 2. Role filter shows only matching role; no results shows E1 | `RoleFilterBar`, `UsersList` filter logic in `UsersListPage`, E1 state with **Show all** | In S1 choose Athlete: only Dani Ruiz and Lucia Gomez shown. Delete Pablo then choose Staff: see "No users with this role" and **Show all**. Click Show all or another role. |
| 3. Add user creates user and shows S6 "User created" | `AddUserPage` + `UserForm` + `createUser()`, navigation reset to `UsersList` with successMessage | From S1 tap Add user, fill valid data, pick role, tap Create user. See Users list with "User created" and new user present with chosen role. Android back does not return to S2. |
| 4. Invalid/missing name/email/phone/role shows E3/E4/E6/E7 and blocks save | `validateUserForm()` in `utils/validators.js` (shared by S2/S4), `FieldMessage`/role selector error, focus-first-error on submit | In S2/S4 leave first name empty -> E3. Set bad email -> E4. Set bad phone -> E6. Leave role unselected -> E7. Confirm save does not happen. |
| 5. Duplicate email shows E5 and blocks save | `validateUserForm()` duplicate-email check input + API defensive case-insensitive check excluding current user on edit | In S2/S4 enter existing email (`maria@example.com` or `MARIA@EXAMPLE.COM`). Submit -> "A user with this email already exists". |
| 6. Tapping a user opens S3 with all data | `UserListItem.onPress` -> navigate `UserDetail` with `userId`; `UserDetailPage` loads `getUser()` and renders `UserDetailCard` | From S1 tap a user row. See detail screen with that user's name, email, phone (`-` when empty), role. |
| 7. Edit saves changes and shows S6 "Changes saved" | `EditUserPage` prefilled from `getUser()`, `updateUser()`, reset to `UsersList` with successMessage | From S3 tap Edit, change data (e.g. role), tap Save changes. See "Changes saved" and updated data in list/detail. Android back does not return to S4. |
| 8. Delete confirmation then delete removes user and shows S6 "User deleted" | `DeleteUserPage` confirmation + `deleteUser()`, reset to `UsersList` with successMessage | From S3 tap Delete, confirm on S5 with Delete user. See "User deleted" and user absent from list. Android back does not return to S5 or deleted S3. |
| 9. Cancel on S5 returns to S3 and keeps user | `DeleteUserPage` Cancel navigation back; no API mutation on cancel | From S5 tap Cancel. Back on S3, user still exists in list. |
| 10. Save/delete failure shows E8/E9; Try again retries and save keeps data | `saveUserFailsOnce`/`deleteUserFailsOnce` settings + API one-time consumed flags; form state kept in page state; delete page keeps user context | Set fail-once flags. Trigger save fail -> E8 banner, typed data still present, Try again succeeds. Trigger delete fail -> E9 banner, Try again succeeds or Cancel works. |
| 11. List load failure shows E2; Try again loads list | `loadUsersFailsOnce` + consumed flag, `UsersListPage` error state | Set `loadUsersFailsOnce: true`, open Users list. See E2 and Try again. Tap Try again; list loads. |
| 12. Owner's own user shows S3 with Delete disabled and E10 explanation | `UserDetailPage` compares viewed user id to owner id `u1`, disables Delete, shows explanation text | Open Alex Example (u1). Delete is disabled and "You cannot delete your own account" is visible. |
| 13. Owner editing own user cannot change role and sees explanation | `EditUserPage` detects `userId === 'u1'`; passes `roleDisabled` and helper text to `UserForm`/`RoleSelectorField`; API defensively keeps role admin | Open Alex Example, tap Edit. Role selector is disabled and shows "Your admin role cannot be changed". |

## 7. Decisions

1. **Owner identity for E10/AC13:** the logged-in owner is identified by user id `u1` (Alex Example, alex@example.com, admin). No `settings.currentUserEmail` is used.
2. **Owner edits own role:** when editing `u1`, the role cannot be changed. The role selector is disabled/read-only and shows "Your admin role cannot be changed". The API also keeps `u1` as admin defensively.
3. **Post-success navigation:** after create, save or delete success, the form/confirmation is removed from the stack (`navigation.reset`/equivalent) so Android back from the list cannot return to S2, S4, S5, or a deleted user's S3.
4. **S6 success message lifecycle:** the "User created" / "Changes saved" / "User deleted" message disappears when the owner changes the role filter, opens a user, or taps "Add user".
5. **Create role default:** no role is preselected in S2. The owner must choose one; E7 applies when none is selected.
6. **Validation timing:** validation runs on submit. When a field is edited, its error is cleared; full-form validation is not run on every keystroke. On failed submit, focus moves to the first field with error.
7. **Validation location:** form validation logic is in `app/src/utils/validators.js` (e.g. `validateUserForm(values, { existingUsers, currentUserId })` / helpers), shared by S2 and S4. Pages keep UI state and focus behavior.
8. **Template choice:** a single new template, `ScreenTemplate`, is used for S1-S5 screens. No `UsersListTemplate`.
9. **Reset for testing:** `settings.resetUsers: true` resets the stored users to the 6 seed users once per app launch. After that one-time reset, users created/edited/deleted are kept while the app stays open (in memory and persisted to AsyncStorage for that session) and are not reset again on later API calls.
10. **startAt usersList behavior:** `startAt: "usersList"` only selects the initial route for testing and must also work on a clean install. In this mode onboarding is considered complete in memory only (no AsyncStorage read/write for onboarding state), so it does not overwrite or create saved onboarding state. The onboarding guard still requires `status === 'complete'` for users routes.
11. **Screen details from storyboard (applied):** S1 shows title "Users", "6 users" (total, not filtered), "Filter by role", chips, rows and "Add user" button. Only S3 has "Back to users" at top; S2/S4/S5 have no top back button and use "Cancel" (S4 Cancel returns to S3). Role selector is four buttons in two rows. S5 shows question, then `dani@example.com · Athlete`, then "This cannot be undone.". Empty phone in S3 shows `-`.
