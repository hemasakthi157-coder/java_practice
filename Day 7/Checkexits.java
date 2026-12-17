import java.util.Scanner;

public class Checkexits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "Hello Java";
        System.out.println("Enter a word:");
        String word = sc.nextLine();
        if (str.contains(word)) {
            System.out.println("String exists");
        } else {
            System.out.println("String not exists");
        }
    }
}