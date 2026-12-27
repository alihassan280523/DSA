import Packages.*;

public class Main {
    public static void main(String[] args) {

        int[] arr={8,5,3,1,4,6,10,11,14};

        Node root=null;
        BinarySearchTree bst=new BinarySearchTree();

        for(int i=0;i<arr.length;i++){
            root=bst.insert(root, arr[i]);
        }

        // bst.inOrderTraversal(root);
        // if(bst.search(root, 4)){
        //     System.out.println("Key found");
        // }
        // else{
        //     System.out.println("Key not found");
        // }

        bst.inOrderTraversal(root);
        System.out.println();
        bst.printInRange(root, 4, 10);
    }
}
