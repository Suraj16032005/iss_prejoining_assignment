# ISS Pre-Joining Assignment

A collection of beginner-friendly practice exercises for **Java, Python, and Database Management Systems (DBMS)**. The assignments cover core programming concepts through small, standalone examples.

## Repository Structure

```text
iss_prejoining_assignment/
|-- Java/
|   |-- Chapter_1/  # Classes and objects
|   |-- Chapter_2/  # Access modifiers, constructors, variables, and data types
|   |-- Chapter_3/  # Loops and control flow
|   |-- Chapter_4/  # Arrays and strings
|   `-- Chapter_5/  # OOP concepts such as inheritance and polymorphism
|-- Python/
|   `-- Basic language and collections exercises
|-- DBMS/
|   `-- iss_dbms_assignment.sql
`-- README.md
```

## Topics Covered

### Java

- Classes and objects
- Access modifiers
- Constructors
- Variables and data types
- Conditional statements and loops
- Arrays and strings
- Encapsulation
- Abstraction
- Inheritance and method overriding
- Polymorphism

### Python

- Constants and variables
- Data types and type conversion
- Conditional statements and loops
- Functions
- `*args` and `**kwargs`
- Lists and tuples
- Sets and dictionaries

### DBMS

- Database and table creation
- `INSERT`, `SELECT`, `UPDATE`, and `DELETE`
- Filtering with `WHERE`
- Sorting and limiting results
- Joins and unions
- Constraints and indexes
- Views
- Aggregate functions
- Stored procedures
- Prepared statements

## Prerequisites

- **Java:** JDK 8 or newer
- **Python:** Python 3.8 or newer
- **DBMS:** MySQL or MariaDB
- **Terminal:** Command Prompt or PowerShell

Verify the Java and Python installations:

```powershell
java -version
javac -version
python --version
```

## Running the Examples

### Java

Open Command Prompt or PowerShell in the repository directory.

```powershell
# Compile a Java source file
javac Java\Chapter_1\class_object_.java

# Run the compiled program
java -cp Java\Chapter_1 class_object_
```

For a Chapter 5 example:

```powershell
javac Java\Chapter_5\Polymorphism.java
java -cp Java\Chapter_5 Polymorphism
```

Replace the file and class names when running another example. Some Java files contain multiple classes, and the public class name must match the `.java` filename.

### Python

Run a Python file from the repository root:

```powershell
python Python\flow_control.py
```

Example:

```powershell
python Python\args_kwargs.py
```

### SQL

Open a MySQL client and execute the assignment script:

```sql
SOURCE C:/ProjectISS/iss_prejoining_assignment/DBMS/iss_dbms_assignment.sql;
```


The script creates a `CollegeDB` database containing sample students, departments, enrollments, employees, and teachers.


## Author

Suraj