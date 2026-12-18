def add(*args):
    total = 0

    for num in args:
        total += num

    print(total)




add(10, 20)
add(10, 20, 30)
add(10, 20, 30, 40, 50)



def student(age, college, name, cgpa):
    print(age, college, name, cgpa)

student(age=21, college="SPIT", cgpa=9.25, name="Suraj")


#args is used to pass a variable number of positional arguments to a function. It allows you to pass any number of arguments, which are then accessible as a tuple within the function.
#kwargs is used to pass a variable number of keyword arguments to a function. It allows you to pass any number of named arguments, which are then accessible as a dictionary within the function.