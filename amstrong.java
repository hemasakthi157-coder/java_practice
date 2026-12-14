<<<<<<< HEAD
import java.util.Scanner;
public class amstrong{
    public static void main (String[] args){
    int num,temp,sum=0,len=0,original;
Scanner sc=new Scanner(System.in);
System.out.println("enter a no");
num=sc.nextInt();
temp=num;
original=num;
while(temp>0){
    int digit =temp %10;
    len++;
    temp/=10;
}
while(original>0){
    int digit=original % 10;
    sum+=(int)Math.pow(digit,len);
    original=original / 10;
}
if(num==sum){
    System.out.println("amstrong");
}
else{
    System.out.println("not a amstrong");
}
}
}
=======
import java.util.Scanner;
public class amstrong{
    public static void main (String[] args){
    int num,temp,sum=0,len=0,original;
Scanner sc=new Scanner(System.in);
System.out.println("enter a no");
num=sc.nextInt();
temp=num;
original=num;
while(temp>0){
    int digit =temp %10;
    len++;
    temp/=10;
}
while(original>0){
    int digit=original % 10;
    sum+=(int)Math.pow(digit,len);
    original=original / 10;
}
if(num==sum){
    System.out.println("amstrong");
}
else{
    System.out.println("not a amstrong");
}
}
}
>>>>>>> 0612763bb4077464c0fd81bdf8d4d3bfa584b7b5
