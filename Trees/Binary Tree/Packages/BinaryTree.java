package Packages;

import java.util.LinkedList;
import java.util.Queue;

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
        // System.out.println(index);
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

    public void levelOrderTraversal(Node root){
        if(root==null){
            return;
        }
        
        Queue<Node> list=new LinkedList<>();

        list.add(root);
        list.add(null);
        Node currNode;

        while(!list.isEmpty()){
            currNode=list.remove();

            if(currNode==null){
                System.out.println();
                if (!list.isEmpty()) {
                    list.add(null);
                }   
            }
            else{
                System.out.print(currNode.data+" ");
                if(currNode.left!=null){
                    list.offer(currNode.left);
                }
                
                if(currNode.right!=null){
                    list.offer(currNode.right);
                }
            }
        }
    }

    public int countLeaves(Node root){
        if(root==null){
            return 0;
        }

        int count=0;

        if(root.left==null&&root.right==null){
            count++;
            return count;
        }
        else{
            count+=countLeaves(root.left);
            count+=countLeaves(root.right);
        }

        
        return count;


    }


    public int countNodes(Node root){
        if(root==null){
            return 0;
        }

        int leftNodes=countNodes(root.left);
        int rightNodes=countNodes(root.right);

        return leftNodes+rightNodes+1;
    }


    public int sumOfNodes(Node root){
        if(root==null){
            return 0;
        }

        int leftSum=sumOfNodes(root.left);
        int rightSum=sumOfNodes(root.right);

        return leftSum+rightSum+root.data;
    }
}
