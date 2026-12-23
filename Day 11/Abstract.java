// shape kandupudikanum override use pananum  circlee ku then circle perimeter ku =2pir 
// square ku find pannanumu  side uh thva athuvey sqayre perimeter = 4a
//inhertance use panni
//triangle 1/2*b*h then  perimeter ku base* side1* side 

import java.util.Scanner;

// Parent Class
class Shape {

    void area() {
        System.out.println("Area of Shape");
    }

    void perimeter() {
        System.out.println("Perimeter of Shape");
    }
}

// Circle Child Class
class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    void area() {
        System.out.println("Circle Area: " +
                (Math.PI * radius * radius));
    }

    @Override
    void perimeter() {
        System.out.println("Circle Perimeter: " +
                (2 * Math.PI * radius));
    }
}

// Square Child Class
class Square extends Shape {

    double side;

    Square(double s) {
        side = s;
    }

    @Override
    void area() {
        System.out.println("Square Area: " +
                (side * side));
    }

    @Override
    void perimeter() {
        System.out.println("Square Perimeter: " +
                (4 * side));
    }
}

// Triangle Child Class
class Triangle extends Shape {

    double base, height, side1, side2;

    Triangle(double b, double h, double s1, double s2) {
        base = b;
        height = h;
        side1 = s1;
        side2 = s2;
    }

    @Override
    void area() {
        System.out.println("Triangle Area: " +
                (0.5 * base * height));
    }

    @Override
    void perimeter() {
        System.out.println("Triangle Perimeter: " +
                (base + side1 + side2));
    }
}

// Main Class
public class Abstract {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SHAPE CALCULATOR =====");
        System.out.println("1. Circle");
        System.out.println("2. Square");
        System.out.println("3. Triangle");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        // Parent reference
        Shape obj;

        switch (choice) {

            case 1:
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();

                obj = new Circle(r);

                obj.area();
                obj.perimeter();
                break;

            case 2:
                System.out.print("Enter side: ");
                double s = sc.nextDouble();

                obj = new Square(s);

                obj.area();
                obj.perimeter();
                break;

            case 3:
                System.out.print("Enter base: ");
                double b = sc.nextDouble();

                System.out.print("Enter height: ");
                double h = sc.nextDouble();

                System.out.print("Enter side 1: ");
                double s1 = sc.nextDouble();

                System.out.print("Enter side 2: ");
                double s2 = sc.nextDouble();

                obj = new Triangle(b, h, s1, s2);

                obj.area();
                obj.perimeter();
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}

//-------------------------------------------
// interface use pannanum bank prgm deposit withdraw balance check,get balance();
 