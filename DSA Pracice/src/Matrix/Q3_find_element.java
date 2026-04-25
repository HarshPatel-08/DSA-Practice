package Matrix;

public class Q3_find_element {
    public static void main(String[] args) {
        int [] [] mat={
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}
        };
        int row=mat.length;
        int col=mat[0].length;
        int k=5;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(mat[i][j]==k){
                    System.out.print("true");
                    return;
                }
            }
        }
        System.out.println("false");

    }
}
