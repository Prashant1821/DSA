package DSA.LinkedListExercise;

public class LinkedListBasicOperations {
    private Node head;
    private Node tail;
    private int length;

    public LinkedListBasicOperations(int value) {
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

    public void prepend(int value)
    {

        Node newNode=new Node(value);
        if(length==0)
        {
            head=newNode;
            tail=newNode;
        }
        else {
            newNode.next = head;
            head = newNode;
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

    public static void main(String[] args) {
        LinkedListBasicOperations linkedList1=new LinkedListBasicOperations(4);
        System.out.println("Head:"+linkedList1.head.value);
        System.out.println("Tail:"+linkedList1.tail.value);

        //Print the Linked List
        linkedList1.printList();

        //Append a node
        linkedList1.append(5);
        linkedList1.printList();

        //Prepend a node
        linkedList1.prepend(3);
        linkedList1.printList();
        //Remove last code commented
        Node node1 = linkedList1.removeLast();
        System.out.println("Removed node value:"+node1.value);
        linkedList1.printList();
        Node node2 = linkedList1.removeLast();
        System.out.println("Removed node value:"+node2.value);
        linkedList1.printList();
        Node node3 = linkedList1.removeLast();
        System.out.println("Removed node value:"+node3);
        linkedList1.printList();
    }
}
