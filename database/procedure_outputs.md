# Stored Procedure Outputs

Generated against the `cms` database loaded with [sample_data.sql](sample_data.sql) and [stored_procedures.sql](stored_procedures.sql).

## GetDailyAppointmentReportByDoctor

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

## GetDoctorWithMostPatientsByMonth

```
mysql> CALL GetDoctorWithMostPatientsByMonth(1, 2027);
+-----------+-----------------+---------------+
| doctor_id | doctor_name     | patients_seen |
+-----------+-----------------+---------------+
|         1 | Dr. Emily Adams |             5 |
+-----------+-----------------+---------------+
```

## GetDoctorWithMostPatientsByYear

```
mysql> CALL GetDoctorWithMostPatientsByYear(2026);
+-----------+------------------+---------------+
| doctor_id | doctor_name      | patients_seen |
+-----------+------------------+---------------+
|         2 | Dr. Mark Johnson |             5 |
+-----------+------------------+---------------+
```
