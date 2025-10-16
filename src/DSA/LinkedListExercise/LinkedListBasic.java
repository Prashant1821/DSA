package DSA.LinkedListExercise;

public class LinkedListBasic {
    private Node head;
    private Node tail;
    private int length;

    public LinkedListBasic(int value) {
        Node newNode=new Node(value);  //newNode variable is pointing the  node
        head=newNode;   //head is equals newNode so its also pointing the node
        tail=newNode; //tail is also pointing the node
        length=1;
    }
    public void printList()
    {
        Node temp=head;

        while (temp!=null)
        {
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        LinkedListBasic linkedList1=new LinkedListBasic(4);
        System.out.println("Head:"+linkedList1.head.value);
        System.out.println("Tail:"+linkedList1.tail.value);
        linkedList1.printList();
    }
}
