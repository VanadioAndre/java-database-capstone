# User Stories – Smart Clinic Patient Appointment Portal

## User Story Template

**Title:**
_As a [user role], I want [feature/goal], so that [reason]._

**Acceptance Criteria:**
1. [Criteria 1]
2. [Criteria 2]
3. [Criteria 3]

**Priority:** [High/Medium/Low]
**Story Points:** [Estimated Effort in Points]
**Notes:**
- [Additional information or edge cases]

---

## Admin User Stories

### 1. Admin login

**Title:**
_As an admin, I want to log into the portal with my username and password, so that I can manage the platform securely._

**Acceptance Criteria:**
1. The admin can enter a username and password on the login page.
2. Valid credentials redirect the admin to the Admin Dashboard.
3. Invalid credentials show an error message and do not grant access.

**Priority:** High
**Story Points:** 3
**Notes:**
- A JWT token is issued on success and is required for every admin request.

### 2. Admin logout

**Title:**
_As an admin, I want to log out of the portal, so that I can protect system access._

**Acceptance Criteria:**
1. A logout button is available on every admin page.
2. Logging out removes the session token.
3. The admin is redirected to the home page and can no longer reach admin pages.

**Priority:** High
**Story Points:** 1
**Notes:**
- Navigating back after logout must not show cached admin data.

### 3. Add doctor

**Title:**
_As an admin, I want to add doctors to the portal, so that patients can find and book them._

**Acceptance Criteria:**
1. The admin can open a form with name, specialty, email, phone, password and available times.
2. Required fields and the email format are validated before saving.
3. The new doctor is saved in MySQL and appears in the doctor list.

**Priority:** High
**Story Points:** 3
**Notes:**
- Adding a doctor whose email already exists must be rejected with a clear message.

### 4. Delete doctor

**Title:**
_As an admin, I want to delete a doctor's profile from the portal, so that the list only contains active doctors._

**Acceptance Criteria:**
1. Each doctor card on the Admin Dashboard has a delete action.
2. The admin must confirm before the doctor is removed.
3. The doctor and their related appointments are removed from the database.

**Priority:** Medium
**Story Points:** 2
**Notes:**
- Consider notifying patients who had upcoming appointments with that doctor.

### 5. Monthly appointment statistics

**Title:**
_As an admin, I want to run a stored procedure in the MySQL CLI to get the number of appointments per month, so that I can track usage statistics._

**Acceptance Criteria:**
1. A stored procedure returns the total appointments grouped by month.
2. The procedure can be run from the MySQL CLI.
3. The results are correct for the data currently stored.

**Priority:** Low
**Story Points:** 2
**Notes:**
- Can be extended later to report by doctor or by specialty.

---

## Patient User Stories

### 1. Browse doctors without logging in

**Title:**
_As a patient, I want to view a list of doctors without logging in, so that I can explore options before registering._

**Acceptance Criteria:**
1. The public page lists doctors with name, specialty and available times.
2. The patient can filter doctors by name, specialty and time of day.
3. Trying to book an appointment asks the patient to log in or sign up.

**Priority:** High
**Story Points:** 2
**Notes:**
- Only public information is shown; contact details stay hidden.

### 2. Patient sign up

**Title:**
_As a patient, I want to sign up using my email and password, so that I can book appointments._

**Acceptance Criteria:**
1. The sign-up form asks for name, email, password, phone and address.
2. The email must be unique and all fields are validated.
3. On success the account is created and the patient can log in.

**Priority:** High
**Story Points:** 3
**Notes:**
- Passwords must never be shown or returned in API responses.

### 3. Patient login

**Title:**
_As a patient, I want to log into the portal, so that I can manage my bookings._

**Acceptance Criteria:**
1. The patient logs in with email and password.
2. Valid credentials open the logged-in patient dashboard.
3. Invalid credentials show an error message.

**Priority:** High
**Story Points:** 2
**Notes:**
- The token is stored on the client and sent with each request.

### 4. Patient logout

**Title:**
_As a patient, I want to log out of the portal, so that I can secure my account._

**Acceptance Criteria:**
1. A logout option is visible when the patient is logged in.
2. Logging out removes the token and the stored role.
3. The patient is returned to the home page.

**Priority:** Medium
**Story Points:** 1
**Notes:**
- Pages that need a login must redirect to the login page after logout.

### 5. Book an appointment

**Title:**
_As a patient, I want to log in and book an hour-long appointment with a doctor, so that I can consult with them._

**Acceptance Criteria:**
1. The patient chooses a doctor, a date and one of the doctor's available time slots.
2. A slot that is already booked cannot be selected.
3. The appointment is saved and a confirmation is shown.

**Priority:** High
**Story Points:** 5
**Notes:**
- Each appointment lasts one hour; double booking must be prevented on the server.

### 6. View upcoming appointments

**Title:**
_As a patient, I want to view my upcoming appointments, so that I can prepare accordingly._

**Acceptance Criteria:**
1. The patient sees a list of their appointments with doctor, date and time.
2. The list can be filtered by upcoming and past appointments.
3. The patient can open an upcoming appointment to update it.

**Priority:** Medium
**Story Points:** 3
**Notes:**
- Patients only see their own appointments.

---

## Doctor User Stories

### 1. Doctor login

**Title:**
_As a doctor, I want to log into the portal, so that I can manage my appointments._

**Acceptance Criteria:**
1. The doctor logs in with email and password.
2. Valid credentials open the Doctor Dashboard.
3. Invalid credentials show an error message.

**Priority:** High
**Story Points:** 2
**Notes:**
- Doctors can only access their own data.

### 2. Doctor logout

**Title:**
_As a doctor, I want to log out of the portal, so that I can protect my data._

**Acceptance Criteria:**
1. A logout button is available on the Doctor Dashboard.
2. Logging out removes the session token.
3. The doctor is redirected to the home page.

**Priority:** Medium
**Story Points:** 1
**Notes:**
- Patient data must not be visible after logout.

### 3. View appointment calendar

**Title:**
_As a doctor, I want to view my appointment calendar, so that I can stay organized._

**Acceptance Criteria:**
1. The dashboard shows the doctor's appointments for a selected date, defaulting to today.
2. The doctor can search the appointments by patient name.
3. Each row shows patient name, contact details and time.

**Priority:** High
**Story Points:** 3
**Notes:**
- An empty day shows a clear "no appointments" message.

### 4. Mark unavailability

**Title:**
_As a doctor, I want to mark my unavailability, so that patients only see the slots I am free._

**Acceptance Criteria:**
1. The doctor can add and remove available time slots.
2. Removed slots are no longer offered to patients.
3. Changes are saved and shown immediately.

**Priority:** High
**Story Points:** 3
**Notes:**
- Slots that already have an appointment cannot be removed without handling that appointment.

### 5. Update profile

**Title:**
_As a doctor, I want to update my profile with my specialization and contact information, so that patients have up-to-date information._

**Acceptance Criteria:**
1. The doctor can edit specialty, phone number and email.
2. Inputs are validated before saving.
3. The updated details appear in the public doctor list.

**Priority:** Medium
**Story Points:** 2
**Notes:**
- Email changes must stay unique across doctors.

### 6. View patient details and add prescriptions

**Title:**
_As a doctor, I want to view patient details for upcoming appointments and add prescriptions, so that I can be prepared and record treatment._

**Acceptance Criteria:**
1. The doctor can open a patient's record and see their past appointments.
2. The doctor can add a prescription with medication, dosage and notes for an appointment.
3. Prescriptions are stored in MongoDB and linked to the appointment.

**Priority:** Medium
**Story Points:** 5
**Notes:**
- Only the doctor of that appointment can add or view its prescription.
