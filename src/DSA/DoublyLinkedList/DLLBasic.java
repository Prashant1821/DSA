package DSA.DoublyLinkedList;

public class DLLBasic {
    private Node head;
    private Node tail;
    private int length;

    public DLLBasic(int value) {
        Node newNode=new Node(value);
        head=newNode;
        tail=newNode;
        length=1;
    }

    class Node{
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
        }
    }

    public void printDLL(){
        Node temp=head;
        System.out.println("DLL:");
        while (temp!=null)
        {
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void append(int value)
    {
        Node newNode=new Node(value);
        if(length==0)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            newNode.prev=tail;
            tail.next=newNode;
            tail=newNode;
        }

        length++;
    }

    public void prepend(int value)
    {
        Node newNode=new Node(value);
        if(length==0)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
        length++;
    }

    public Node removeLast()
    {
        if(length==0)
            return null;


        Node temp=tail;
        tail=tail.prev;
        tail.next=null;
        temp.prev=null;
        length--;
        if(length==0)
            head=null;
        return temp;
    }

    public Node removeFirst()
    {
        Node temp=head;
        if(length==0)
            return null;
        else if(length==1)
        {
            head=null;
            tail=null;
        }
        else
        {

            head=head.next;
            temp.next=null;
            head.prev=null;
        }
        length--;
        return temp;
    }

    public static void main(String[] args) {
        DLLBasic doublyLL=new DLLBasic(4);
        System.out.println("Head:"+doublyLL.head.value);
        System.out.println("Tail:"+doublyLL.tail.value);

        doublyLL.printDLL();

        doublyLL.append(5);
        doublyLL.printDLL();

        doublyLL.prepend(9);
        doublyLL.printDLL();

        Node removedNode = doublyLL.removeLast();
        System.out.println("Removed Node value:"+removedNode.value);

        doublyLL.printDLL();
        Node node = doublyLL.removeFirst();
        System.out.println("Removed Node:"+node.value);

    }
}
