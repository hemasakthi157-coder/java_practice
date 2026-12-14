<<<<<<< HEAD
import java .util.Scanner;
 public class factorial {
    public static void main (String[] args){
    System.out.println("Enter a nummber:");
    Scanner sc = new Scanner(System.in);
    int a =sc.nextInt();
    System.out.println("Factoriall of "+a+"is:"+factorial(a));}

    
public static int factorial(int n){
    if(n==0){
         return 1;
    }
    return n*factorial(n-1);
 }
}
 
=======
import java .util.Scanner;
 public class factorial {
    public static void main (String[] args){
    System.out.println("Enter a nummber:");
    Scanner sc = new Scanner(System.in);
    int a =sc.nextInt();
    System.out.println("Factoriall of "+a+"is:"+factorial(a));}

    
public static int factorial(int n){
    if(n==0){
         return 1;
    }
    return n*factorial(n-1);
 }
}
 
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
