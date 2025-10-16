package DSA.LinkedListExercise;

public class LinkedListMoreOperations {
    private Node head;
    private Node tail;
    private int length;

    public LinkedListMoreOperations(int value) {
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

    public Node get(int index)
    {
        if(index<0 || index>=length)
            return null;
        Node temp=null;
        for(int i=0;i<length;i++)
        {
            if(i==0) {
                temp=head;
            }
            else
                temp=temp.next;
            if(i==index)
                break;
        }
        return temp;
    }

    public Node get2(int index)
    {
        if(index<0 || index>=length)
            return null;
        Node temp=head;
        for(int i=0;i<index;i++)
        {
            temp=temp.next;
        }
        return temp;
    }

    public boolean set(int index,int value)
    {
        if(index<0 || index>=length)
            return false;

        Node temp=head;
        for(int i=0;i<index;i++)
        {
            temp=temp.next;
        }

        temp.value=value;
        return true;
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

    public boolean insert(int index, int value)
    {
        if(index<0 || index>length)
        {
            return false;
        }
        if(index==0)
        {
            prepend(value);
            return true;
        }
        if(index==length)
        {
            append(value);
            return true;
        }

        Node newNode=new Node(value);
        Node temp=head;
        for(int i=0;i<index-1;i++)
        {
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
        length++;
        return true;
    }
    public class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        LinkedListMoreOperations linkedList1=new LinkedListMoreOperations(4);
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

        //Inserting a node at an index in LL
        boolean insertFlag = linkedList1.insert(1, 8);
        System.out.println("Insert Flag::"+insertFlag);
        linkedList1.printList();

        //Remove first node from LL
        /*Node node = linkedList1.removeFirst();
        System.out.println("Removed value:"+node.value);
        linkedList1.printList();
        Node node2 = linkedList1.removeFirst();
        System.out.println("Removed value:"+node2.value);
        linkedList1.printList();
        Node node3 = linkedList1.removeFirst();
        System.out.println("Removed value:"+node3);
        linkedList1.printList();*/

        //Get node using index --my CODE
        Node node = linkedList1.get(1);
        System.out.println("Node value:"+node.value);

        //Get node using index --Instructor's CODE
        Node node2 = linkedList1.get2(0);
        System.out.println("Node value:"+node2.value);

        //set node using index
        /*boolean setFlag = linkedList1.set(0, 8);
        System.out.println("Is set:"+setFlag);
        linkedList1.printList();*/




    }
}
