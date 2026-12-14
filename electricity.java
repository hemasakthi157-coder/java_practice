<<<<<<< HEAD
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
=======
import java.util.Scanner;
public class electricity {
    public static void main(String[] args) {
        Scanner a= new Scanner (System.in){
          float x= a.nextFloat();
          float b = (4.5 * a);
          System.out.println(b);    

        }
    }
}
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
