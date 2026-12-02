-- ============================================================
-- CSC584 Individual Assignment 2 - Profile Management System
-- Database script for Java DB (Apache Derby)
--
-- BEFORE running this script, in NetBeans create the database:
--   Services > Databases > Java DB > right-click > Create Database...
--   Database Name : StudentProfilesDB
--   User Name     : app
--   Password      : app
--
-- Then connect to it, and run this file once:
--   right-click the connection > Execute Command... (paste this script)
--   or open this file in NetBeans and choose the StudentProfilesDB connection > Run File.
--
-- If the table already exists, run   DROP TABLE Profile;   first.
-- ============================================================

CREATE TABLE Profile (
    studentID    VARCHAR(20)  NOT NULL,
    name         VARCHAR(100) NOT NULL,
    programme    VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL,
    hobbies      VARCHAR(255) NOT NULL,
    introduction VARCHAR(500) NOT NULL,
    PRIMARY KEY (studentID)
);

-- Sample records (optional - skip these lines if you want an empty table)
INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) VALUES
('2024123456', 'Ali bin Abu',       'CS230 - Bachelor of Computer Science', 'ali2024@student.uitm.edu.my', 'Coding, Gaming, Football', 'I enjoy building small web apps and learning new programming languages.'),
('2024234567', 'Nur Aisyah Rahman', 'CS230 - Bachelor of Computer Science', 'aisyah@student.uitm.edu.my',  'Reading, Photography',     'Curious about databases and user-friendly design.'),
('2024345678', 'Muhammad Haziq',    'CS110 - Diploma in Computer Science',  'haziq@student.uitm.edu.my',   'Football, Coding',         'Aspiring software engineer who loves team sports.');
