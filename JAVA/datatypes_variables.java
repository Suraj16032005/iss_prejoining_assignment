class Employee {

    int employeeId = 101;

    String name = "Suraj";
    String company = "XYZ";
    double salary = 45000.50;

    char grade = 'A';

    boolean isPermanent = true;

    //these all are instance variables because these variables are difference for different instances of this class. hence called instance variables.
    
    // Static variable: means it doesn't belong to any particular object but it remains same for the entire class
    static String parentCompany = "ABC Technologies";



void display() {

        // Local variable
        int bonus = 5000;
        System.out.println(this.name);
        System.out.println(this.company);
        System.out.println(bonus);
    }

}

public class datatypes_variables{
    public static void main(String args[]){
        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.name = "Suraj";
        e2.name = "Rahul";

        e1.display();
        e2.display();   
    }
}

