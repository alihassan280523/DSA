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

    public Node delete(Node root,int value){
        if(root==null){
            return null;
        }

        if(root.data>value){
            root.left=delete(root.left,value);
        }
        else if(root.data<value){
            root.right=delete(root.right,value);
        }
        else{
            if(root.left==null&&root.right==null){
                return null;
            }
            else if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }
            else{
                Node IS=inOrderSuccessor(root.right);
                root.data=IS.data;
                root.right=delete(root.right,IS.data);
            }
        }

        return root;
    }

    public Node inOrderSuccessor(Node root){
        while(root.left!=null){
            root=root.left;
        }

        return root;
    }

    public void printInRange(Node root,int x,int y){
        if(root==null){
            return;
        }

        if(root.data>=x&&root.data<=y){
            printInRange(root.left, x, y);
            System.out.print(root.data+" ");
            printInRange(root.right, x, y);
        }
        else if(root.data>=y){
            printInRange(root.left, x, y);
        }
        else{
            printInRange(root.right, x, y);
        }
    }
}
