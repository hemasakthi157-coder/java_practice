import java.util.Scanner;
class CalculatorBase {
    void calculate() {
        System.out.println("Basic Calculator");
    }
}
class Calculator extends CalculatorBase {
    // 1. Addition - Overloading
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {
        return a + b;
    }

    // 2. Subtraction
    int subtract(int a, int b) {
        return a - b;
    }

    // 3. Multiplication
    int multiply(int a, int b) {
        return a * b;
    }

    // 4. Division
    double divide(int a, int b) {
        return (double) a / b;
    }

    // 5. Modulus
    int modulus(int a, int b) {
        return a % b;
    }

    // 6. Square
    int square(int a) {
        return a * a;
    }

    // 7. Cube
    int cube(int a) {
        return a * a * a;
    }

    // 8. Maximum
    int maximum(int a, int b) {
        if (a > b)
            return a;
        else
            return b;
    }

    // 9. Minimum
    int minimum(int a, int b) {
        if (a < b)
            return a;
        else
            return b;
    }

    // 10. Average
    double average(int a, int b) {
        return (a + b) / 2.0;
    }

    // 11. Percentage
    double percentage(int a, int b) {
        return (a * b) / 100.0;
    }

    // 12. Power
    int power(int a, int b) {
        int result = 1;

        for (int i = 1; i <= b; i++) {
            result = result * a;
        }

        return result;
    }

    // Overriding
    void calculate() {
        System.out.println("Advanced Calculator");
    }
}

public class CalculatorProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CalculatorBase obj = new Calculator();
        Calculator cal = new Calculator();

        obj.calculate();

        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Modulus");
        System.out.println("6.Square");
        System.out.println("7.Cube");
        System.out.println("8.Maximum");
        System.out.println("9.Minimum");
        System.out.println("10.Average");
        System.out.println("11.Percentage");
        System.out.println("12.Power");

        System.out.println("Enter choice:");
        int choice = sc.nextInt();

        int a, b;

        switch (choice) {

            case 1:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.add(a, b));
                break;

            case 2:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.subtract(a, b));
                break;

            case 3:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.multiply(a, b));
                break;

            case 4:
                a = sc.nextInt();
                b = sc.nextInt();
                if (b != 0)
                    System.out.println(cal.divide(a, b));
                else
                    System.out.println("Cannot divide by zero");
                break;

            case 5:
                a = sc.nextInt();
                b = sc.nextInt();
                if (b != 0)
                    System.out.println(cal.modulus(a, b));
                else
                    System.out.println("Cannot divide by zero");
                break;

            case 6:
                a = sc.nextInt();
                System.out.println(cal.square(a));
                break;

            case 7:
                a = sc.nextInt();
                System.out.println(cal.cube(a));
                break;

            case 8:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.maximum(a, b));
                break;

            case 9:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.minimum(a, b));
                break;

            case 10:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.average(a, b));
                break;

            case 11:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.percentage(a, b));
                break;

            case 12:
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println(cal.power(a, b));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
