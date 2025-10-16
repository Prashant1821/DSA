package DSA.LinkedListExercise;

public class LinkedListReverse {
    private Node head;
    private Node tail;
    private int length;

    public LinkedListReverse(int value)
    {
        Node newNode=new Node(value);
        head=newNode;
        tail=newNode;
        length=1;
    }

    public void printList()
    {
        Node temp=head;
        System.out.println("List is:");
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
        else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public void reverse()
    {
        Node temp=head;
        head=tail;
        tail=temp;

        Node after=null;
        Node before=null;

        for(int i=0;i<length;i++)
        {
            after=temp.next;
            temp.next=before;
            before=temp;
            temp=after;
        }
    }


    class Node{
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        LinkedListReverse listReverse=new LinkedListReverse(1);
        listReverse.printList();

        listReverse.append(2);
        listReverse.append(3);
        listReverse.append(4);
        listReverse.printList();

        listReverse.reverse();
        listReverse.printList();
    }
}
