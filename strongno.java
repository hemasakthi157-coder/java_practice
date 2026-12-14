<<<<<<< HEAD
import java.util.Scanner;
public class strongno {
    public static void main(String[] args){
        Scanner a= new Scanner(System.in);
        System.out.println("enter a no:");
        int num =a.nextInt();
        int temp  =num;
        int sum =0;
        while(num>0){
            int digit=num%10;
            int fact=1;
            for(int i=1;i <= digit;i++){
                fact = fact *i;
            }
            sum =sum+fact;
            num =num/10;
        }
        if(sum==temp){
            System.out.println(temp +"is a strong number");
        }
        else{
            System.out.println(temp +"is not a strong number");
        }
     a.close();
}
}
=======
import java.util.Scanner;
public class strongno {
    public static void main(String[] args){
        Scanner a= new Scanner(System.in);
        System.out.println("enter a no:");
        int num =a.nextInt();
        int temp  =num;
        int sum =0;
        while(num>0){
            int digit=num%10;
            int fact=1;
            for(int i=1;i <= digit;i++){
                fact = fact *i;
            }
            sum =sum+fact;
            num =num/10;
        }
        if(sum==temp){
            System.out.println(temp +"is a strong number");
        }
        else{
            System.out.println(temp +"is not a strong number");
        }
     a.close();
}
}
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
