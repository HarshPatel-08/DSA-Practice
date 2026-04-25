package Binary_Tree;

import java.util.*;

public class Question1 {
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
        System.out.println("InOrder left --> root --> right");
        bt.inOrder(bt.root);
        System.out.println();
        System.out.println("preOrder root --> left --> right");
        bt.preOrder(bt.root);
        System.out.println();
        System.out.println("postOrder left --> right --> root");
        bt.postOrder(bt.root);
    }
}
class BinaryTree {
    Node root;


    public void inOrder(Node root) {
        if (root == null) {
            return;
        }

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public void preOrder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public void postOrder(Node root) {
        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    public void levelOrder(Node root) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            System.out.print(n.data + " ");
            if (n.left != null) {
                q.add(n.left);
            }
            if (n.right != null) {
                q.add(n.right);
            }
        }

    }

    public int countNode(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + countNode(root.left) + countNode(root.right);
    }

    static int count = 0;

    public void printNth(Node root, int n) {
        if (root == null) {
            return;
        }
        printNth(root.left, n);
        count++;
        if (count == n) {
            System.out.println(root.data);
            return;
        }
        printNth(root.right, n);

    }

    public Boolean find(Node root, int value) {
        if (root == null) {
            return false;
        }
        if (value == root.data) {
            return true;
        }
        return find(root.left, value) || find(root.right, value);
    }

    public int TreeHeight(Node root) {
        if (root == null) {
            return 0;
        }
        int left = TreeHeight(root.left);
        int right = TreeHeight(root.right);
        return Math.max(left, right) + 1;
    }

    public void printZigZag(Node root) {
        Deque<Node> deque= new LinkedList<>();
        deque.addFirst(root);
        boolean flag= true;
        while(!deque.isEmpty()){
            int size=deque.size();
            for(int i=0;i<size;i++){
                if(flag){
                    Node n= deque.pollLast();
                    System.out.print(n.data+" ");
                    if(n.left!=null){
                        deque.addFirst(n.left);
                    }
                    if(n.right!=null){
                        deque.addFirst(n.right);
                    }
                }else{
                    Node n= deque.pollFirst();
                    System.out.print(n.data+" ");
                    if(n.right!=null){
                        deque.addLast(n.right);
                    }
                    if(n.left!=null){
                        deque.addLast(n.left);
                    }
                }
            }
            flag=!flag;
        }
    }

    public void preorder_withoutRecursion(Node root) {
        Stack<Node>stack= new Stack<>();
        stack.push(root);
        while(!stack.isEmpty()){
            Node n= stack.pop();
            System.out.print(n.data+" ");

            if(n.right!=null){
                stack.push(n.right);
            }
            if(n.left!=null){
                stack.push(n.left);

            }
        }
    }

    public void postorder_withoutRecursion(Node root) {
        Stack<Node> stack1= new Stack<>();
        Stack<Node> stack2= new Stack<>();
        stack1.push(root);

        while(!stack1.isEmpty()){
            Node n= stack1.pop();
            stack2.push(n);
            if(n.left!=null){
                stack1.push(n.left);
            }
            if(n.right!=null){
                stack1.push(n.right);
            }
        }
        while(!stack2.isEmpty()){
            System.out.print(stack2.pop().data+" ");
        }

    }

}
class Node{
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
    }
}
