-- Course Registration System - Oracle 11g XE Schema & Seed Data
-- Run as SYSTEM (or DBA) in SQL*Plus / SQL Developer:
--   sqlplus system/YOUR_PASSWORD@localhost:1521/XE @schema.sql

-- 1. Create application user (ignore error if user already exists)
CREATE USER COURSES IDENTIFIED BY "Aa#123456";
GRANT CONNECT, RESOURCE TO COURSES;
ALTER USER COURSES QUOTA UNLIMITED ON USERS;

-- Switch to COURSES schema
ALTER SESSION SET CURRENT_SCHEMA = COURSES;

-- 2. Sequences
CREATE SEQUENCE students_seq START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE courses_seq START WITH 1 INCREMENT BY 1 NOCACHE;
CREATE SEQUENCE registrations_seq START WITH 1 INCREMENT BY 1 NOCACHE;

-- 3. Tables
CREATE TABLE users (
    username VARCHAR2(50) PRIMARY KEY,
    password VARCHAR2(100) NOT NULL
);

CREATE TABLE students (
    id    NUMBER PRIMARY KEY,
    name  VARCHAR2(100) NOT NULL,
    email VARCHAR2(100),
    phone VARCHAR2(30),
    major VARCHAR2(50)
);

CREATE TABLE courses (
    id           NUMBER PRIMARY KEY,
    code         VARCHAR2(20) NOT NULL UNIQUE,
    title        VARCHAR2(100) NOT NULL,
    credit_hours NUMBER NOT NULL,
    instructor   VARCHAR2(100),
    capacity     NUMBER NOT NULL
);

CREATE TABLE registrations (
    id         NUMBER PRIMARY KEY,
    student_id NUMBER NOT NULL,
    course_id  NUMBER NOT NULL,
    semester   VARCHAR2(20) NOT NULL,
    reg_date   DATE NOT NULL,
    CONSTRAINT fk_reg_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    CONSTRAINT fk_reg_course  FOREIGN KEY (course_id)  REFERENCES courses(id)  ON DELETE CASCADE,
    CONSTRAINT uq_reg_unique  UNIQUE (student_id, course_id, semester)
);

-- 4. Seed Data
INSERT INTO users (username, password) VALUES ('admin', '1234');
INSERT INTO users (username, password) VALUES ('registrar', '1234');

INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Ahmed Hassan', 'ahmed.hassan@uni.edu', '01012345678', 'Computer Science');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Sara Mohamed', 'sara.mohamed@uni.edu', '01123456789', 'Computer Science');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Omar Ali', 'omar.ali@uni.edu', '01234567890', 'Mathematics');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Nourhan Adel', 'nourhan.adel@uni.edu', '01512345678', 'Physics');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Youssef Ibrahim', 'youssef.ibrahim@uni.edu', '01098765432', 'Computer Science');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Mariam Samir', 'mariam.samir@uni.edu', '01187654321', 'Chemistry');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Karim Tarek', 'karim.tarek@uni.edu', '01276543210', 'Biology');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Salma Nabil', 'salma.nabil@uni.edu', '01055443322', 'Mathematics');
INSERT INTO students (id, name, email, phone, major) VALUES (students_seq.NEXTVAL, 'Alaa Ahmed', 'alaa.ahmed@uni.edu', '01022334455', 'Computer Science');

INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'COMP207', 'Computer Programming Practical', 3, 'Dr. Khaled', 30);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'CS201', 'Data Structures', 3, 'Dr. Mona', 25);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'DB301', 'Database Systems', 3, 'Dr. Tarek', 20);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'MATH101', 'Calculus I', 3, 'Dr. Huda', 40);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'CS305', 'Operating Systems', 3, 'Dr. Sherif', 25);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'PHYS102', 'General Physics II', 3, 'Dr. Amira', 35);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'CHEM101', 'Organic Chemistry', 2, 'Dr. Hany', 30);
INSERT INTO courses (id, code, title, credit_hours, instructor, capacity) VALUES (courses_seq.NEXTVAL, 'BIO201', 'Cell Biology', 3, 'Dr. Nadia', 25);

INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 1, 1, 'Fall', TO_DATE('2026-10-01', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 1, 3, 'Fall', TO_DATE('2026-10-02', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 2, 1, 'Fall', TO_DATE('2026-10-03', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 3, 4, 'Spring', TO_DATE('2026-10-04', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 2, 2, 'Fall', TO_DATE('2026-10-05', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 4, 6, 'Fall', TO_DATE('2026-10-06', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 5, 1, 'Fall', TO_DATE('2026-10-07', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 5, 5, 'Spring', TO_DATE('2026-10-08', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 6, 7, 'Fall', TO_DATE('2026-10-09', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 7, 8, 'Summer', TO_DATE('2026-10-10', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 8, 4, 'Fall', TO_DATE('2026-10-11', 'YYYY-MM-DD'));
INSERT INTO registrations (id, student_id, course_id, semester, reg_date) VALUES (registrations_seq.NEXTVAL, 9, 1, 'Fall', TO_DATE('2026-10-12', 'YYYY-MM-DD'));

COMMIT;
