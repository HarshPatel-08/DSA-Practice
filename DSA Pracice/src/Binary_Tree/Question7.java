package Binary_Tree;


import java.util.LinkedList;
import java.util.Queue;

public class Question7 {
    static void main() {
        int [] arr={1,2,3,4,5,6,7,8,9};
        BT nb= new BT();
        nb.root=nb.CreateBinaryTree(arr,0);
        nb.print(nb.root);

    }
}
class BT{
    Noode root;

    public void print(Noode root){
        Queue<Noode> q= new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Noode n= q.poll();
            System.out.print(n.data+" ");
            if(n.left!=null){
                q.add(n.left);
            }
            if(n.right!=null){
                q.add(n.right);
            }
        }

    }
    public Noode CreateBinaryTree(int[] arr,int i) {
        Noode root= null;
        if(i<arr.length){
            root = new Noode(arr[i]);
            root.left= CreateBinaryTree(arr,2*i+1);

            root.right= CreateBinaryTree(arr,2*i+2);
        }
        return root;
    }
}
class Noode{
    int data;
    Noode left;
    Noode right;

    public Noode(int data) {
        this.data = data;
    }
}
