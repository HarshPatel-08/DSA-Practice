package Recursion2;

import java.util.Arrays;

public class NQueens {

    public static void main(String[] args) {
        int n = 4;
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        solve(0, board);
    }

    private static void print(char[][] board){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
    private static void  solve(int row,char[][] board){
        if(row==board.length){
            print(board);
            System.out.println("<------------------------->");
            return;
        }
        for(int col=0;col<board.length;col++){
            if(isSafe(row,col,board)){
                board[row][col]='Q';
                 solve(row+1,board);
                board[row][col]='.';
            }
        }
    }

    private static boolean isSafe(int row, int col, char[][] board) {
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q')return false;
        }
        int r=row-1,c=col-1;
        while(r>=0&&c>=0){
            if(board[r][c]=='Q') return false;
            c--;r--;
        }
         r=row-1;c=col+1;
        while(r>=0&&c<board.length){
            if(board[r][c]=='Q') return false;
            c++;r--;
        }
        return true;
    }
}
