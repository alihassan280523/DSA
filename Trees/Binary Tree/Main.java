import java.util.ArrayList;
import java.util.HashMap;

import Packages.*;

public class Main {
    static int index=0;
    public static void main(String[] args) {
        BinaryTree tree=new BinaryTree();
        int[] arr={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        Node root=tree.buildTree(arr);
        tree.setRoot(root);

        tree.traverseTree(tree.getRoot());
        System.out.println("\n");

        tree.levelOrderTraversal(root);
        System.out.println(tree.countLeaves(root));
        System.out.println(tree.countNodes(root));
        System.out.println(tree.sumOfNodes(root));

        System.out.println(tree.heightOfTree(root));
        System.out.println(tree.diameter(root).diameter);
    }
}
