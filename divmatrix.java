public class divmatrix {
    public static void main(String[] args) {
        int a[][] = {
            {10, 20},
            {30, 40}
        };
        int b[][] = {
            {2, 4},
            {5, 8}
        };
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                if(b[i][j] != 0) {
                    System.out.print(a[i][j] / b[i][j] + " ");
                }
                else {
                    System.out.print("Cannot divide by zero ");
                }
            }
            System.out.println();
        }
    }
}
