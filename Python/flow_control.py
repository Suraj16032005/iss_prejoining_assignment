age=21

if age>=18:
    print("You are eligible to vote.")
else:
    print("You are not eligible to vote.")


age =16
if(age>=18):
    print("You are eligible to vote.")
elif(age>=16):
    print("You are eligible to apply for a learner's permit.")
else:
    print("You are not eligible to vote or apply for a learner's permit.")

#nested loops

age = 21
has_id = True

if age >= 18:
    if has_id:
        print("Entry allowed")
    else:
        print("ID required")
else:
    print("Entry denied")



#for loop
for i in range(5):
    print(i)



for i in range(1, 10, 2):
    print(i)


languages = ["Python", "Java", "C++"]

for language in languages:
    print(language) 


languages = ["Python", "Java", "C++"]

for index, language in enumerate(languages):
    print(index, language)

i = 1

while i <= 5:
    print(i)
    i += 1

for i in range(1, 10):

    if i == 5:
        break

    print(i)



for i in range(1, 6):

    if i == 3:
        continue

    print(i)


age=(int)(input("enter your age: "))

if age >= 18:
    pass
else:
    print("Not eligible")