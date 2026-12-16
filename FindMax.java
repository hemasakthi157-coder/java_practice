public class FindMax {   public static void main(String[] args) {
        int a[][] = {{10, 20}, {5, 40}};
        int max = a[0][0];
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                if(a[i][j] > max) {
                    max = a[i][j];
                }
            }
        }
        System.out.println("Maximum = " + max);
    }
}