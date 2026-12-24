
class Student {

    String name;
    int age;
    double cgpa;

    // 1. No-argument constructor
    Student() {
        this("Unknown", 18, 0.0);
        System.out.println("No-argument constructor called");
    }

    // 2. Parameterised constructor (one parameter)
    Student(String name) {
        this(name, 18, 0.0);
        System.out.println("One-parameter constructor called");
    }

    // 3. Parameterised constructor (two parameters)
    Student(String name, int age) {
        this(name, age, 0.0);
        System.out.println("Two-parameter constructor called");
    }

    // 4. Parameterised constructor (three parameters)
    Student(String name, int age, double cgpa) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        System.out.println("Three-parameter constructor called");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("-------------------");
    }
}

public class constructors {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.display();

        Student s2 = new Student("Suraj");
        s2.display();

        Student s3 = new Student("Rahul", 21);
        s3.display();

        Student s4 = new Student("Amit", 22, 9.25);
        s4.display();
    }
}
