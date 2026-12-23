import java.util.Scanner;

// Parent Class
class SmartPhone {

    void battery() {
        System.out.println("Smartphone Battery");
    }

    // Method Overloading
    int battery(int charge) {
        return charge;
    }

    int battery(int charge, int usage) {
        return charge - usage;
    }
}

// Child Class 1
class Samsung extends SmartPhone {

    void battery() {
        System.out.println("Samsung Battery");
    }
}

// Child Class 2
class Iphone extends SmartPhone {

    void battery() {
        System.out.println("Iphone Battery");
    }
}

// Child Class 3
class OnePlus extends SmartPhone {

    void battery() {
        System.out.println("OnePlus Battery");
    }
}

// Main Class
public class SmartPhonePrg {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SmartPhone obj;

        System.out.println("1. Samsung");
        System.out.println("2. Iphone");
        System.out.println("3. OnePlus");

        System.out.println("Enter choice:");
        int choice = sc.nextInt();

        if (choice == 1) {
            obj = new Samsung();
        }
        else if (choice == 2) {
            obj = new Iphone();
        }
        else {
            obj = new OnePlus();
        }

        // Method Overriding
        obj.battery();

        // Method Overloading
        System.out.println("Enter battery percentage:");
        int charge = sc.nextInt();

        System.out.println("Battery: " + obj.battery(charge) + "%");

        System.out.println("Enter battery usage:");
        int usage = sc.nextInt();

        System.out.println("Remaining Battery: " +
        obj.battery(charge, usage) + "%");

        sc.close();
    }
}
