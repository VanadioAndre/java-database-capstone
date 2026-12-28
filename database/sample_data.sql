USE cms;

INSERT INTO admin (username, password) VALUES ('admin', 'admin@1234');

INSERT INTO doctor (name, specialty, email, password, phone) VALUES
('Dr. Emily Adams', 'Cardiologist', 'dr.adams@example.com', 'pass12345', '5551012020'),
('Dr. Mark Johnson', 'Neurologist', 'dr.johnson@example.com', 'secure4567', '5552023030'),
('Dr. Sarah Lee', 'Orthopedist', 'dr.lee@example.com', 'leePass987', '5553034040'),
('Dr. Tom Wilson', 'Pediatrician', 'dr.wilson@example.com', 'w!ls0nPwd', '5554045050'),
('Dr. Alice Brown', 'Dermatologist', 'dr.brown@example.com', 'brownie123', '5555056060');

INSERT INTO doctor_available_times (doctor_id, available_times) VALUES
(1, '09:00-10:00'), (1, '10:00-11:00'), (1, '11:00-12:00'), (1, '14:00-15:00'),
(2, '10:00-11:00'), (2, '11:00-12:00'), (2, '14:00-15:00'),
(3, '09:00-10:00'), (3, '11:00-12:00'), (3, '15:00-16:00'),
(4, '08:00-09:00'), (4, '13:00-14:00'), (4, '16:00-17:00'),
(5, '09:00-10:00'), (5, '12:00-13:00');

INSERT INTO patient (name, email, password, phone, address) VALUES
('John Smith', 'john.smith@example.com', 'johnPass@123', '8881112222', '123 Maple St, Springfield'),
('Jane Doe', 'jane.doe@example.com', 'janeDoe456', '8882223333', '456 Oak Ave, Riverdale'),
('Michael Brown', 'michael.b@example.com', 'mikeSecure789', '8883334444', '789 Pine Rd, Shelbyville'),
('Emily Johnson', 'emily.j@example.com', 'emilyPass987', '8884445555', '321 Birch Ln, Greendale'),
('David Wilson', 'david.w@example.com', 'davidW123', '8885556666', '654 Cedar Blvd, Ogdenville'),
('Sophia Martinez', 'sophia.m@example.com', 'sophiaPwd11', '8886667777', '12 Elm St, Capital City'),
('Liam Taylor', 'liam.t@example.com', 'liamT2026', '8887778888', '98 Willow Way, Springfield'),
('Olivia Anderson', 'olivia.a@example.com', 'oliviaA321', '8888889999', '77 Aspen Ct, Riverdale');

INSERT INTO appointment (doctor_id, patient_id, appointment_time, status) VALUES
(1, 1, '2026-11-03 09:00:00', 1),
(1, 6, '2026-11-03 10:00:00', 1),
(2, 7, '2026-11-05 11:00:00', 1),
(3, 8, '2026-11-10 09:00:00', 1),
(1, 2, '2026-11-17 14:00:00', 1),
(2, 2, '2026-12-10 14:00:00', 1),
(4, 3, '2026-12-12 13:00:00', 1),
(2, 4, '2026-12-15 10:00:00', 1),
(2, 5, '2026-12-15 11:00:00', 1),
(3, 1, '2026-12-15 09:00:00', 1),
(5, 6, '2026-12-15 12:00:00', 1),
(2, 8, '2026-12-22 14:00:00', 1),
(1, 1, '2027-01-15 09:00:00', 0),
(1, 2, '2027-01-15 10:00:00', 0),
(1, 3, '2027-01-15 11:00:00', 0),
(3, 4, '2027-01-15 09:00:00', 0),
(4, 5, '2027-01-15 08:00:00', 0),
(5, 7, '2027-01-15 12:00:00', 0),
(2, 3, '2027-01-16 10:00:00', 0),
(3, 4, '2027-01-17 09:00:00', 0),
(4, 5, '2027-01-18 08:00:00', 0),
(5, 1, '2027-01-19 12:00:00', 0),
(1, 6, '2027-01-22 14:00:00', 0),
(1, 8, '2027-01-25 10:00:00', 0),
(2, 7, '2027-02-02 11:00:00', 0),
(4, 2, '2027-02-04 13:00:00', 0);
