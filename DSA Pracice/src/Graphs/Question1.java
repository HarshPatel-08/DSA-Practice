package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Question1 {

    public static void main(String[] args) {
        Graph g= new Graph(5);
        g.AddEdge(0,1);
        g.AddEdge(0,2);
        g.AddEdge(0,3);
        g.AddEdge(1,2);
        g.AddEdge(3,4);

//        g.printGraph();
//        g.BFS(0);
//        g.DFS(0);
        System.out.println(g.isCyclebfs());
    }
}
class Graph{
    int V;
    ArrayList <ArrayList<Integer>> adj;
    public Graph(int v) {
        V = v;
        this.adj=new ArrayList<>();
        //Create empty List for each vertex
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
    }
    void AddEdge(int u,int v){
        adj.get(u).add(v);
        adj.get(v).add(u);

    }
    void printGraph(){
        for(int i=0;i<V;i++){
            System.out.print(i+" -> ");
            for(int j:adj.get(i)){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public void BFS(int Start) {
        boolean [] visited= new boolean[V];
        Queue<Integer> q= new LinkedList<>();

        visited[Start]=true;
        q.add(Start);

        while(!q.isEmpty()){
            int node =q.poll();
            System.out.print(node+" ");
            for(int neighbour: adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }
        }
    }

    public void DFS(int v) {

        boolean[] visited=new boolean[V];
        dfsHelper(v,visited);
    }

    private void dfsHelper(int node, boolean[] visited) {

        visited[node]=true;
        System.out.println(node+" ");

        for(int neighbour:adj.get(node)){
            if(!visited[neighbour]){
                dfsHelper(neighbour,visited);
            }

        }
    }
    public boolean isCycledfs() {
        boolean[] visited=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]) {
                if (detectCycledfs(i, visited, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean detectCycledfs(int node, boolean[] visited, int par) {
        visited[node]=true;
        for(int neighbour:adj.get(node)){
            if(!visited[neighbour]){
                if(detectCycledfs(neighbour,visited,node)){
                    return true;
                }
            }else if(neighbour!=par){
                return true;
            }
        }
        return false;
    }


    public boolean isCyclebfs() {
        boolean[] visited=new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]) {
                if (detectCyclebfs(i, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean detectCyclebfs(int start, boolean[] visited) {

        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{start,-1});

        visited[start]=true;

        while(!q.isEmpty()){

            int[] curr=q.poll();

            int node=curr[0];
            int par=curr[1];

            for(int neighbour:adj.get(node)){

                if(!visited[neighbour]){

                    visited[neighbour]=true;
                    q.add(new int[]{neighbour,node});

                }else if(neighbour!=par){
                    return true;
                }
            }
        }
        return false;
    }


}