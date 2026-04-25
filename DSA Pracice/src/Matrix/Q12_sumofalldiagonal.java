package Matrix;

public class Q12_sumofalldiagonal {
    public static void main(String[] args) {
        int [] [] mat={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int col=mat[0].length;
        int row=mat.length;
        int sum=0;
        for(int i=0;i<row;i++) {
            for (int j = 0; j < col; j++) {
                if(i==j){
                    sum+=mat[i][j];
                }
                if(col-i-1==j &&i!=j){
                    sum+=mat[i][j];
                }
            }
        }
        System.out.print(sum);
    }
}
