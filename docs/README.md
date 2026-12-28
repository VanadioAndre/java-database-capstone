# Smart Clinic Management System – Final Submission

Answers to the 26 questions of the final project assessment. Links point to the public repository [https://github.com/VanadioAndre/java-database-capstone](https://github.com/VanadioAndre/java-database-capstone).

## Links to project artifacts

| # | Question | Link |
|---|---|---|
| 1 | Issues with user stories for Doctor, Patient and Admin | [https://github.com/VanadioAndre/java-database-capstone/issues](https://github.com/VanadioAndre/java-database-capstone/issues) |
| 2 | schema-design.md (MySQL database design) | [schema-design.md](https://github.com/VanadioAndre/java-database-capstone/blob/main/schema-design.md) |
| 3 | Doctor.java | [Doctor.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/models/Doctor.java) |
| 4 | Appointment.java | [Appointment.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/models/Appointment.java) |
| 5 | DoctorController.java | [DoctorController.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/controllers/DoctorController.java) |
| 6 | AppointmentService.java | [AppointmentService.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/services/AppointmentService.java) |
| 7 | PrescriptionController.java | [PrescriptionController.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/controllers/PrescriptionController.java) |
| 8 | PatientRepository.java | [PatientRepository.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/repo/PatientRepository.java) |
| 9 | TokenService.java | [TokenService.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/services/TokenService.java) |
| 10 | DoctorService.java | [DoctorService.java](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/src/main/java/com/project/back_end/services/DoctorService.java) |
| 11 | Dockerfile | [app/Dockerfile](https://github.com/VanadioAndre/java-database-capstone/blob/main/app/Dockerfile) |
| 12 | GitHub Actions workflow that compiles the Java backend | [.github/workflows/compile-backend.yml](https://github.com/VanadioAndre/java-database-capstone/blob/main/.github/workflows/compile-backend.yml) |

## Screenshots

### 13. Admin portal login screen
![Admin login](screenshots/13-admin-login.png)

### 14. Doctor portal login screen
![Doctor login](screenshots/14-doctor-login.png)

### 15. Patient portal login screen
![Patient login](screenshots/15-patient-login.png)

### 16. Admin adding a doctor
![Admin adding a doctor](screenshots/16-admin-add-doctor.png)

After saving, the new doctor appears in the admin dashboard:

![Doctor added](screenshots/16b-admin-doctor-added.png)

### 17. Patient searching and finding a doctor by name
![Patient searching a doctor](screenshots/17-patient-search-doctor.png)

### 18. Doctor viewing their patient appointments
![Doctor appointments](screenshots/18-doctor-appointments.png)

## SQL outputs

### 19. SHOW TABLES

```
mysql> SHOW TABLES;
+------------------------+
| Tables_in_cms          |
+------------------------+
| admin                  |
| appointment            |
| doctor                 |
| doctor_available_times |
| patient                |
+------------------------+
```

File: [outputs/19-show-tables.txt](outputs/19-show-tables.txt)

### 20. Exactly 5 records from the patient table

```
mysql> SELECT id, name, email, phone, address FROM patient LIMIT 5;
+----+---------------+------------------------+------------+----------------------------+
| id | name          | email                  | phone      | address                    |
+----+---------------+------------------------+------------+----------------------------+
|  1 | John Smith    | john.smith@example.com | 8881112222 | 123 Maple St, Springfield  |
|  2 | Jane Doe      | jane.doe@example.com   | 8882223333 | 456 Oak Ave, Riverdale     |
|  3 | Michael Brown | michael.b@example.com  | 8883334444 | 789 Pine Rd, Shelbyville   |
|  4 | Emily Johnson | emily.j@example.com    | 8884445555 | 321 Birch Ln, Greendale    |
|  5 | David Wilson  | david.w@example.com    | 8885556666 | 654 Cedar Blvd, Ogdenville |
+----+---------------+------------------------+------------+----------------------------+
```

File: [outputs/20-patient-5-records.txt](outputs/20-patient-5-records.txt)

### 21. GetDailyAppointmentReportByDoctor

```
mysql> CALL GetDailyAppointmentReportByDoctor('2027-01-15');
+-----------------+----------------------------+--------+---------------+---------------+
| doctor_name     | appointment_time           | status | patient_name  | patient_phone |
+-----------------+----------------------------+--------+---------------+---------------+
| Dr. Alice Brown | 2027-01-15 12:00:00.000000 |      0 | Liam Taylor   | 8887778888    |
| Dr. Emily Adams | 2027-01-15 09:00:00.000000 |      0 | John Smith    | 8881112222    |
| Dr. Emily Adams | 2027-01-15 10:00:00.000000 |      0 | Jane Doe      | 8882223333    |
| Dr. Emily Adams | 2027-01-15 11:00:00.000000 |      0 | Michael Brown | 8883334444    |
| Dr. Sarah Lee   | 2027-01-15 09:00:00.000000 |      0 | Emily Johnson | 8884445555    |
| Dr. Tom Wilson  | 2027-01-15 08:00:00.000000 |      0 | David Wilson  | 8885556666    |
+-----------------+----------------------------+--------+---------------+---------------+
```

File: [outputs/21-daily-appointment-report.txt](outputs/21-daily-appointment-report.txt)

### 22. GetDoctorWithMostPatientsByMonth

```
mysql> CALL GetDoctorWithMostPatientsByMonth(1, 2027);
+-----------+-----------------+---------------+
| doctor_id | doctor_name     | patients_seen |
+-----------+-----------------+---------------+
|         1 | Dr. Emily Adams |             5 |
+-----------+-----------------+---------------+
```

File: [outputs/22-doctor-most-patients-month.txt](outputs/22-doctor-most-patients-month.txt)

### 23. GetDoctorWithMostPatientsByYear

```
mysql> CALL GetDoctorWithMostPatientsByYear(2026);
+-----------+------------------+---------------+
| doctor_id | doctor_name      | patients_seen |
+-----------+------------------+---------------+
|         2 | Dr. Mark Johnson |             5 |
+-----------+------------------+---------------+
```

File: [outputs/23-doctor-most-patients-year.txt](outputs/23-doctor-most-patients-year.txt)

The stored procedures are defined in [database/stored_procedures.sql](../database/stored_procedures.sql).

## curl outputs

### 24. GET all doctors

```
$ curl -s http://localhost:8080/doctor
{
  "doctors": [
    {
      "id": 1,
      "name": "Dr. Emily Adams",
      "specialty": "Cardiologist",
      "email": "dr.adams@example.com",
      "phone": "5551012020",
      "availableTimes": [
        "09:00-10:00",
        "10:00-11:00",
        "11:00-12:00",
        "14:00-15:00"
      ]
    },
    {
      "id": 2,
      "name": "Dr. Mark Johnson",
      "specialty": "Neurologist",
      "email": "dr.johnson@example.com",
      "phone": "5552023030",
      "availableTimes": [
        "10:00-11:00",
        "11:00-12:00",
        "14:00-15:00"
      ]
    },
    {
      "id": 3,
      "name": "Dr. Sarah Lee",
      "specialty": "Orthopedist",
      "email": "dr.lee@example.com",
      "phone": "5553034040",
      "availableTimes": [
        "09:00-10:00",
        "11:00-12:00",
        "15:00-16:00"
      ]
    },
    {
      "id": 4,
      "name": "Dr. Tom Wilson",
      "specialty": "Pediatrician",
      "email": "dr.wilson@example.com",
      "phone": "5554045050",
      "availableTimes": [
        "08:00-09:00",
        "13:00-14:00",
        "16:00-17:00"
      ]
    },
    {
      "id": 5,
      "name": "Dr. Alice Brown",
      "specialty": "Dermatologist",
      "email": "dr.brown@example.com",
      "phone": "5555056060",
      "availableTimes": [
        "09:00-10:00",
        "12:00-13:00"
      ]
    },
    {
      "id": 8,
      "name": "Dr. Grace Mendes",
      "specialty": "cardiologist",
      "email": "dr.mendes@example.com",
      "phone": "5557078080",
      "availableTimes": [
        "09:00-10:00",
        "11:00-12:00"
      ]
    }
  ]
}
```

File: [outputs/24-curl-get-all-doctors.txt](outputs/24-curl-get-all-doctors.txt)

### 25. All appointments booked by a patient, using the patient's login credentials

```
$ curl -s -X POST http://localhost:8080/patient/login -H "Content-Type: application/json" -d '{"email":"john.smith@example.com","password":"johnPass@123"}'
{
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb2huLnNtaXRoQGV4YW1wbGUuY29tIiwiaWF0IjoxNzk4NDc2MDMxLCJleHAiOjE3OTkwODA4MzF9.2lqvLpqNcD_xJHDM1TUN4h3gBRyV_DUutmw8kI5dOJY"
}

$ TOKEN=<token from the login response>

$ curl -s http://localhost:8080/patient/$TOKEN
{
  "patient": {
    "id": 1,
    "name": "John Smith",
    "email": "john.smith@example.com",
    "phone": "8881112222",
    "address": "123 Maple St, Springfield"
  }
}

$ curl -s http://localhost:8080/patient/1/patient/$TOKEN
{
  "appointments": [
    {
      "id": 1,
      "doctorId": 1,
      "doctorName": "Dr. Emily Adams",
      "patientId": 1,
      "patientName": "John Smith",
      "patientEmail": "john.smith@example.com",
      "patientPhone": "8881112222",
      "patientAddress": "123 Maple St, Springfield",
      "appointmentTime": "2026-11-03T09:00:00",
      "status": 1,
      "appointmentDate": "2026-11-03",
      "appointmentTimeOnly": "09:00:00",
      "endTime": "2026-11-03T10:00:00"
    },
    {
      "id": 10,
      "doctorId": 3,
      "doctorName": "Dr. Sarah Lee",
      "patientId": 1,
      "patientName": "John Smith",
      "patientEmail": "john.smith@example.com",
      "patientPhone": "8881112222",
      "patientAddress": "123 Maple St, Springfield",
      "appointmentTime": "2026-12-15T09:00:00",
      "status": 1,
      "appointmentDate": "2026-12-15",
      "appointmentTimeOnly": "09:00:00",
      "endTime": "2026-12-15T10:00:00"
    },
    {
      "id": 13,
      "doctorId": 1,
      "doctorName": "Dr. Emily Adams",
      "patientId": 1,
      "patientName": "John Smith",
      "patientEmail": "john.smith@example.com",
      "patientPhone": "8881112222",
      "patientAddress": "123 Maple St, Springfield",
      "appointmentTime": "2027-01-15T09:00:00",
      "status": 0,
      "appointmentDate": "2027-01-15",
      "appointmentTimeOnly": "09:00:00",
      "endTime": "2027-01-15T10:00:00"
    },
    {
      "id": 22,
      "doctorId": 5,
      "doctorName": "Dr. Alice Brown",
      "patientId": 1,
      "patientName": "John Smith",
      "patientEmail": "john.smith@example.com",
      "patientPhone": "8881112222",
      "patientAddress": "123 Maple St, Springfield",
      "appointmentTime": "2027-01-19T12:00:00",
      "status": 0,
      "appointmentDate": "2027-01-19",
      "appointmentTimeOnly": "12:00:00",
      "endTime": "2027-01-19T13:00:00"
    }
  ]
}
```

File: [outputs/25-curl-patient-appointments.txt](outputs/25-curl-patient-appointments.txt)

### 26. Doctors for a specialty and time (Cardiologist, AM)

```
$ curl -s http://localhost:8080/doctor/filter/null/AM/cardiologist
{
  "doctors": [
    {
      "id": 1,
      "name": "Dr. Emily Adams",
      "specialty": "Cardiologist",
      "email": "dr.adams@example.com",
      "phone": "5551012020",
      "availableTimes": [
        "09:00-10:00",
        "10:00-11:00",
        "11:00-12:00",
        "14:00-15:00"
      ]
    },
    {
      "id": 8,
      "name": "Dr. Grace Mendes",
      "specialty": "cardiologist",
      "email": "dr.mendes@example.com",
      "phone": "5557078080",
      "availableTimes": [
        "09:00-10:00",
        "11:00-12:00"
      ]
    }
  ]
}
```

File: [outputs/26-curl-doctors-by-specialty-and-time.txt](outputs/26-curl-doctors-by-specialty-and-time.txt)
