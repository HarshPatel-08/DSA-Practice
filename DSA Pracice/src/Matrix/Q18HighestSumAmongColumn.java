package Matrix;

public class Q18HighestSumAmongColumn {
    public static void main(String[] args) {
        int [] [] mat = {
                {1,2,3,4},
                {7,8,9,10},
                {5,6,7,8}
        };
        int row=mat.length;
        int col=mat[0].length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<col;i++){
            int sum=0;
            for(int j=0;j<row;j++){
                sum+=mat[j][i];
            }
            if(sum>max){
                max=sum;
            }
        }
        System.out.print(max);
    }
}
