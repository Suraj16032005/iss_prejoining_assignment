########################sets####################



a={10, 20, 30, 40, 50}

print(a)

#we will notice that the order of elements in the set is not guaranteed to be the same as the order in which they were added.

a.add(60) # adds 60 to the set a
print(a)


a.add(10) # adds 10 to the set a, but since 10 is already present in the set, it will not be added again.
print(a)

#stores only unique elements


print(a.intersection({30, 40, 50, 60, 70}))

a.union({30, 40, 50, 60, 70})
print(a)


## union and intersection doesnt change the original set, it returns a new set with the union or intersection of the two sets.


#########################dicts##################################

a={"name": "suraj", "surname": "nair", "age": 21, 5: True}
print(a)
print(a.keys())
print(a.values())

a.update({"age": 22}) # updates the value of the key "age" to 22
print(a)
a.update({"isStudent": True}) # adds a new key-value pair to the dictionary a
print(a)
