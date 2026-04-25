package BinarySearchTree;

public class Question1 {
    static void main() {
        BinarySearchTree bst= new BinarySearchTree();
        bst.insert(40);
        bst.insert(10);
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(80);
        bst.insert(11);
        bst.inOrder(bst.root);
        System.out.println(bst.Search(bst.root,11));
    }
}
class BinarySearchTree{
    Node root;

public void delete(int data){
    root=delete(root,data);
}
private int minValue(Node node){
    while(node.left!=null) {
        node=node.left;
        }
    return node.data;
    }
private Node delete(Node root,int data){
     if(root==null){
         return root;
     }
     if(data>root.data){
         root.right=delete(root.right,data);
     } else if (data<root.data) {
         root.left=delete(root.left,data);
     }else{
         if(root.left==null){
             return root.right;
         }else if(root.right==null){
             return root.left;
         }
         root.data=minValue(root.right);
         root.right=delete(root.right,root.data);
     }
     return root;
}

    public void insert(int Value) {
        root= insert(root,Value);
    }
    private Node insert(Node root,int Value){
        if(root==null){
            root= new Node(Value);
            return root;
        }
        else if(Value>root.data){
            root.right=insert(root.right,Value);
        }else{
            root.left=insert(root.left,Value);
        }
        return root;
    }

    public void inOrder(Node root) {
    if(root==null){
        return;
    }
    inOrder(root.left);
    System.out.print(root.data+" ");
    inOrder(root.right);
    }

    public boolean Search(Node root, int value) {
        if(root==null){
            return false;
        }
        if(value==root.data){
            return true;
        }
        if(value>root.data){
            return Search(root.right,value);
        }
        return Search(root.left,value);
    }
}
class Node {
    int data;
    Node left,right;

    public Node(int data) {
        this.data=data;
    }
}