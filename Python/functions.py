
#positional arguments
def student(name, age):
    print(name, age)


student("Suraj", 21)


#keyword arguments
def student(name, age):
    print(name, age)


student(age=21, name="Suraj")



#default arguments
def greet(name="Guest"):
    print(f"Hello {name}")


greet("Suraj")
greet()


def add(a, b):
    return a + b


result = add(10, 20)

print(result)

def calculate(a, b):
    return a + b, a - b, a * b


addition, subtraction, multiplication = calculate(10, 5)

print(addition)
print(subtraction)
print(multiplication)