package Matrix;

public class Q13_find_max_from_row {
    public static void main(String[] args) {
        int [] [] mat = {
                {1,2,3,4},
                {7,8,9,10},
                {5,6,7,8}
        };
        int row=mat.length;
        int col=mat[0].length;
        for(int i=0;i<row;i++){
            int maxrow=Integer.MIN_VALUE;
            for(int j=0;j<col;j++){
                if(mat[i][j]>maxrow){
                    maxrow=mat[i][j];
                }
            }
            System.out.println(maxrow);
        }
    }
}
