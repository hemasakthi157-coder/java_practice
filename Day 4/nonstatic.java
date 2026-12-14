 class testing {
    public static void displayage(int age){
        System.out.println("age is "+ age);
       
    }
    public static String greetings(int time){
    String greets;
    if(time<12){
        greets="gud mrgg";
    }
    else if(time<16){
        greets="guddd afternnon";
    }
    else{
        greets ="gudd nitt";
    }
    return greets;
}
}
public class nonstatic{
    
    public static void main(String[] args){
        int age =18;
        testing.displayage(age);
        testing t = new testing();
        System.out.println(t.greetings(13));
        
    }
}

