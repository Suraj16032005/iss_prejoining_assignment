



###########LISTS####################

a=[10,20,30,40,50]
b=['suraj', "nair", 10, 21, True]


print(a[0])
print(a[1])
print(a[-1])

print(b[0])
print(b[1])
print(b[-1])

# hence we understand that lists can contain elements of different data types, including integers, strings, and booleans.


a.append(60) # adds 60 to the end of the list a that means list is mutable
print(a)

a.count(10) # counts the number of occurrences of 10 in the list a
print(a.count(10))

c=a.copy() # creates a copy of the list a and assigns it to c
print(c)    
print(c==a) # checks if c and a are equal
a.index(30) # returns the index of the first occurrence of 30 in the list a
print(a.index(30))

a.reverse() # reverses the order of elements in the list a
print(a)



###############TUPLES###################

c=(10,20,30,40,50)
print(c)
d=('suraj', "nair", 10, 21, True) 
print(d)

# c.append(60)
#  # this will give an error because tuples are immutable

#use tuples when you want to store a collection of items that should not be changed throughout the program.



