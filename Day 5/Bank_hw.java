import java.util.Scanner;
public class Bank_hw {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance[] = new int[15];
        //  15 customers
        for (int i = 0; i < 15; i++) {
            System.out.print("Enter customer " + (i + 1) + " balance: ");
            balance[i] = sc.nextInt();
        }
        //  balance
        for (int i = 0; i < 15; i++) {
            if (balance[i] >= 5000) {
                System.out.println("Customer " + (i + 1) + ": Above 5000");
            } 
            else {
                System.out.println("Customer " + (i + 1) + ": Below 5000");
            }
        }

        sc.close();
    }
}
