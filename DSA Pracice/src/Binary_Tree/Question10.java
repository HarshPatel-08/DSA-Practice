package Binary_Tree;

public class Question10 {
    static void main() {
        BinaryTree bt=new BinaryTree();
        bt.root= new Node(10);
        bt.root.left= new Node(20);
        bt.root.right=new Node(30);
        bt.root.left.left=new Node(40);
        bt.root.left.right=new Node(50);
        bt.root.right.left=new Node(60);
        bt.root.right.right=new Node(70);
        bt.root.left.left.left=new Node(80);
        bt.root.left.left.right=new Node(90);
        bt.postorder_withoutRecursion(bt.root);
    }
}
