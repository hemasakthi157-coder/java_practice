
import java.util.Scanner;

public class Starpattern {
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i % 2 == 1) {

                for (int j = 1; j <= n; j++) {
                    System.out.print("*");
                }

            } else if (i == 2) {

                System.out.print("*");

            } else {

                for (int s = 1; s <= n - 2; s++) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }
    }
}
