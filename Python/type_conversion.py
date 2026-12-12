a = 10       # Integer
b = 2.5      # Float

c = a + b

print(c)
print(type(c))


a = 4
b = 2

result = a / b

print(result)
print(type(result))

#implicit type conversion (type casting) is done automatically by Python when performing operations between different data types. For example, when an integer and a float are used in an arithmetic operation, the integer is automatically converted to a float before the operation is performed.
#learning: arithmetic between an integer and a float results in a float.
# / operation always results in a float, even if the result is a whole number.

a = "100"

b = int(a)

print(b)
print(type(b))

print(int(10.8))  # 10
print(int(9.5))   # 9


age = 21

age = str(age)

print(age)
print(type(age))

print(bool(1))       # True
print(bool(0))       # False
print(bool(""))      # False
print(bool("Hello")) # True


#learning: The following values are considered false:
# - 0
# - 0.0
# - "" (empty string)
# - [ ] (empty list)
# - () (empty tuple)
# - {} (empty dictionary)
# - set() (empty set)
# - None
##


a = [10, 20, 30]

print(tuple(a))  # (10, 20, 30)
print(set(a))    # {10, 20, 30}

numbers = [10, 20, 20, 30, 30]

unique_numbers = set(numbers)

print(unique_numbers)

age = input("Enter your age: ")

print(type(age))

#learning: The input() function always returns a string, so if you want to perform arithmetic operations on the input, you need to convert it.

