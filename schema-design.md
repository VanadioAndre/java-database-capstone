# Smart Clinic Management System – Schema Design

The Smart Clinic stores its data in two databases:

- **MySQL** (database `cms`) holds the core operational data, which is structured, validated and linked by relationships: patients, doctors, appointments and admins.
- **MongoDB** (database `prescriptions`) holds flexible, document-based data whose shape can vary or change over time, such as prescriptions.

## MySQL Database Design

### Table: patients
- id: BIGINT, Primary Key, Auto Increment
- name: VARCHAR(100), Not Null
- email: VARCHAR(255), Not Null, Unique
- password: VARCHAR(255), Not Null
- phone: VARCHAR(10), Not Null
- address: VARCHAR(255), Not Null
- date_of_birth: DATE, Null
- created_at: DATETIME, Not Null, Default CURRENT_TIMESTAMP

> Notes: `email` is unique because it is the patient's login. The email format, the name length (3–100 characters) and the phone format (exactly 10 digits) are validated in the application with `@Email`, `@Size` and `@Pattern` before data reaches the database. Passwords are stored hashed and never returned in API responses.

### Table: doctors
- id: BIGINT, Primary Key, Auto Increment
- name: VARCHAR(100), Not Null
- specialty: VARCHAR(50), Not Null
- email: VARCHAR(255), Not Null, Unique
- password: VARCHAR(255), Not Null
- phone: VARCHAR(10), Not Null
- created_at: DATETIME, Not Null, Default CURRENT_TIMESTAMP

> Notes: `email` is unique because it is the doctor's login. Specialty is a free-text field for now. A separate `specialties` table can be added later if the list needs to be controlled.

### Table: doctor_available_times
- doctor_id: BIGINT, Foreign Key → doctors(id), Not Null, On Delete Cascade
- available_times: VARCHAR(20), Not Null (for example `09:00-10:00`)
- Primary Key: (doctor_id, available_times)

> Notes: Each doctor has their own list of one-hour time slots. In JPA this table comes from the `@ElementCollection` on `Doctor.availableTimes`. When a doctor is deleted, their slots are deleted too, because the slots mean nothing without the doctor.

### Table: appointments
- id: BIGINT, Primary Key, Auto Increment
- doctor_id: BIGINT, Foreign Key → doctors(id), Not Null
- patient_id: BIGINT, Foreign Key → patients(id), Not Null
- appointment_time: DATETIME, Not Null
- status: INT, Not Null, Default 0 (0 = Scheduled, 1 = Completed, 2 = Cancelled)
- Unique: (doctor_id, appointment_time)

> Notes:
> - Each appointment lasts one hour, so the end time is calculated (`appointment_time + 1 hour`) instead of being stored.
> - The unique key on `(doctor_id, appointment_time)` stops a doctor from being booked twice for the same slot. The service layer also checks the slot against the doctor's available times before saving.
> - The time must be in the future when the appointment is created (`@Future`).
> - Appointment history is kept as a medical record. Deleting a patient or a doctor is therefore restricted while they still have appointments, and soft deletion or cancellation (`status = 2`) is preferred over removing rows. If the business decides to allow hard deletion, the foreign keys can be changed to `ON DELETE CASCADE`.

### Table: admin
- id: BIGINT, Primary Key, Auto Increment
- username: VARCHAR(50), Not Null, Unique
- password: VARCHAR(255), Not Null

> Notes: Admins only need credentials to reach the Admin Dashboard. The password is write-only in the API (`@JsonProperty(access = WRITE_ONLY)`).

### Relationships
- One **doctor** has many **appointments**, and one **patient** has many **appointments** (`@ManyToOne` from `Appointment`).
- One **doctor** has many **available time slots**.
- One **appointment** can have zero or more **prescriptions**, which are stored in MongoDB and linked by `appointmentId`.

## MongoDB Collection Design

### Collection: prescriptions

```json
{
  "_id": "ObjectId('6650f1c2a4b8e93d2c1f0a7b')",
  "patientName": "Maria Santos",
  "appointmentId": 51,
  "doctorId": 3,
  "issuedAt": "2026-12-28T10:30:00Z",
  "medication": "Amoxicillin",
  "dosage": "500mg",
  "doctorNotes": "Take 1 capsule every 8 hours for 7 days, after meals.",
  "items": [
    {
      "medication": "Amoxicillin",
      "dosage": "500mg",
      "frequency": "every 8 hours",
      "durationDays": 7
    },
    {
      "medication": "Paracetamol",
      "dosage": "500mg",
      "frequency": "every 6 hours if fever",
      "durationDays": 3
    }
  ],
  "refillCount": 1,
  "pharmacy": {
    "name": "Farmácia Central",
    "location": "Rua Major Kanhangulo, Luanda"
  },
  "tags": ["antibiotic", "infection"],
  "metadata": {
    "createdBy": "doctor",
    "version": 1
  }
}
```

> Design notes:
> - **IDs instead of embedded objects:** The document stores `appointmentId` and `doctorId` (references to MySQL) instead of copying the whole patient or doctor. MySQL stays the single source of truth for that data. `patientName` is copied in only so a prescription is easy to read and display without a lookup.
> - **Required fields:** `patientName` (3–100 characters), `appointmentId`, `medication` (3–100 characters) and `dosage` are required. `doctorNotes` is limited to 200 characters.
> - **Flexibility:** `items`, `pharmacy`, `tags` and `metadata` are optional. A prescription can list one or many medications, and new fields such as attachments or pharmacy pickup status can be added later without migrating the schema. `metadata.version` helps the application handle older document shapes.
> - **Why MongoDB:** Prescriptions differ a lot in their content, are written once and read often, and are always read in full. A document fits that better than several joined tables.

### Possible future collections
- **feedback:** `{ patientId, doctorId, appointmentId, rating, comment, createdAt }`, for optional patient reviews.
- **logs:** `{ type: "check-in" | "message", actorId, timestamp, details: { ... } }`, for check-ins and chat messages whose `details` vary by event type.
