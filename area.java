<<<<<<< HEAD
import java.util.Scanner;

public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.println("4. Square");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        if(choice == 1) {
            System.out.println("Enter radius:");
            double r = sc.nextDouble();
            double area = 3.14 * r * r;
            System.out.println("Area = " + area);
        }
        else if(choice == 2) {
            System.out.println("Enter length:");
            double l = sc.nextDouble();
            System.out.println("Enter breadth:");
            double b = sc.nextDouble();
            double area = l * b;
            System.out.println("Area = " + area);
        }
        else if(choice == 3) {
            System.out.println("Enter base:");
            double base = sc.nextDouble();
            System.out.println("Enter height:");
            double h = sc.nextDouble();
            double area = 0.5 * base * h;
            System.out.println("Area = " + area);
        }
        else if(choice == 4) {
            System.out.println("Enter side:");
            double s = sc.nextDouble();
            double area = s * s;
            System.out.println("Area = " + area);
        }
        else {
            System.out.println("Invalid Choice");
        }
        sc.close();
    }
}

=======
import java.util.Scanner;

public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.println("4. Square");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        if(choice == 1) {
            System.out.println("Enter radius:");
            double r = sc.nextDouble();
            double area = 3.14 * r * r;
            System.out.println("Area = " + area);
        }
        else if(choice == 2) {
            System.out.println("Enter length:");
            double l = sc.nextDouble();
            System.out.println("Enter breadth:");
            double b = sc.nextDouble();
            double area = l * b;
            System.out.println("Area = " + area);
        }
        else if(choice == 3) {
            System.out.println("Enter base:");
            double base = sc.nextDouble();
            System.out.println("Enter height:");
            double h = sc.nextDouble();
            double area = 0.5 * base * h;
            System.out.println("Area = " + area);
        }
        else if(choice == 4) {
            System.out.println("Enter side:");
            double s = sc.nextDouble();
            double area = s * s;
            System.out.println("Area = " + area);
        }
        else {
            System.out.println("Invalid Choice");
        }
        sc.close();
    }
}

>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
