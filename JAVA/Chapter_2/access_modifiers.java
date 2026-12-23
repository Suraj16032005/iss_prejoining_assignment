class Employee {

    private double salary = 50000;

    public void displaySalary() {
        System.out.println(salary);
    }

    protected void updateSalary(double amount) {
        salary = amount;
    }
}

public class access_modifiers {
    public static void main(String[] args) {

        Employee e1 = new Employee();

        // e1.salary = 60000; // Not allowed

        e1.displaySalary(); // Allowed
    }
}