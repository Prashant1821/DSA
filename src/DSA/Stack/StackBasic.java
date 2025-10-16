package DSA.Stack;

public class StackBasic {
    private Node top;
    private int height;

    public StackBasic(int value) {
        Node newNode=new Node(value);
        top=newNode;
        height=1;
    }

    public void printStack()
    {
        Node temp=top;
        System.out.println("Stack:");
        while (temp!=null)
        {
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void push(int value)
    {
        Node newNode=new Node(value);
        if(height==0)
        {
            top=newNode;
        }
        else
        {
            newNode.next=top;
            top=newNode;
        }
        height++;
    }

    public Node pop()
    {
        if(height==0)
            return null;

        Node temp=top;
        top=temp.next;
        temp.next=null;
        height--;
        return temp;
    }

    class Node{
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        StackBasic stackBasic=new StackBasic(8);
        System.out.println("Stack top:"+stackBasic.top.value);
        System.out.println("Stack height:"+stackBasic.height);
        stackBasic.printStack();

        stackBasic.push(9);
        stackBasic.push(10);
        stackBasic.printStack();

        Node pop = stackBasic.pop();
        System.out.println("Popped element:"+pop.value);
        stackBasic.printStack();
    }
}
