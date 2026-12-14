<<<<<<< HEAD
import java.util.Scanner;
public class grade{
    public static void main(String[] args) { //void return type
        Scanner sa= new Scanner (System.in);
          int a,b,c,d,e;
          System.out.println("enter 5 sub mark ");
          a = sa.nextInt();
           b = sa.nextInt();
            c = sa.nextInt();
             d = sa.nextInt();
              e = sa.nextInt();
            int  sum = a+b+c+d+e;
              float avg = sum/5;
    if(avg>=91 && avg>=100){
        System.out.println("Grade A");}
      else if (avg>=90&&avg>=81){
        System.out.println("GRADE b");}
      else if (avg>=80&&avg>=71){
         System.out.println("GRADE c");}
      else if (avg>=70&&avg>=61){
        System.out.println("GRADE d");}
        else if (avg>=60&&avg>=50){
        System.out.println("GRADE d");}
    else{
        System.out.println("Fail");
    }
        
    }
}
=======
import java.util.Scanner;
public class grade{
    public static void main(String[] args) { //void return type
        Scanner sa= new Scanner (System.in);
          int a,b,c,d,e;
          System.out.println("enter 5 sub mark ");
          a = sa.nextInt();
           b = sa.nextInt();
            c = sa.nextInt();
             d = sa.nextInt();
              e = sa.nextInt();
            int  sum = a+b+c+d+e;
              float avg = sum/5;
    if(avg>=91 && avg>=100){
        System.out.println("Grade A");}
      else if (avg>=90&&avg>=81){
        System.out.println("GRADE b");}
      else if (avg>=80&&avg>=71){
         System.out.println("GRADE c");}
      else if (avg>=70&&avg>=61){
        System.out.println("GRADE d");}
        else if (avg>=60&&avg>=50){
        System.out.println("GRADE d");}
    else{
        System.out.println("Fail");
    }
        
    }
}
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
