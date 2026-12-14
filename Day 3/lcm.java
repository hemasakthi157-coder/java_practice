import java.util.Scanner;  //user defi
public class lcm {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a first num");
        int a  =sc.nextInt();
        System.out.println("enter b second no:");
        int b=sc.nextInt();
        Math.max(a,b);
            int temp=b;
            b=a%b;
            a=temp;
        
        int lcm=(a*b)/a;
        System.out.println("lcm " + lcm);
    }
    }
/* public class lcm{
       public static void main(String[] args){
       int a=12;
       int b=18;
       int c=1;
       int l=Math.max(a,b);
       for(int i=2;i<=l;i++){
       if(a%i==0 && b%i==0){
       c*=i;
       }
    }
       System.out.print("LCM is "+  c);
}
}
*/ 
    

