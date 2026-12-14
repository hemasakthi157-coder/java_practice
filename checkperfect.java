<<<<<<< HEAD
import java.util.Scanner;
public class checkperfect{
    public static void main (String[] args)
    {
        int sum  =0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num =sc.nextInt();
        for (int i=1;i<num;i++){
            if(num %i==0){
                sum+=i;
            }
        }
        if(sum==num){
            System.out.println("is a perfect square");
        }
        else {
            System.out.println("not a perfect square ");
        }
    }
}
=======
import java.util.Scanner;
public class checkperfect{
    public static void main (String[] args)
    {
        int sum  =0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num =sc.nextInt();
        for (int i=1;i<num;i++){
            if(num %i==0){
                sum+=i;
            }
        }
        if(sum==num){
            System.out.println("is a perfect square");
        }
        else {
            System.out.println("not a perfect square ");
        }
    }
}
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
