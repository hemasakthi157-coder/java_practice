public class gcd {
       public static int findGcd(int a ,int b){
       int gcd=0;
       int min=Math.min(a,b);
       for(int i=1;i<=min;i++){
       if(a % i == 0 && b % i == 0){
         gcd=i; 
    }
}
       return gcd;
}    
public static void main(String[] args){
    int a=12;
    int b=18;
    System.out.println("GCD is " +findGcd(a,b));
}
}
