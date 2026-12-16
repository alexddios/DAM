# Story 02: Club owner manages users

## Story

As a **club owner**, I want to **create, view, edit and delete the users of my club and give each one a role (athlete, coach, staff or admin)**, so that every person in the club has an account with the right role and I can keep the list up to date.

## Prerequisites

- The owner has finished the onboarding of Story 01 and is logged in.
- The club already has some users (at least 6), including the owner, who is an admin.
- Each user has: first name, last name, email, mobile phone (optional) and one role: **athlete**, **coach**, **staff** or **admin**.
- Emails are unique inside the club.

## Screens (happy path)

Each screen or state has an ID: **S** for the screens of the happy path, **E** for the errors and edge cases. Use the same IDs in your wireframes, your prompts and your code.

| ID | Screen | Content and actions |
| --- | --- | --- |
| S1 | Users (list) | Title, number of users, filter by role (All, Athlete, Coach, Staff, Admin), list of users (name, email, role); button **Add user**; tap a user to open S3 |
| S2 | Add user | First name, last name, email, mobile phone (optional), role (one of four); buttons **Cancel**, **Create user** |
| S3 | User detail | Name, email, phone and role of the user; buttons **Edit**, **Delete**, **Back to users** |
| S4 | Edit user | Same form as S2 with the current data; buttons **Cancel**, **Save changes**. When the owner edits their own user, the role cannot be changed: "Your admin role cannot be changed" |
| S5 | Delete user | Confirmation "Delete Name Surname? This cannot be undone.", with the email and role of the user under the question; buttons **Cancel**, **Delete user** |
| S6 | Users (list) after a change | The list of S1 updated and a message: "User created", "Changes saved" or "User deleted" |

## Errors and edge cases

| ID | When | What the owner sees | Way out |
| --- | --- | --- | --- |
| E1 | S1: the role filter has no results | "No users with this role" with **Show all** | **Show all** or choose another role |
| E2 | S1: the list cannot be loaded | "We could not load the users." | **Try again** |
| E3 | S2, S4: first name or last name is empty | "This field is required" under the empty field | Fill in the field |
| E4 | S2, S4: the email is empty or has an invalid format | "Enter a valid email address" under the field | Fix the email |
| E5 | S2, S4: another user already has that email | "A user with this email already exists" under the field | Use another email |
| E6 | S2, S4: the mobile phone has an invalid format | "Enter a valid phone number" under the field | Fix the number or leave it empty (optional) |
| E7 | S2, S4: no role is selected | "Choose a role" under the role selector | Select a role |
| E8 | Saving fails when the owner clicks **Create user** or **Save changes** | Banner "We could not save the user. Your data is safe." | **Try again**; the data entered is kept |
| E9 | Deleting fails when the owner clicks **Delete user** | Banner "We could not delete the user." | **Try again** or **Cancel** |
| E10 | S3: the user is the owner (the logged-in admin) | **Delete** is disabled with the text "You cannot delete your own account" | Use another account to delete it |

## Out of scope

- Sending an invitation email, the first login of the new user, and passwords (Story 01 and other stories).
- What each role can do in the app (permissions).
- Users that belong to several clubs, more than one role per user, and photos.
- Search by text, sorting, pagination and importing users in bulk.
- Undoing a deletion.
- Any backend: data comes from JSON files and server calls are simulated.

## Acceptance criteria

Written as *Given / When / Then*. Each one must be checkable by hand in the running app.

1. **Given** the club has users, **when** the owner opens the users page, **then** they see S1 with at least 6 users, each with name, email and role, and the total number.
2. **Given** the owner is in S1, **when** they choose a role in the filter, **then** the list shows only the users with that role, and if there are none they see E1.
3. **Given** the owner is in S1, **when** they click **Add user**, fill in S2 with valid data and click **Create user**, **then** they see S6 with "User created" and the new user in the list with the chosen role.
4. **Given** the owner is in S2 or S4, **when** a name is empty, the email is empty or invalid, the phone is invalid or no role is selected, **then** they see E3, E4, E6 or E7 and cannot save.
5. **Given** the owner is in S2 or S4, **when** the email already belongs to another user, **then** they see E5 and cannot save.
6. **Given** the owner is in S1, **when** they tap a user, **then** they see S3 with all the data of that user.
7. **Given** the owner is in S3, **when** they click **Edit**, change the data (for example the role) and click **Save changes**, **then** they see S6 with "Changes saved" and the list shows the new data.
8. **Given** the owner is in S3, **when** they click **Delete** and then **Delete user** in S5, **then** they see S6 with "User deleted" and the user is no longer in the list.
9. **Given** the owner is in S5, **when** they click **Cancel**, **then** they go back to S3 and the user is still in the list.
10. **Given** the save or the delete fails, **when** the owner clicks **Try again**, **then** the action is repeated and, in a save, the data typed is still in the form (E8, E9).
11. **Given** the list cannot be loaded, **when** the owner clicks **Try again**, **then** the list is shown (E2).
12. **Given** the owner opens their own user, **when** they look at S3, **then** **Delete** is disabled with the explanation of E10.
13. **Given** the owner edits their own user, **when** they look at the role in S4, **then** they cannot change it and they see "Your admin role cannot be changed".
