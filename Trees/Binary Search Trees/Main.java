import Packages.*;

public class Main {
    public static void main(String[] args) {

        int[] arr={5,1,3,4,2,7};

        Node root=null;
        BinarySearchTree bst=new BinarySearchTree();

        for(int i=0;i<arr.length;i++){
            root=bst.insert(root, arr[i]);
        }

        bst.inOrderTraversal(root);
        if(bst.search(root, 4)){
            System.out.println("Key found");
        }
        else{
            System.out.println("Key not found");
        }
    }
}
