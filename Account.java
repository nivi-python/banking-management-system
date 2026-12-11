public class Account {
    private int accountNo;
    private String name;
    private double balance;

    public Account(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    // Encapsulation - private ku getter
    public int getAccountNo() { return accountNo; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: Rs." + amount);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: Rs." + amount);
        }
    }

    // Polymorphism - Method Overriding ku base
    public void showDetails() {
        System.out.println("Acc No: " + accountNo + " | Name: " + name + " | Balance: Rs." + balance);
    }
}
