package Packages;

public class BinaryTree {
    private Node root;
    private static int index;
    static{
        index=0;
    }

    public BinaryTree(){
        root=null;
    }

    public Node buildTree(int[] arr){
        System.out.println(index);
        if(arr[index]==-1){
            return null;
        }

        Node newNode=new Node(arr[index]);
        index++;
        newNode.left=buildTree(arr);
        index++;
        newNode.right=buildTree(arr);

        return newNode;

    }

    public void setRoot(Node root){
        this.root=root;
    }

    public Node getRoot(){
        return root;
    }

    public void traverseTree(Node root){
        if(root==null){
            return;
        }

        traverseTree(root.left);
        traverseTree(root.right);
        System.out.print(root.data+" ");

    }
}
