import java.util.Scanner;

interface Bank {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
}

class SBI implements Bank {

    double balance = 1000;

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited Successfully");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn Successfully");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class InheritBank{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank b = new SBI();

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Enter amount:");
                double amount = sc.nextDouble();
                b.deposit(amount);
            }
            else if (choice == 2) {
                System.out.println("Enter amount:");
                double amount = sc.nextDouble();
                b.withdraw(amount);
            }
            else if (choice == 3) {
                System.out.println("Balance: " + b.getBalance());
            }
            else if (choice == 4) {
                System.out.println("Thank You");
            }
            else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}