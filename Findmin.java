public class Findmin {
    public static void main(String[] args) {

        int a[][] = {{10, 20}, {5, 40}};
        int min = a[0][0];

        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                if(a[i][j] < min) {
                    min = a[i][j];
                }
            }
        }

        System.out.println("Minimum = " + min);
    }
}

