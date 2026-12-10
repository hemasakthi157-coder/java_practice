import java.util.Scanner;
public class catmouse{
    public static void main(String [] args){
        Scanner a= new Scanner(System.in);
int catA=180;
int catb=140;
int mouse = 20;
int diff= catA-mouse;
int diff1= catb-mouse;
if(diff>diff1){
    System.out.println("CatA  catch the mouse");
}
else  {
        System.out.println("catB catch the mouse");
    }
    }
}
