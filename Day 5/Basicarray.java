import java.util.Arrays;

public class Basicarray {
    public static void main(String[] arg){
        int []arr=new int[5];// array declaration
        int[] nums={1,2,3,4,5};//initialization
        int size=5; //user ta irunthu size vangi pannurathuku
        int [] arr1=new int[size];
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        System.out.println(arr[0]);
       System.out.println (Arrays.toString(arr));
       for(int i=0;i<arr.length;i++){
        if (i==0){
            continue;
        }
        arr[i+1]=i+1;
       }
    }

}

 