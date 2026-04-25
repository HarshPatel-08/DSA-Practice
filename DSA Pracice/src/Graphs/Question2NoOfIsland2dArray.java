package Graphs;

import java.util.ArrayList;
import java.util.Objects;

public class Question2NoOfIsland2dArray {

    public static void main(String[] args) {
        String[][] grid = {
                {"1", "1", "1", "1", "0"},
                {"1", "1", "0", "1", "0"},
                {"1", "1", "0", "0", "0"},
                {"0", "0", "0", "0", "0"}
        };
        int row=grid.length;
        int col=grid[0].length;
        int island=0;
        boolean[][] visited=new boolean[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
               if(Objects.equals(grid[i][j], "1")&& !visited[i][j]) {
                   dfs(i, j, visited, grid, row, col);
                   island++;
               }
            }
        }
        System.out.println(island);
    }
     static void dfs(int i, int j, boolean[][] visited, String[][] grid, int row, int col){
        if(i<0||j<0||i>=row||j>=col|| visited[i][j]|| !Objects.equals(grid[i][j], "1")){
            return;
        }
        visited[i][j]=true;
        dfs(i-1,j,visited,grid,row,col);//top
        dfs(i,j+1,visited,grid,row,col);//right
        dfs(i+1,j,visited,grid,row,col);//bottom
        dfs(i,j-1,visited,grid,row,col);//left

    }

}
