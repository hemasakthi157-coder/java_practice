class MatrixSub {
    public static void main(String[] args) {
        int a[][] = {{8, 6}, {9, 7}};
        int b[][] = {{2, 3}, {4, 5}};

        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                System.out.print((a[i][j] - b[i][j]) + " ");
            }
            System.out.println();
        }
    }
}