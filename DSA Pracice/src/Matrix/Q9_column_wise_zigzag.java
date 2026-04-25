package Matrix;

public class Q9_column_wise_zigzag {
    public static void main(String[] args) {
        int [] [] mat={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        int row=mat.length;
        int col=mat[0].length;
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                if(i%2==1){
                    System.out.print(mat[row-1-j][i]+" ");
                }
                else{
                    System.out.print(mat[j][i]+" ");
                }
            }
            System.out.println();
        }
    }
}
