CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;

CREATE TABLE IF NOT EXISTS courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    age INT NOT NULL,
    course_id INT NOT NULL,
    CONSTRAINT fk_students_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO courses (course_name)
VALUES
    ('Java Programming'),
    ('Database Management'),
    ('Web Development');

INSERT INTO students (full_name, email, age, course_id)
VALUES
    ('Aarav Sharma', 'aarav.sharma@example.com', 20, 1),
    ('Diya Patel', 'diya.patel@example.com', 22, 2),
    ('Kabir Mehta', 'kabir.mehta@example.com', 19, 1),
    ('Anaya Rao', 'anaya.rao@example.com', 21, 3),
    ('Vivaan Shah', 'vivaan.shah@example.com', 23, 2),
    ('Isha Nair', 'isha.nair@example.com', 20, 3);

-- List all students with their course names.
SELECT
    s.student_id,
    s.full_name,
    s.email,
    s.age,
    c.course_name
FROM students AS s
JOIN courses AS c ON c.course_id = s.course_id;

-- Search for a student by email.
SELECT student_id, full_name, email, age, course_id
FROM students
WHERE email = 'aarav.sharma@example.com';

-- Filter students by course (course_id 1 is Java Programming).
SELECT s.student_id, s.full_name, s.email, s.age, c.course_name
FROM students AS s
JOIN courses AS c ON c.course_id = s.course_id
WHERE s.course_id = 1;

-- Sort students by age, youngest first.
SELECT student_id, full_name, email, age, course_id
FROM students
ORDER BY age ASC;

-- Count students per course, including courses with no students.
SELECT c.course_id, c.course_name, COUNT(s.student_id) AS student_count
FROM courses AS c
LEFT JOIN students AS s ON s.course_id = c.course_id
GROUP BY c.course_id, c.course_name
ORDER BY c.course_id;

-- Expected failure: run separately to verify that email must be unique.
-- INSERT INTO students (full_name, email, age, course_id)
-- VALUES ('Duplicate Email Test', 'aarav.sharma@example.com', 18, 1);

-- Expected failure: run separately to verify the foreign key rejects an unknown course_id.
-- INSERT INTO students (full_name, email, age, course_id)
-- VALUES ('Invalid Course Test', 'invalid.course@example.com', 18, 999999);
