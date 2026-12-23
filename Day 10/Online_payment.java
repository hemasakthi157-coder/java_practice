import java.util.Scanner;
class Payment {
    
    String customerName;
    double amount;
    Payment(String name, double amt) {
        customerName = name;
        amount = amt;
    }
}
class UPI extends Payment {

    UPI(String name, double amt) {
        super(name, amt);
    }
    void paymentDetails() {

        double charge = amount * 1 / 100;
        double total = amount + charge;
        System.out.println("UPI Payment");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Payment Amount: " + amount);
        System.out.println("UPI Charge: " + charge);
        System.out.println("Total Amount: " + total);
    }
}
class Cart extends Payment {

    Cart(String name, double amt) {
        super(name, amt);
    }

    void paymentDetails() {
        double charge = amount * 2 / 100;
        double total = amount + charge;
        System.out.println("Cart Payment");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Payment Amount: " + amount);
        System.out.println("Cart Charge: " + charge);
        System.out.println("Total Amount: " + total);
    }
}
public class Online_payment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Customer Name:");
        String name = sc.nextLine();
        System.out.println("Enter Payment Amount:");
        double amount = sc.nextDouble();
        System.out.println("Select Payment Method:");
        System.out.println("1. UPI");
        System.out.println("2. Cart");
        int choice = sc.nextInt();

        if (choice == 1) {
            UPI upi = new UPI(name, amount);
            upi.paymentDetails();
        } else if (choice == 2) {
            Cart cart = new Cart(name, amount);
            cart.paymentDetails();
        } else {
            System.out.println("Invalid Payment Method");
        }
        sc.close();
    }
}
