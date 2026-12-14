<<<<<<< HEAD
import java.util.Scanner;
public class simpleintrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Principal Amount:");
        double p = sc.nextDouble();
        System.out.println("Enter Time:");
        double t = sc.nextDouble();
        System.out.println("Enter Rate:");
        double r = sc.nextDouble();
        double si = (p * t * r) / 100;
        System.out.println("Simple Interest = " + si);
        sc.close();
    }
}
=======
import java.util.Scanner;
public class simpleintrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Principal Amount:");
        double p = sc.nextDouble();
        System.out.println("Enter Time:");
        double t = sc.nextDouble();
        System.out.println("Enter Rate:");
        double r = sc.nextDouble();
        double si = (p * t * r) / 100;
        System.out.println("Simple Interest = " + si);
        sc.close();
    }
}
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
