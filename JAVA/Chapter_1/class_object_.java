
class BankAccount {

    // Instance variables (State)
    String accountHolder;
    long accountNumber;
    double balance;

    // Method (Behaviour)
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}

public class class_object_ {
    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount();

        acc1.accountHolder = "Suraj";
        acc1.accountNumber = 123456;
        acc1.balance = 10000;

        acc1.deposit(5000);
        acc1.withdraw(2000);
        acc1.displayBalance();
    }
}
