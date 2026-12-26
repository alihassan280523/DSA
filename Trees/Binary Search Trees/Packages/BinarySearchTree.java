package Packages;

public class BinarySearchTree {
    private Node root;

    public Node insert(Node root,int value){
        if(root==null){
            root=new Node(value);
            return root;
        }

        if(root.data>value){
            root.left=insert(root.left,value);
        }
        else{
            root.right=insert(root.right,value);
        }

        return root;
        
    }

    public void inOrderTraversal(Node root){
        if(root==null){
            return;
        }

        inOrderTraversal(root.left);
        System.out.print(root.data+" ");
        inOrderTraversal(root.right);
    }

    public boolean search(Node root,int key){
        if(root==null){
            return false;
        }

        if(root.data==key){
            return true;
        }
        
        if(root.data>key){
            return search(root.left, key);
        }
        else{
            return search(root.right, key);
        }


    }
}
