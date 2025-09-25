class BankAccount {
    // Encapsulated fields (private)
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getters and Setters (Encapsulation)
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {  // protected for child classes
        this.balance = balance;
    }

    // Common method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount!");
        }
    }
}

// Child Class 1 Inheritance
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);  // call parent constructor
        this.interestRate = interestRate;
    }

    // Add interest feature specific to SavingsAccount
    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        setBalance(getBalance() + interest);
        System.out.println("Interest added: " + interest);
    }
}

// Child Class 2 (Inheritance)
class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolder, double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Override withdraw method to allow overdraft
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && getBalance() + overdraftLimit >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn (with overdraft if needed): " + amount);
        } else {
            System.out.println("Exceeds overdraft limit!");
        }
    }
}

// Main class to test the program
public class BankingSystem {
    public static void main(String[] args) {
        // Create Savings Account
        SavingsAccount savings = new SavingsAccount("S001", "LazorDev", 1000.0, 5.0);
        savings.deposit(500);
        savings.addInterest();
        System.out.println("Savings Account Balance: " + savings.getBalance());

        System.out.println();

        // Create Current Account
        CurrentAccount current = new CurrentAccount("C001", "Bob", 2000.0, 500.0);
        current.withdraw(2300); // allows overdraft
        System.out.println("Current Account Balance: " + current.getBalance());
    }
}