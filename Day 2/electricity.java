import java.util.Scanner;

public class electricity {
    public static void main(String[] args) {
        System.out.println("Enter the units consumed: ");
        try (Scanner a = new Scanner(System.in)) {
            float x = a.nextFloat();
            float b = 4.5f * x;
            float c = b + 150;
            System.out.println(c);
        }
    }
}
