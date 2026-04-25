package Binary_Tree;

public class Question6 {
    static void main() {
        BinaryTree bst= new BinaryTree();
        bst.root=new Node(10);
        bst.root.left=new Node(20);
        bst.root.right=new Node(30);
        bst.root.left.left=new Node(40);
        bst.root.left.right=new Node(50);
        bst.root.right.left=new Node(60);
        bst.root.right.right=new Node(70);
        bst.root.left.left.left=new Node(80);
        bst.root.left.left.right=new Node(90);
        System.out.println(bst.TreeHeight(bst.root));
    }
}
