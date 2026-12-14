public class fibonacci {
    public static void main(String[] args){
        int a=0;
        int b=1;
        int n=10;
        System.out.println(a+" " +b+ " ");
        for(int i= 2;i <=n;i ++){
            int c=a+b;
            System.out.println(c+" ");
            a=b;
            b=c;
        }
    }
}
/*  using method  == METHOD 
public class fibonacci{
    static int fibbo(int n){
        if(n==0){
            return 0;
        }
        else if (n==1){
            return 1;
        }
        else{

            return fibbo(n-1)+fibbo(n-2);
        }
    }
    public static void main(String[] args){

        }
    }
*/