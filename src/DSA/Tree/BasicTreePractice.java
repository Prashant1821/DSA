package DSA.Tree;

import java.util.Scanner;

public class BasicTreePractice {
    Node root;

    public class Node{
        private int value;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        BasicTreePractice tree=new BasicTreePractice();
        Scanner scanner=new Scanner(System.in);
        tree.populate(scanner);
    }

    private void populate(Scanner scanner) {
        System.out.println("Enter the value of root node:");
        int value=scanner.nextInt();
        root=new Node(value);
        populate(root,scanner);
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
            for(int i=0;i<level-1;i++)
            {
                System.out.print("|\t\t");
            }
            System.out.println("|------>"+node.value);
        }
        else
            System.out.println(node.value);

        prettyDisplay(node.left,level+1);
    }

    private void display() {
        display(root," ");
    }

    private void display(Node node, String indent) {
        if(node==null)
            return;
        System.out.println(indent+node.value);
        display(node.left,"\t");
        display(node.right,"\t");
    }

    private void populate(Node node, Scanner scanner) {
        System.out.println("Do you want to enter something at left side of:"+node.value);
        boolean left=scanner.nextBoolean();
        if(left)
        {
            System.out.println("Enter the value of node:");
            int value=scanner.nextInt();
            node.left=new Node(value);
            populate(node.left,scanner);
        }

        System.out.println("Do you want to enter something at right side of:"+node.value);
        boolean right=scanner.nextBoolean();
        if(right)
        {
            System.out.println("Enter the value of node:");
            int value=scanner.nextInt();
            node.right=new Node(value);
            populate(node.right,scanner);
        }

    }


}
