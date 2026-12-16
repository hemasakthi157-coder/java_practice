public class Matrixdiv {
    public static void main(String[] args) {
        int a[][] = {{10, 20}, {30, 40}};
        int b[][] = {{2, 4}, {5, 8}};

        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                System.out.print((a[i][j] / b[i][j]) + " ");
            }
            System.out.println();
        }
    }
}

