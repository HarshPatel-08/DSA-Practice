package Matrix;

public class DP {
    public static void main(String[] args) {
        int[][] mat = {
                {1,0,2,4,0},
                {2,10,1,1,3},
                {0,4,1,2,0},
                {5,1,1,3,2}
        };
        int row=mat.length;
        int col=mat[0].length;
        for(int i=1;i<col;i++){
            mat[0][i]+=mat[0][i-1];
        }

        for(int i=1;i<row;i++){
            mat[i][0]+=mat[i-1][0];
        }

        for(int i=1;i<row;i++){
            for(int j=1;j<col;j++){
                mat[i][j]+=Math.min(mat[i][j-1],mat[i-1][j]);
            }
        }
        System.out.println(mat[row-1][col-1]);
    }
}
