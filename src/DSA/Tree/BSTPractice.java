package DSA.Tree;

import java.util.*;

public class BSTPractice {
    public class Node{
        private int data;
        private Node left;
        private Node right;
        private int height;

        public Node(int data) {
            this.data = data;
        }
    }
    private Node root;

    private int getHeight(Node node)
    {
        if(node==null)
            return -1;

        return node.height;
    }

    public static void main(String[] args) {
        BSTPractice bst=new BSTPractice();
        List<Integer> bstList=Arrays.asList(5,3,8,4,2,7,6);
       // Scanner scanner=new Scanner(System.in);
        bst.populate(bstList);
    }

    private void populate(List<Integer> bstList) {

        for (int i=0;i<bstList.size();i++)
        {
            root=populate(root,bstList.get(i));
        }
        display();
        rootHeight();
        prettyDisplay();
        printLevelOrder();//level order traversal
        printInOrderTraversal();//In order Left,Node,Right
        System.out.println();
        printPreOrderTraversal();//Pre Order Node,Left,Right
        System.out.println();
        printPostOrderTraversal();//Post Order Left,Right,Node
    }

    private void printPostOrderTraversal() {
        System.out.println("Post Order Traversal");
        postOrder(root);
    }

    private void postOrder(Node node) {
        if(node==null)
            return;
        if(node.left!=null) {
            postOrder(node.left);
        }
        if(node.right!=null)
        {
            postOrder(node.right);
        }
        System.out.print(node.data);
    }

    private void printPreOrderTraversal() {
        System.out.println("Pre order traversal:");
        preOrder(root);
    }

    private void preOrder(Node node) {
        if(node==null)
            return;
        System.out.print(node.data);
        if(node.left!=null) {
            preOrder(node.left);
        }
        if(node.right!=null)
        {
            preOrder(node.right);
        }

    }

    private void printInOrderTraversal() {
        System.out.println("In order traversal:");
        inOrder(root);
    }

    private void inOrder(Node node) {
        if(node==null)
            return;

        if(node.left!=null) {
            inOrder(node.left);
        }
        System.out.print(node.data);
        if(node.right!=null)
        {
            inOrder(node.right);
        }

    }

    void printLevelOrder()
    {
        Queue<Node> queue = new LinkedList<Node>();
        queue.add(root);
        queue.add(null);
        while (!queue.isEmpty()) {

            // poll() removes the present head.
            Node tempNode = queue.poll();
            if(tempNode==null)
            {
                System.out.print("\n");
                if(!queue.isEmpty())
                {
                    queue.add(null);
                }
            }
            else {
                System.out.print(tempNode.data+" ");

                // Enqueue left child
                if (tempNode.left != null) {
                    queue.add(tempNode.left);
                }

                // Enqueue right child
                if (tempNode.right != null) {
                    queue.add(tempNode.right);
                }
            }
        }
    }

    private void rootHeight() {
        System.out.println("Root height:"+root.height);
    }

    private void display() {
        display("The root is: "+root.data,root);
    }

    private void display(String details, Node node) {
        if(node==null)
            return;
        System.out.println(details+": "+node.data);
        display("The left of "+node.data+":",node.left);
        display("The right of "+node.data+":",node.right);

    }

    private void prettyDisplay() {
        prettyDisplay(root,0);
    }
    private void prettyDisplay(Node node, int level) {
        if(node==null)
            return;
        prettyDisplay(node.right,level+1);
        if(level!=0)
        {
            for(int i=0;i<level-1;i++)
            {
                System.out.print("|\t\t");
            }
            System.out.println("|------>"+node.data);
        }
        else
            System.out.println(node.data);

        prettyDisplay(node.left,level+1);
    }



    private Node populate(Node node, int data) {
        if(node==null)
        {
            node=new Node(data);
            return node;
        }
        if(data< node.data)
        {
            node.left= populate(node.left, data);
        }
        else
        {
            node.right=populate(node.right,data);
        }

        node.height=Math.max(getHeight(node.left),getHeight(node.right))+1;
        return node;
    }
}
