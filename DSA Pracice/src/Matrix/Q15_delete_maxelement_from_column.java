package Matrix;

public class Q15_delete_maxelement_from_column {
    public static void main(String[] args) {
        int [] [] mat={
                {1,2,13,12},
                {9,7,11,8},
                {5,6,10,4}
        };
        int row=mat.length;
        int col=mat[0].length;
        for(int i=0;i<col;i++){
            int max=Integer .MIN_VALUE;
            int maxcol=-1;
            for(int j=0;j<row;j++){
                if(mat[j][i]>max){
                    max=mat[j][i];
                    maxcol=j;
                }
            }
            while (maxcol<row-1){
                mat[maxcol][i]=mat[maxcol+1][i];
                maxcol++;
            }
        }
        row--;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
}
