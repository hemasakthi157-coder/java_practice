import java.util.Scanner;
public class wings{
    public static void main(String[] args) {
        System.out.println("enter a no");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {//upper
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int s = 1; s <= 2 * (n - i); s++) {
                System.out.print(" ");
            }
            for (int j = i; j >= 1; j--) {
                if (i != n) {
                    System.out.print(j);
                }
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {//lower
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int s = 1; s <= 2 * (n - i); s++) {
                System.out.print(" ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
