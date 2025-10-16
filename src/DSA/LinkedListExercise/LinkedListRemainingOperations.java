package DSA.LinkedListExercise;

public class LinkedListRemainingOperations {
    private Node head;
    private Node tail;
    private int length;

    public LinkedListRemainingOperations(int value) {
        Node newNode=new Node(value);  //newNode variable is pointing the  node
        head=newNode;   //head is equals newNode so its also pointing the node
        tail=newNode; //tail is also pointing the node
        length=1;
    }

    public void printList()
    {
        System.out.println("LL is:");
        Node temp=head;
        while (temp!=null)
        {
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void append(int value)
    {
        System.out.println("Appending");
        Node newNode=new Node(value);
        if(length==0)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            tail.next=newNode;
            tail=newNode;
        }
        length++;
    }

    public class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node remove(int index)
    {
        if(index<0 || index>=length)
            return null;

        if(index==0)
        {
           return removeFirst();
        }
        if(index==length-1)
            return removeLast();
        Node temp=head;

        for(int i=0;i<index-1;i++)
        {
            temp=temp.next;
        }
        Node temp2=temp.next;
        temp.next=temp2.next;
        temp2.next=null;
        length--;
        return temp2;

    }
    public Node removeLast()
    {
        if(length==0)
            return null;
        Node temp=head;
        Node ref=head;
        while (temp.next!=null)
        {
            ref=temp;
            temp=temp.next;
        }
        tail=ref;
        tail.next=null;
        length--;
        if(length==0)
        {
            head=null;
            tail=null;
        }
        return temp;
    }

    public Node removeFirst()
    {
        if(length==0)
            return null;

        Node temp=head;
        head=head.next;
        temp.next=null;
        length--;
        if(length==0)
        {
            tail=null;
        }
        return temp;
    }

    public static void main(String[] args) {
        LinkedListRemainingOperations linkedList1=new LinkedListRemainingOperations(4);
        System.out.println("Head:"+linkedList1.head.value);
        System.out.println("Tail:"+linkedList1.tail.value);

        //Print the Linked List
        linkedList1.printList();

        //Append a node
        linkedList1.append(5);
        linkedList1.printList();

        //Append a node
        linkedList1.append(6);
        linkedList1.printList();

        Node remove = linkedList1.remove(1);
        System.out.println("Removed node:"+remove.value);

        linkedList1.printList();
    }
}
