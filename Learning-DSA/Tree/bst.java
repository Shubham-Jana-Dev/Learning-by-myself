//package Learning-DSA.Tree;

class Node{
    int data;
    Node left;
    Node right;

    public Node(int data){
        this.data = data;
    }

}
public class bst {
    Node root;

    public void insert(int data){
        root = insertRec(root, data);
    }

    public Node insertRec(Node root, int data){

        if (root == null){
            root = new Node(data);
        }
        else if(data < root.data){
            root.left = insertRec(root.left,data);
        }
        else if(data > root.data){
            root.right = insertRec(root.right,data);
        }
        return root;
    }
    public void inorder(){
        inorderRec(root);
    }
    public void inorderRec(Node root){
        if(root != null){
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }
}

void main(){
    bst tree = new bst();
    tree.insert(4);
    tree.insert(5);
    tree.insert(3);
    tree.insert(2);
    tree.insert(6);
    tree.insert(8);
    tree.insert(7);

    tree.inorder();

    IO.print("Shubham Jana");
}