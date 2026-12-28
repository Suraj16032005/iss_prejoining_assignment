
import java.util.*;

class Student implements Comparable<Student> {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Default sorting based on student ID
    public int compareTo(Student s) {
        return Integer.compare(this.id, s.id);
    }

    // To print student details properly
    public String toString() {
        return id + " " + name;
    }

    // To identify duplicate students using ID
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student s = (Student) obj;
        return this.id == s.id;
    }

    public int hashCode() {
        return Objects.hash(id);
    }
}

public class collection {

    public static void main(String[] args) {

        // 1. LIST

        System.out.println("LIST");

        List<Integer> numbers = new ArrayList<>();

        numbers.add(30);
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);

        System.out.println(numbers);

        numbers.remove(Integer.valueOf(10));
        System.out.println("After removing: " + numbers);

        Collections.sort(numbers);
        System.out.println("Sorted list: " + numbers);


        // 2. SET

        System.out.println("\nSET");

        Set<Integer> marks = new HashSet<>();

        marks.add(80);
        marks.add(90);
        marks.add(70);
        marks.add(80);

        System.out.println(marks);

        marks.remove(90);
        System.out.println("After removing: " + marks);


        // 3. MAP

        System.out.println("\nMAP");

        Map<Integer, String> studentNames = new HashMap<>();

        studentNames.put(101, "Rahul");
        studentNames.put(102, "Amit");
        studentNames.put(103, "Priya");

        System.out.println(studentNames);

        System.out.println("Student with ID 101: "
                + studentNames.get(101));

        studentNames.remove(102);

        System.out.println("After removing: " + studentNames);


        // 4. LIST OF STUDENT OBJECTS

        System.out.println("\nLIST OF STUDENTS");

        List<Student> students = new ArrayList<>();

        students.add(new Student(103, "Priya"));
        students.add(new Student(101, "Rahul"));
        students.add(new Student(102, "Amit"));

        System.out.println(students);


        // 5. SET OF STUDENT OBJECTS

        System.out.println("\nSET OF STUDENTS");

        Set<Student> studentSet = new HashSet<>();

        studentSet.add(new Student(101, "Rahul"));
        studentSet.add(new Student(102, "Amit"));
        studentSet.add(new Student(101, "Rahul"));

        System.out.println(studentSet);


        // 6. MAP OF STUDENT OBJECTS

        System.out.println("\nMAP OF STUDENTS");

        Map<Student, Student> studentMap = new HashMap<>();

        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(102, "Amit");

        studentMap.put(s1, s2);

        System.out.println(studentMap);


        // 7. COMPARABLE - SORT BY ID

        System.out.println("\nSORTING USING COMPARABLE");

        Collections.sort(students);

        System.out.println(students);


        // 8. COMPARATOR - SORT BY NAME

        System.out.println("\nSORTING USING COMPARATOR");

        students.sort(Comparator.comparing(s -> s.name));

        System.out.println(students);


        // 9. COMPARATOR - SORT BY NAME IN DESCENDING ORDER

        students.sort(
                Comparator.comparing((Student s) -> s.name).reversed()
        );

        System.out.println("Descending order: " + students);
    }
}
