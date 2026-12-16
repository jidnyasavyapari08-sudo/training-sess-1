CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(254) NOT NULL,
    age TINYINT UNSIGNED NOT NULL,
    course VARCHAR(150) NOT NULL,
    PRIMARY KEY (student_id),
    CONSTRAINT uq_students_email UNIQUE (email),
    CONSTRAINT chk_students_age CHECK (age BETWEEN 16 AND 100)
);
