package Matrix;

public class Q11_diagonal_topright_leftbottom {
    public static void main(String[] args) {
        int [] [] mat={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int col=mat[0].length;
        for(int i=0;i<col;i++){
            System.out.print(mat[i][col-i-1]+" ");
        }
    }
}
