
import java.util.Scanner;
class FixedDeposit {
    String name;
    double amount;
    int duration;
    double rate;
    double interest;
    double maturityAmount;
    boolean withdrawn = false;

    // Constructor 1
    FixedDeposit(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }
    // Constructor 2
    FixedDeposit(String name, double amount, int duration) {
        this.name = name;
        this.amount = amount;
        this.duration = duration;
    }
    void calculateInterest() {
        switch (duration) {
            case 1:
                rate = 6;
                break;
            case 2:
                rate = 7;
                break;
            case 3:
                rate = 7.5;
                break;
            default:
                System.out.println("Invalid Duration");
                return;
        }
        interest = (amount * rate * duration) / 100;
        maturityAmount = amount + interest;

        System.out.println("Interest Rate: " + rate + "%");
        System.out.println("Interest Amount: " + interest);
        System.out.println("Maturity Amount: " + maturityAmount);
    }

    void withdraw() {

        if (duration >= 1 && !withdrawn) {

            System.out.println("Withdrawal allowed");
            System.out.println("Amount Received: " + maturityAmount);
            withdrawn = true;

        } else {
            System.out.println("Withdrawal not allowed");
        }
    }
}

public class Fixed_deposit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer Name:");
        String name = sc.nextLine();

        System.out.println("Enter Deposit Amount:");
        double amount = sc.nextDouble();

        if (amount <= 1000) {
            System.out.println("Deposit amount must be above 1000");
            return;
        }
        System.out.println("Select Duration:");
        System.out.println("1. One Year");
        System.out.println("2. Two Years");
        System.out.println("3. Three Years");

        int duration = sc.nextInt();
        FixedDeposit fd = new FixedDeposit(name, amount, duration);

        fd.calculateInterest();

        System.out.println("Do you want to withdraw? 1.Yes 2.No");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                fd.withdraw();
                break;
            case 2:
                System.out.println("Deposit continues");
                break;
            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}

