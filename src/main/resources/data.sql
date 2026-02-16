INSERT INTO patient (name, birth_date, email, gender, blood_group)
VALUES
('Rahul Sharma', '1995-03-15', 'rahul.sharma@gmail.com', 'Male', 'O_Positive'),
('Priya Verma', '1998-07-22', 'priya.verma@gmail.com', 'Female', 'A_Positive'),
('Amit Patel', '1992-11-05', 'amit.patel@gmail.com', 'Male', 'B_Positive'),
('Neha Singh', '2000-01-18', 'neha.singh@gmail.com', 'Female', 'AB_Positive'),
('Vikas Jain', '1994-09-30', 'vikas.jain@gmail.com', 'Male', 'O_Negative'),
('Anjali Mehta', '1997-05-10', 'anjali.mehta@gmail.com', 'Female', 'A_Negative'),
('Rohit Kulkarni', '1993-12-25', 'rohit.k@gmail.com', 'Male', 'B_Negative'),
('Pooja Nair', '1999-04-08', 'pooja.nair@gmail.com', 'Female', 'O_Positive'),
('Suresh Iyer', '1989-08-14', 'suresh.iyer@gmail.com', 'Male', 'AB_Negative'),
('Kavita Deshmukh', '1996-02-20', 'kavita.d@gmail.com', 'Female', 'A_Positive');


INSERT INTO doctor (email, name, specialization)
VALUES
('anita.verma@gmail.com', 'Anita Verma', 'Dermatology'),
('rohit.patel@gmail.com', 'Rohit Patel', 'Orthopedics'),
('neha.jain@gmail.com', 'Neha Jain', 'Pediatrics'),
('suresh.mehta@gmail.com', 'Suresh Mehta', 'Neurology'),
('kavita.kapoor@gmail.com', 'Kavita Kapoor', 'Gynecology');

INSERT INTO appointment (appointment_time, doctor_id, patient_id, reason)
VALUES
('2026-02-16 09:00:00.000000', 1, 1, 'Heart consultation'),
('2026-02-16 11:00:00.000000', 2, 3, 'Skin allergy'),
('2026-02-17 14:30:00.000000', 3, 2, 'Knee pain'),
('2026-02-18 16:00:00.000000', 4, 4, 'Child fever'),
('2026-02-19 12:15:00.000000', 5, 5, 'Migraine headache');

