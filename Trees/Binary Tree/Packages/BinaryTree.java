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

    // public int heightOfTree(Node root){
    //     if(root==null){
    //         return -1;
    //     }

    //     int count=0;

    //     Queue<Node> queue=new LinkedList<>();

    //     queue.add(root);
    //     queue.add(null);

    //     Node currNode;
    //     while(!queue.isEmpty()){
    //         currNode=queue.remove();
            
    //         if(currNode==null){
    //             count++;

    //             if(!queue.isEmpty()){
    //                 queue.add(null);
    //             }
    //         }
    //         else{
                
    //             if(currNode.left!=null){
    //                 queue.offer(currNode.left);
    //             }
    //             if(currNode.right!=null){
    //                 queue.offer(currNode.right);
    //             }
    //         }
    //     }

    //     return count;
    // }

    public int heightOfTree(Node root){
        if(root==null){
            return 0;
        }

        int leftSubtreeHeight=heightOfTree(root.left);
        int rightSubtreeHeight=heightOfTree(root.right);

        if(leftSubtreeHeight>rightSubtreeHeight){
            return leftSubtreeHeight+1;
        }
        else{
            return rightSubtreeHeight+1;
        }
    }

    // public int diameter(Node root){

    //     if(root==null){
    //         return 0;
    //     }

    //     int diam1=diameter(root.left);
    //     int diam2=diameter(root.right);
    //     int diam3=heightOfTree(root.left)+heightOfTree(root.right)+1;

    //     return Math.max(diam1,Math.max(diam2, diam3));
    // }

    public TreeInfo diameter(Node root){
        if(root==null){
            return new TreeInfo(0,0);
        }

        TreeInfo left=diameter(root.left);
        TreeInfo right=diameter(root.right);

        int myHeight=Math.max(left.height,right.height)+1;

        int diam1=left.diameter;
        int diam2=right.diameter;
        int diam3=left.height+right.height+1;

        int myDiam=Math.max(diam1,Math.max(diam2,diam3));

        return new TreeInfo(myHeight, myDiam);
    }

    public boolean isIdentical(Node root,Node subRoot){
        if(root==null&&subRoot==null){
            return true;
        }

        if(root==null||subRoot==null){
            return false;
        }

        if(root.data==subRoot.data){
            return isIdentical(root.left, subRoot.left)&&isIdentical(root.right, subRoot.right);
        }

        return false;
       
    }

    public boolean isSubTree(Node root,Node subRoot){
        if(subRoot==null){
            return true;
        }

        if(root==null){
            return false;
        }

        if(root.data==subRoot.data){
            if(isIdentical(root, subRoot)){
                return true;
            }
        }

        return isSubTree(root.left, subRoot)||isSubTree(root.right, subRoot);
    }

    public int sumOfNodes(Node root,int k){
        if(root==null){
            return 0;
        }

        int sum=0;
        int level=1;

        Queue<Node> list=new LinkedList<>();

        list.add(root);
        list.add(null);
        Node temp;

        while(!(list.isEmpty())&&level<=k){
            temp=list.remove();

            if(temp!=null){
                if(level==k){
                    sum+=temp.data;
                }
                else{
                    if(temp.left!=null){

                        list.offer(temp.left);
                    }
                    if(temp.right!=null){

                        list.offer(temp.right);
                    }
                }

            }
            else{
                if(!list.isEmpty()){
                    list.add(null);
                    level++;
                }
            }

            
        }

        return sum;
    }

}
