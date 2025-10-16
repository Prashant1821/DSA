package DSA.Tree;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinarySearchTreePract {
    Node root;
    class Node{
        int value;
        Node left;
        Node right;
        int height;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        BinarySearchTreePract bst=new BinarySearchTreePract();
        List<Integer> bstList= Arrays.asList(5,3,8,4,2,7,6);
        bst.populate(bstList);


    }

    private  void populate(List<Integer> bstList) {
        for (int i=0;i< bstList.size();i++)
        {
             root = populate(root, bstList.get(i));
        }
        System.out.println("display tree");
        display(root," ");
        prettyDisplay();

        System.out.println("Height:"+getHeight(root));

        System.out.println("Level order traversal:");
        levelOrderTraversal();
        System.out.println("in Order traversal:");
        inOrderTraversal(root);
        System.out.println("\nPre Order traversal:");
        preOrderTraversal(root);
        System.out.println("\nPost Order traversal:");
        postOrderTraversal(root);

    }

    private void postOrderTraversal(Node node) {
        if(node==null)
            return;

        if(node.left!=null)
        {
            postOrderTraversal(node.left);
        }
        if(node.right!=null)
        {
            postOrderTraversal(node.right);
        }
        System.out.print(node.value);
    }

    private void preOrderTraversal(Node node) {
        if(node==null)
            return;

        System.out.print(node.value);
        if(node.left!=null)
        {
            preOrderTraversal(node.left);
        }
        if(node.right!=null)
        {
            preOrderTraversal(node.right);
        }
    }

    private void inOrderTraversal(Node node) {
        if(node==null)
            return;

        if(node.left!=null)
        {
            inOrderTraversal(node.left);
        }
        System.out.print(node.value);
        if(node.right!=null)
        {
            inOrderTraversal(node.right);
        }
    }

    private void levelOrderTraversal() {
        Queue<Node> queue=new LinkedList<>();
        queue.add(root);
        queue.add(null);

        while (!queue.isEmpty())
        {
            Node node = queue.poll();
            if(node!=null)
            {
                if(node.left!=null)
                {
                    queue.add(node.left);
                }
                if(node.right!=null)
                {
                    queue.add(node.right);
                }
                System.out.print(node.value);
            }
            else
            {
                System.out.print("\n");
                if(!queue.isEmpty())
                {
                    queue.add(null);
                }
            }
        }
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
            for (int i=0;i<level-1;i++)
            {
                System.out.print("|\t\t");
            }
            System.out.println("|------>"+node.value);
        }
        else
        {
            System.out.println(node.value);
        }
        prettyDisplay(node.left,level+1);
    }

    private void display(Node node,String indent) {
        if(node==null)
            return;

        System.out.println(indent+node.value);
        display(node.left,"\t\t");
        display(node.right,"\t\t");
    }

    private Node populate(Node node, Integer value) {
        if(node==null)
        {
            node=new Node(value);
            return node;
        }

        if(value<= node.value)
        {
            node.left=populate(node.left,value);
        }
        else
        {
            node.right=populate(node.right,value);
        }

        node.height=Math.max(getHeight(node.left),getHeight(node.right))+1;
        return node;
    }

    public int getHeight(Node node)
    {
        if (node==null)
            return -1;

        return node.height;
    }
}
