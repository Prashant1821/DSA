package DSA.Tree;

import java.util.Scanner;

public class SimpleTree {
    Node root;
    class Node{
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }
    }


    public static void main(String[] args) {
        SimpleTree tree=new SimpleTree();
        tree.populate();
    }

    private void populate() {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter root:");
        int value = scanner.nextInt();
        root=new Node(value);
        populate(scanner, root);

        display();
        prettyDisplay();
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

    private void display() {
        display(root," ");
    }

    private void display(Node node, String indent) {
        if (node==null)
            return;

        System.out.println(indent+node.value);
        display(node.left,"\t");
        display(node.right,"\t");
    }

    private void populate(Scanner scanner, Node root) {
        System.out.println("Do you want to enter on LHS of "+root.value);
        boolean lhsFlag = scanner.nextBoolean();
        if(lhsFlag)
        {
            System.out.println("Enter lhs value:");
            int lhsVal = scanner.nextInt();
            root.left=new Node(lhsVal);
            populate(scanner,root.left);
        }

        System.out.println("Do you want to enter on RHS of "+root.value);
        boolean rhsFlag = scanner.nextBoolean();
        if(rhsFlag)
        {
            System.out.println("Enter rhs value:");
            int rhsVal = scanner.nextInt();
            root.right=new Node(rhsVal);
            populate(scanner,root.right);
        }
    }
}
