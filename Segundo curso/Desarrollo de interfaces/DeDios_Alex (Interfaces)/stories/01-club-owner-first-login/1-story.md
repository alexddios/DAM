# Story 01: Club owner's first login

> This file is partly done for you. Complete every section marked **TODO** before you start step 2.

## Story

As a **club owner**, I want to **log in for the first time using a one-time link sent to my email inbox**, so that I can set up my club and start using the app.

## Prerequisites

- The club owner registered the club through the sign-up form on our website.
- The platform created the owner's account (with no password yet) and sent a welcome email with a one-time login link.
- The link is valid for 24 hours and can be used only once.
- The owner has opened the email and clicks the link.

## Screens (happy path)

Each screen or state has an ID: **S** for the screens of the happy path, **E** for the errors and edge cases. Use the same IDs in your wireframes, your prompts and your code.

| ID | Screen | Content and actions |
| --- | --- | --- |
| S1 | Welcome email | Greeting, short explanation, button **Log in to Club Manager** |
| S2 | Checking your link | Loading indicator and the text "Checking your link…" |
| S3 | Step 1 of 3: Create your password | Email (read-only), password, repeat password, password rules; button **Continue** |
| S4 | Step 2 of 3: Your profile | First name, last name, mobile phone (optional); buttons **Back**, **Continue** |
| S5 | Step 3 of 3: Your club | Club name, city, address, postal code, club contact email (prefilled, editable), logo (optional); buttons **Back**, **Finish setup** |
| S6 | Dashboard, first visit | "Your club is ready" and one main action: **Add your first users** |

Onboarding cannot be skipped: until S5 is finished, any page of the app takes the owner back to the current step.

## Errors and edge cases

| ID | When | What the owner sees | Way out |
| --- | --- | --- | --- |
| E1 | The link is older than 24 hours | "This link has expired" | **Send me a new link** → "We have sent a new link to m\*\*\*\*@example.com" |
| E2 | The link was already used | "This link has already been used" | **Send me a new link** → same confirmation as E1 |
| E3 | The link is not valid (wrong, incomplete or unknown) | "This link is not valid" | **Send me a new link** (asks for the email address first) or contact support |
| E4 | S3: the password does not meet the rules (min. 8 characters, one uppercase letter, one number) | Inline error under the password field, unmet rules highlighted in red | Fix the password; **Continue** stays disabled until it is valid |
| E5 | S3: the repeated password does not match | "Passwords do not match" under the second field | Retype the password |
| E6 | S4: first name or last name is empty | "This field is required" under the empty field | Fill in the field |
| E7 | S4: the mobile phone has an invalid format | "Enter a valid phone number" under the field | Fix the number or leave it empty (optional) |
| E8 | S5: club name, city, address or postal code is empty | "This field is required" under each empty field | Fill in the fields |
| E9 | S5: the postal code has an invalid format | "Enter a valid postal code" under the field | Fix the postal code |
| E10 | S5: the club contact email is empty or has an invalid format | "Enter a valid email address" under the field | Fix the email |
| E11 | S5: the logo is too big (over 2 MB) or is not an image | "The logo must be an image smaller than 2 MB" | Choose another file or remove it (optional) |
| E12 | Saving fails when the owner clicks **Finish setup** | Banner "We could not save your club. Your data is safe." | **Try again**; the data entered in S3, S4 and S5 is kept |

## Out of scope

- The registration form on the website and the sending of real emails.
- Logging in with email and password (another story).
- Password recovery (another story).
- Creating users (Story 02 of the previous assignment).
- Any backend: data comes from JSON files and server calls are simulated.

## Acceptance criteria

Written as *Given / When / Then*. Each one must be checkable by hand in the running app.

1. **Given** a valid, unused link, **when** the owner opens it, **then** they see S2 and then S3, with their email shown read-only.
2. **Given** a link older than 24 hours, **when** the owner opens it, **then** they see E1, and clicking **Send me a new link** shows the confirmation with the masked email.
3. **Given** a link that was already used, **when** the owner opens it, **then** they see E2, and **Send me a new link** shows the confirmation with the masked email.
4. **Given** a link that is not valid, **when** the owner opens it, **then** they see E3 and can request a new link or contact support.
5. **Given** the owner is in S3, **when** the password breaks the rules or the two passwords differ, **then** they see E4 or E5 and cannot continue.
6. **Given** the owner is in S4, **when** a name is empty or the phone format is wrong, **then** they see E6 or E7 and cannot continue.
7. **Given** the owner is in S5, **when** a required field is empty, or the postal code, the email or the logo is invalid, **then** they see E8, E9, E10 or E11 and cannot finish.
8. **Given** all the data is valid in S5, **when** the save fails and the owner clicks **Finish setup**, **then** they see E12 and, after **Try again**, the data is still there.
9. **Given** the owner is in S4 or S5, **when** they click **Back**, **then** the previous step shows the data already entered.
10. **Given** all the steps are valid, **when** the owner clicks **Finish setup** and the save succeeds, **then** they reach S6 "Your club is ready".
11. **Given** the owner has not finished S5, **when** they try to open any other page of the app, **then** they are taken back to the current onboarding step.
