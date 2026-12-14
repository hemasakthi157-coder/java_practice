<<<<<<< HEAD
import java .util.Scanner;
public class checkprime {
     public static void main (String[] args){
        int num,count=0;
Scanner sc=new Scanner(System.in);
System.out.println("ENter a no");
num=sc.nextInt();
for (int i=1;i<=num;i++){
    if(num%i==0){
        count++;
    }
}
if(count==2){
    System.out.print(num+"is a prime  no");
}
else{
    System.out.print(num+"is not a prime no");
}
sc.close();
    }
}

=======
import java .util.Scanner;
public class checkprime {
     public static void main (String[] args){
        int num,count=0;
Scanner sc=new Scanner(System.in);
System.out.println("ENter a no");
num=sc.nextInt();
for (int i=1;i<=num;i++){
    if(num%i==0){
        count++;
    }
}
if(count==2){
    System.out.print(num+"is a prime  no");
}
else{
    System.out.print(num+"is not a prime no");
}
sc.close();
    }
}

>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
