import java.util.Scanner;

public class amstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no");
        int num = sc.nextInt();
        int temp = num;
        int original = num;
        int len = 0;

        // Calculate the number of digits
        while (temp > 0) {
            int digit = temp % 10;
            len++;
            temp /= 10;
        }

        // Calculate sum of digits raised to the power of length
        int sum = 0;
        while (original > 0) {
            int digit = original % 10;
            sum += (int) Math.pow(digit, len);
            original /= 10;
        }

        if (num == sum) {
            System.out.println("amstrong");
        } else {
            System.out.println("not a amstrong");
        }
    }
}