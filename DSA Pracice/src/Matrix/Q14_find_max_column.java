package Matrix;

public class Q14_find_max_column {
    public static void main(String[] args) {
        int[][] mat = {
                {1, 2, 3, 4},
                {7, 8, 9, 10},
                {5, 6, 7, 8}
        };
        int row = mat.length;
        int col = mat[0].length;
        for (int i = 0; i < col; i++) {
            int max = Integer.MIN_VALUE;
            for (int j = 0; j < row; j++) {
                if (mat[j][i] > max) {
                    max = mat[j][i];
                }
            }
            System.out.println();
            System.out.print(max);
        }
    }
}
