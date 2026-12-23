

// Parent class - common details shared by all employees
class Employee {

    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
    }

    void work() {
        System.out.println(name + " is working.");
    }
}

// Single inheritance: Developer inherits Employee
class Developer extends Employee {

    String programmingLanguage;

    Developer(String name, int id, String programmingLanguage) {
        super(name, id); // Call the parent constructor
        this.programmingLanguage = programmingLanguage;
    }

    
    void work() {
        System.out.println(name + " is writing code in " + programmingLanguage);
    }

    void writeCode() {
        System.out.println(name + " is developing a software application.");
    }
}

// Multilevel inheritance: SeniorDeveloper inherits Developer,
// and Developer already inherits Employee
class SeniorDeveloper extends Developer {

    int experience;

    SeniorDeveloper(String name, int id, String language, int experience) {
        super(name, id, language);
        this.experience = experience;
    }

    void conductMeeting() {
        System.out.println(name + " is conducting a technical meeting.");
    }

    void showExperience() {
        System.out.println("Experience: " + experience + " years");
    }
}

// Hierarchical inheritance: Both Developer and Manager
// inherit from the same Employee class
class Manager extends Employee {

    int teamSize;

    Manager(String name, int id, int teamSize) {
        super(name, id);
        this.teamSize = teamSize;
    }

   
    void work() {
        System.out.println(name + " is managing a team of " + teamSize + " people.");
    }
}

// Interface 1
interface Coder {
    void writeCode();
}

// Interface 2
interface Tester {
    void testCode();
}

// Multiple inheritance through interfaces:
// Java does not allow extending multiple classes,
// but a class can implement multiple interfaces.
class FullStackDeveloper extends Employee implements Coder, Tester {

    FullStackDeveloper(String name, int id) {
        super(name, id);
    }

  
    public void writeCode() {
        System.out.println(name + " is writing frontend and backend code.");
    }

   
    public void testCode() {
        System.out.println(name + " is testing the application.");
    }
}

// Hybrid inheritance: Combining class inheritance
// with multiple interface implementation
class TechnicalLead extends SeniorDeveloper implements Tester {

    TechnicalLead(String name, int id, String language, int experience) {
        super(name, id, language, experience);
    }

  
    public void testCode() {
        System.out.println(name + " is reviewing and testing the team's code.");
    }

    void assignTasks() {
        System.out.println(name + " is assigning tasks to developers.");
    }
}

// Main class
public class inheritance_overriding {

    public static void main(String[] args) {

        System.out.println("----- SINGLE INHERITANCE -----");

        Developer dev = new Developer("Rahul", 101, "Java");
        dev.displayDetails();
        dev.work();
        dev.writeCode();


        System.out.println("\n----- MULTILEVEL INHERITANCE -----");

        SeniorDeveloper senior = new SeniorDeveloper("Amit", 102, "Python", 5);
        senior.displayDetails();
        senior.work();
        senior.showExperience();
        senior.conductMeeting();


        System.out.println("\n----- HIERARCHICAL INHERITANCE -----");

        Manager manager = new Manager("Priya", 103, 8);
        manager.displayDetails();
        manager.work();


        System.out.println("\n----- MULTIPLE INHERITANCE -----");

        FullStackDeveloper fullStack = new FullStackDeveloper("Karan", 104);
        fullStack.displayDetails();
        fullStack.writeCode();
        fullStack.testCode();


        System.out.println("\n----- HYBRID INHERITANCE -----");

        TechnicalLead lead = new TechnicalLead("Sneha", 105, "Java", 7);
        lead.displayDetails();
        lead.work();
        lead.showExperience();
        lead.testCode();
        lead.assignTasks();
    }
}
