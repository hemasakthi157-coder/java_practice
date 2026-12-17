import java .util.Arrays;
import java.util.Scanner;
public class Basic2d{
    public static void main(String[] args){
        int[][] array=new int[2][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array[0].length;j++){
               array[i][j]=sc.nextInt();
               
               System.out.print(Arrays.deepToString(array));
            }
        }

        sc.close();
    }  
    
}
 