class ATM {
    String customerName;
    int customerId;
    String accountType;
    double balance;
    double minimumBalance;
    ATM(String name, int id, String type, double bal, double min) {
        customerName = name;
        customerId = id;
        accountType = type;
        balance = bal;
        minimumBalance = min;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
    void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}
// Main Class
public class AtmMachine {
    public static void main(String[] args) {
        ATM c1 = new ATM("Hema", 101, "Savings", 10000, 1000);
        ATM c2 = new ATM("Priya", 102, "Current", 8000, 1000);
        c1.displayDetails();
        c1.deposit(2000);
        c1.withdraw(5000);
        c1.checkBalance();
        System.out.println("----------------");
        c2.displayDetails();
        c2.checkBalance();
    }
}
