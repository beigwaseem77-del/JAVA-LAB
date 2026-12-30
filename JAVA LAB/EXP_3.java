class BankAccount {
    private int accountNumber;
    private double balance;
 
    // Constructor
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
 
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }
 
    // Getter for account number
    public int getAccountNumber() {
        return accountNumber;
    }
 
    // Getter for balance
    public double getBalance() {
        return balance;
    }
 
    // Setter for balance
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance! Balance cannot be negative.");
        }
    }
 
    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
 
    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal.");
        }
    }
 
    public static void main(String[] args) {
        BankAccount b = new BankAccount(101, 5000);
 
        System.out.println("Account Number: " + b.getAccountNumber());
        System.out.println("Initial Balance: " + b.getBalance());
 
        b.deposit(2000);
        System.out.println("Balance: " + b.getBalance());
 
        b.withdraw(1000);
        System.out.println("Balance: " + b.getBalance());
 
        // Test cases
        System.out.println("\nTesting invalid operations:");
 
        b.setBalance(-500);
        System.out.println("Balance: " + b.getBalance());
 
        b.withdraw(10000);
        System.out.println("Balance: " + b.getBalance());
 
        b.deposit(-200);
        System.out.println("Balance: " + b.getBalance());
    }
}