package Matrix;

public class Q16_delete_maxelement_from_row {
    public static void main(String[] args) {
        int [] [] mat={
                {1,2,13,12},
                {9,7,11,8},
                {5,6,10,4}
        };
        int row=mat.length;
        int col=mat[0].length;
        for(int i=0;i<row;i++){
            int max=Integer.MIN_VALUE;
            int maxcol=-1;
            for(int j=0;j<col;j++){
                if(mat[i][j]>max){
                    max=mat[i][j];
                    maxcol=j;
                }
            }
            while(maxcol<col-1){
                mat[i][maxcol]=mat[i][maxcol+1];
                maxcol++;
            }
        }
        col--;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
}
