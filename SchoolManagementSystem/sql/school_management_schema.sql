-- School Management System Database Schema

-- Create database
CREATE DATABASE IF NOT EXISTS school_management;
USE school_management;

-- Students table
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    address TEXT,
    phone_number VARCHAR(15),
    email VARCHAR(100),
    admission_date DATE NOT NULL,
    class_id INT,
    roll_number VARCHAR(20) UNIQUE,
    parent_name VARCHAR(100),
    parent_phone VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Teachers table
CREATE TABLE teachers (
    teacher_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    address TEXT,
    phone_number VARCHAR(15),
    email VARCHAR(100),
    hire_date DATE NOT NULL,
    subject_specialization VARCHAR(100),
    qualification VARCHAR(200),
    salary DECIMAL(10, 2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Classes table
CREATE TABLE classes (
    class_id INT PRIMARY KEY AUTO_INCREMENT,
    class_name VARCHAR(50) NOT NULL,
    section VARCHAR(10),
    class_teacher_id INT,
    academic_year VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (class_teacher_id) REFERENCES teachers(teacher_id)
);

-- Subjects table
CREATE TABLE subjects (
    subject_id INT PRIMARY KEY AUTO_INCREMENT,
    subject_name VARCHAR(100) NOT NULL,
    subject_code VARCHAR(20) UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Student Attendance table
CREATE TABLE student_attendance (
    attendance_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    attendance_date DATE NOT NULL,
    status ENUM('Present', 'Absent', 'Late', 'Excused') NOT NULL,
    remarks TEXT,
    marked_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (marked_by) REFERENCES teachers(teacher_id),
    UNIQUE KEY unique_student_date (student_id, attendance_date)
);

-- Teacher Attendance table
CREATE TABLE teacher_attendance (
    attendance_id INT PRIMARY KEY AUTO_INCREMENT,
    teacher_id INT NOT NULL,
    attendance_date DATE NOT NULL,
    status ENUM('Present', 'Absent', 'Late', 'On Leave') NOT NULL,
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id),
    UNIQUE KEY unique_teacher_date (teacher_id, attendance_date)
);

-- Timetable table
CREATE TABLE timetable (
    timetable_id INT PRIMARY KEY AUTO_INCREMENT,
    class_id INT NOT NULL,
    subject_id INT NOT NULL,
    teacher_id INT NOT NULL,
    day_of_week ENUM('Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday') NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    room_number VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (class_id) REFERENCES classes(class_id),
    FOREIGN KEY (subject_id) REFERENCES subjects(subject_id),
    FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id)
);

-- Notifications table
CREATE TABLE notifications (
    notification_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    notification_type ENUM('General', 'Academic', 'Event', 'Emergency', 'Holiday') NOT NULL,
    target_audience ENUM('All', 'Students', 'Teachers', 'Parents') NOT NULL,
    created_by INT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NULL,
    FOREIGN KEY (created_by) REFERENCES teachers(teacher_id)
);

-- Exams table
CREATE TABLE exams (
    exam_id INT PRIMARY KEY AUTO_INCREMENT,
    exam_name VARCHAR(100) NOT NULL,
    exam_type ENUM('Unit Test', 'Mid Term', 'Final', 'Assignment', 'Project') NOT NULL,
    class_id INT NOT NULL,
    subject_id INT NOT NULL,
    exam_date DATE NOT NULL,
    total_marks INT NOT NULL,
    duration_minutes INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (class_id) REFERENCES classes(class_id),
    FOREIGN KEY (subject_id) REFERENCES subjects(subject_id)
);

-- Results table
CREATE TABLE results (
    result_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    exam_id INT NOT NULL,
    marks_obtained INT NOT NULL,
    grade VARCHAR(5),
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (exam_id) REFERENCES exams(exam_id),
    UNIQUE KEY unique_student_exam (student_id, exam_id)
);

-- Add foreign key constraint for students table
ALTER TABLE students ADD FOREIGN KEY (class_id) REFERENCES classes(class_id);

-- Insert sample data

-- Insert sample classes
INSERT INTO classes (class_name, section, academic_year) VALUES
('Class 1', 'A', '2024-25'),
('Class 2', 'A', '2024-25'),
('Class 3', 'A', '2024-25'),
('Class 4', 'A', '2024-25'),
('Class 5', 'A', '2024-25');

-- Insert sample subjects
INSERT INTO subjects (subject_name, subject_code, description) VALUES
('Mathematics', 'MATH101', 'Basic Mathematics'),
('English', 'ENG101', 'English Language and Literature'),
('Science', 'SCI101', 'General Science'),
('Social Studies', 'SS101', 'Social Studies and History'),
('Physical Education', 'PE101', 'Physical Education and Sports');

-- Insert sample teachers
INSERT INTO teachers (first_name, last_name, date_of_birth, gender, phone_number, email, hire_date, subject_specialization, qualification, salary) VALUES
('John', 'Smith', '1985-06-15', 'Male', '1234567890', 'john.smith@school.com', '2020-08-01', 'Mathematics', 'M.Sc Mathematics', 50000.00),
('Sarah', 'Johnson', '1988-03-22', 'Female', '1234567891', 'sarah.johnson@school.com', '2021-07-15', 'English', 'M.A English Literature', 48000.00),
('Michael', 'Brown', '1982-11-08', 'Male', '1234567892', 'michael.brown@school.com', '2019-06-10', 'Science', 'M.Sc Physics', 52000.00);

-- Insert sample students
INSERT INTO students (first_name, last_name, date_of_birth, gender, address, phone_number, email, admission_date, class_id, roll_number, parent_name, parent_phone) VALUES
('Alice', 'Wilson', '2010-04-12', 'Female', '123 Main St, City', '9876543210', 'alice.wilson@email.com', '2024-04-01', 1, 'STU001', 'Robert Wilson', '9876543211'),
('Bob', 'Davis', '2009-08-25', 'Male', '456 Oak Ave, City', '9876543212', 'bob.davis@email.com', '2024-04-01', 2, 'STU002', 'Linda Davis', '9876543213'),
('Charlie', 'Miller', '2011-01-18', 'Male', '789 Pine St, City', '9876543214', 'charlie.miller@email.com', '2024-04-01', 1, 'STU003', 'James Miller', '9876543215');

-- Insert sample notification
INSERT INTO notifications (title, message, notification_type, target_audience, created_by) VALUES
('Welcome to New Academic Year', 'Welcome students and parents to the new academic year 2024-25. Classes will begin from Monday.', 'General', 'All', 1),
('Parent-Teacher Meeting', 'Parent-Teacher meeting is scheduled for next Saturday at 10:00 AM in the school auditorium.', 'Academic', 'Parents', 1);