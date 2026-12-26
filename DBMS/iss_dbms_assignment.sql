
-- Creating database and selecting it
CREATE DATABASE CollegeDB;
USE CollegeDB;

-- Displaying all databases
SHOW DATABASES;


-- Creating Students table
CREATE TABLE Students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    department VARCHAR(50)
);

USE CollegeDB;

-- Displaying all tables in the selected database
SHOW TABLES;


-- Inserting records into Students table
INSERT INTO Students 
VALUES
(1, 'Rahul', 21, 'CSE'),
(2, 'Amit', 22, 'IT'),
(3, 'Priya', 20, 'EXTC'),
(4, 'Sneha', 21, 'CSE'),
(5, 'Karan', 23, 'IT');


-- Selecting all columns and records
SELECT * FROM Students;

-- Selecting specific columns
SELECT name, department
FROM Students;

-- Displaying unique department values using DISTINCT
SELECT DISTINCT department
FROM Students;


-- Filtering records using WHERE
SELECT * 
FROM Students
WHERE age > 20;

-- Using WHERE with a text condition
SELECT * FROM Students
WHERE department = 'CSE';

-- Using AND operator (both conditions must be true)
SELECT * FROM Students
WHERE age > 20 AND department = 'CSE';

-- Using OR operator (either condition can be true)
SELECT * FROM Students
WHERE department = 'CSE' OR department = 'IT';


-- Sorting records in ascending order
SELECT * FROM Students
ORDER BY age ASC;

-- Limiting the number of records
SELECT * FROM Students
LIMIT 3;

-- Using LIKE to find names starting with A
SELECT * FROM Students
WHERE name LIKE 'A%';

-- Using BETWEEN to filter records within a range
SELECT * FROM Students
WHERE age BETWEEN 20 AND 22;


-- Updating an existing record
UPDATE Students SET age = 23 WHERE student_id = 6;

-- Deleting a record
DELETE FROM Students WHERE student_id = 6;


-- Using aliases to rename columns in the output
SELECT name AS StudentName, age AS StudentAge
FROM Students;


-- Selecting CollegeDB before creating another table
USE collegedb;

-- Creating Departments table
CREATE TABLE Departments (
    dept_id INT PRIMARY KEY,
    department VARCHAR(50),
    hod VARCHAR(50)
);

-- Inserting records into Departments table
INSERT INTO Departments (dept_id, department, hod)
VALUES
(1, 'CSE', 'Professor A'),
(2, 'IT', 'Professor B'),
(3, 'EXTC', 'Professor C'),
(4, 'MECH', 'Professor D');


-- INNER JOIN to retrieve matching records from both tables
SELECT s.name, d.hod
FROM Students s
INNER JOIN Departments d
ON s.department = d.department;


-- UNION to combine results and remove duplicate records
SELECT name FROM Students
WHERE department = 'CSE'
UNION
SELECT name FROM Students
WHERE department = 'IT';


-- Creating Enrollments table with a foreign key
CREATE TABLE Enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    FOREIGN KEY (student_id) REFERENCES Students(student_id)
);


-- Creating Employees table with CHECK constraint
CREATE TABLE Employees (
    emp_id INT PRIMARY KEY,
    age INT CHECK (age >= 18)
);


-- Adding a new column using ALTER TABLE
-- DEFAULT assigns Mumbai when no city is provided
ALTER TABLE EMPLOYEES ADD city VARCHAR(50) DEFAULT "Mumbai";


-- Creating an index on the name column
CREATE INDEX idx_student_name
ON Students(name);

-- Displaying all tables
SHOW TABLES;

-- Dropping the Enrollments table
DROP TABLE enrollments;


-- Creating Teachers table with AUTO_INCREMENT
CREATE TABLE Teachers (
    teacher_id INT AUTO_INCREMENT PRIMARY KEY,
    teacher_name VARCHAR(50)
);


-- Creating a view containing only CSE students
CREATE VIEW CSE_View AS
SELECT * FROM Students
WHERE department = 'CSE';

-- Retrieving records from the view
SELECT * FROM CSE_View;


-- GROUP BY to count students department-wise
SELECT department, COUNT(*)
FROM Students
GROUP BY department;

-- HAVING to filter grouped results
SELECT department, COUNT(*)
FROM Students
GROUP BY department
HAVING COUNT(*) > 1;


-- Using IFNULL to replace NULL values with 0
SELECT name, IFNULL(age, 0)
FROM Students;

-- Using COALESCE to return the first non-NULL value
SELECT name, COALESCE(age, 0)
FROM Students;


-- Creating a stored procedure to retrieve student records
DELIMITER //

CREATE PROCEDURE GetStudents()
BEGIN
    SELECT * FROM Students;
END //

DELIMITER ;

-- Calling the stored procedure
CALL GetStudents();


-- Using a prepared statement with a parameter
SET @dept = 'CSE';

PREPARE stmt FROM
'SELECT * FROM Students WHERE department = ?';

-- Executing the prepared statement
EXECUTE stmt USING @dept;

-- Releasing the prepared statement
DEALLOCATE PREPARE stmt;


-- Creating a table following the 1NF structure
CREATE TABLE Student_1NF (
    student_id INT,
    student_name VARCHAR(50),
    subject VARCHAR(50),
    PRIMARY KEY (student_id, subject)
);


-- Creating Student_Info table for the 2NF structure
CREATE TABLE Student_Info (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50)
);

-- Selecting CollegeDB
USE CollegeDB;

-- Creating Student_Info table
CREATE TABLE Student_Info (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50)
);

-- Creating Student_Subjects table with a foreign key
-- This separates student details from subject details
CREATE TABLE Student_Subjects (
    student_id INT,
    subject VARCHAR(50),
    PRIMARY KEY (student_id, subject),
    FOREIGN KEY (student_id) REFERENCES Student_Info(student_id)
);

-- Inserting student records into Student_Info
INSERT INTO Student_Info VALUES
(1, 'Rahul'),
(2, 'Amit'),
(3, 'Priya');

-- Inserting subject records into Student_Subjects
INSERT INTO Student_Subjects VALUES
(1, 'DBMS'),
(1, 'Java'),
(2, 'DBMS'),
(3, 'Python');

-- Displaying records from Student_Info
SELECT * FROM Student_Info;

-- Displaying records from Student_Subjects
SELECT * FROM Student_Subjects;
