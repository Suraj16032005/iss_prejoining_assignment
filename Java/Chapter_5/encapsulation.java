class BankAccount {

    // Private data members
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Getter
    public String getAccountHolder() {
        return accountHolder;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal");
        }
    }
}

public class encapsulation {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Suraj", 10000);

        System.out.println("Account Holder: " +
                           account.getAccountHolder());

        account.deposit(5000);

        account.withdraw(2000);

        System.out.println("Final Balance: " +
                           account.getBalance());
    }
}