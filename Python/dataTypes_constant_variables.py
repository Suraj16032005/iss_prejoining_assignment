#Variables are used to store data in a program.

name="Suraj"
age=21
height=5.8
height_in_cm=182
gender='m'
is_student=True


print(name)
print(age)
print(height)
print(height_in_cm)
print(gender)
print(is_student)


#Naming conventions for variables:
#1. Variable names can contain ONLY letters, numbers, and underscores.
#2. Variable names cannot start with a number.
#3. Variable names cannot contain spaces.
#4. Variable names cannot be a reserved keyword in Python.


#Python is dynamically typed language, which means you do not need to declare the type of variable while creating it. The type of variable is inferred from the value assigned to it.

#Datatypes in Python:
#1. int: Integer data type is used to store whole numbers.

a = 10
b = 3

print(a + b)  # Addition
print(a - b)  # Subtraction
print(a * b)  # Multiplication
print(a / b)  # Division
print(a // b) # Floor division
print(a % b)  # Modulus (remainder)
print(a ** b) # Exponentiation


#2 Str: String data type is used to store text data.

first_name = "Suraj"
last_name = 'Nair'
# we can use either single quotes or double quotes to define a string in Python.

full_name = first_name + " " + last_name

print(full_name)


name = "Python"

print(name[0])
print(name[1])
print(name[-1])

#concept of f strings:

name = "Suraj"
age = 21

print(f"My name is {name} and I am {age} years old.")

#3 boolean:

is_student = True
is_employed = False

print(is_student)
print(is_employed)