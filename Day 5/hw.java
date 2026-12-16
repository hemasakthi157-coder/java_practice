import java.util.Scanner;
public class hw {
    // Factorial using recursion
    static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    // Prime number checking
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;
        int reverse = 0;
        int count = 0;
        // Sum, reverse and digit count
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            reverse = reverse * 10 + digit;
            count++;
            temp = temp / 10;
        }
        // Palindrome checking
        boolean palindrome = (num == reverse);
        // Armstrong checking
        temp = num;
        int armstrongSum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            armstrongSum += (int) Math.pow(digit, count);
            temp = temp / 10;
        }
        boolean armstrong = (num == armstrongSum);
        // Prime checking
        boolean prime = isPrime(num);
        // Factorial of digit sum
        long fact = factorial(sum);
        // Display output
        System.out.println("\n NUMBER ANALYSIS");

        System.out.println("\nOriginal Number: " + num);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);
        System.out.println("Palindrome: " + (palindrome ? "Yes":"No"));
        System.out.println("Armstrong: " + (armstrong ? "Yes":"No"));
        System.out.println("Prime: " + (prime ? "Yes":"No"));
        System.out.println("Factorial of Digit Sum: " + fact);

        sc.close();
    }
}
