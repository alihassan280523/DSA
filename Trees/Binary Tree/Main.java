import Packages.*;

public class Main {
    static int index=0;
    public static void main(String[] args) {
        BinaryTree tree=new BinaryTree();
        int[] arr={1,2,-1,-1,3,4,-1,-1,5,-1,-1};
        Node root=tree.buildTree(arr);
        tree.setRoot(root);

        tree.traverseTree(tree.getRoot());
    }
}
