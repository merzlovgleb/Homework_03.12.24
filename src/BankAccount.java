public class BankAccount {
    private String accountNumber;
    private String owner;
    private double balance;


    public BankAccount() {
        this.accountNumber = "";
        this.owner = "";
        this.balance = 0.0;
    }


    public BankAccount(String accountNumber, String owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
    }


    public BankAccount(String accountNumber, String owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }


    public String getAccountNumber() {
        return accountNumber;
    }


    public String getOwner() {
        return owner; // Возвращаем имя владельца
    }

    public double getBalance() {
        return balance;
    }


    public void setOwner(String owner) {
        this.owner = owner;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }


    public void withdraw(double amount, boolean allowOverdraft) {
        if (amount > 0) {
            if (allowOverdraft || balance >= amount) {
                balance -= amount;
            } else {
                System.out.println("Insufficient funds and overdraft not allowed.");
            }
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }
}
