package Matrix;

public class Q1_row_col_size {
    public static void main(String[] args) {
        int [] [] mat = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        int row=mat.length;
        int col=mat[0].length;
        System.out.println(row);
        System.out.println(col);

    }
}
