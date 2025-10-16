package DSA.DoublyLinkedList;

import DSA.LinkedListExercise.LinkedListMoreOperations;

public class DLLRemaining {

    private Node head;
    private Node tail;
    private int length;

    public DLLRemaining(int value) {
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

    public Node get(int index)
    {
        if(index<0||index>=length)
            return null;

        Node temp=null;
        //Since its a doubly linked list we can also iterate from the tail if index is greater than half of length of list
        if(index<length/2) {
            temp=head;
            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
        }
        else
        {
            temp=tail;
            for (int i=length-1;i>index;i--)
            {
                temp=temp.prev;
            }
        }

        return temp;
    }

    public boolean set(int index, int value)
    {
        if(index<0||index>=length)
            return false;
        Node temp=null;
        if(index<length/2) {
            temp=head;
            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
        }
        else
        {
            temp=tail;
            for (int i=length-1;i>index;i--)
            {
                temp=temp.prev;
            }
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
        else
        {
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
        length++;
    }

    public boolean insert(int index,int value)
    {

        if(index<0||index>length)
            return false;

       else if(index==0)
        {
            prepend(value);
            return true;
        }

       else if(index==length)
        {
            append(value);
            return true;
        }

            Node newNode=new Node(value);
            Node after=head;
            for(int i=0;i<index-1;i++)
            {
                after=after.next;
            }
            Node before=after.next;

            newNode.next=before;
            after.next=newNode;
            newNode.prev=after;
            before.prev=newNode;
            return true;


    }
    public Node remove(int index)
    {
        if(index<0||index>=length)
            return null;
        if(index==0)
        {
            return removeFirst();
        }
        if(index==length-1)
        {
            return removeLast();
        }
        Node after=head;
        for(int i=0;i<index-1;i++)
        {
            after=after.next;
        }
        Node temp=after.next;
        after.next=temp.next;
        Node before=temp.next;
        temp.prev=null;
        temp.next=null;
        before.prev=after;
        return temp;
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
        DLLRemaining dll=new DLLRemaining(2);
        dll.printDLL();

        dll.append(3);
        dll.printDLL();

        Node node = dll.get(1);
        System.out.println("Element:"+node.value);

        boolean setFlag = dll.set(1, 77);
        System.out.println("Set Flag:"+setFlag);

        dll.printDLL();
        dll.append(78);
        dll.append(79);

        boolean insert = dll.insert(2, 4);
        System.out.println("Insert flag:"+insert);
        dll.printDLL();

        Node removeFlag = dll.remove(3);
        System.out.println("Remove Flag:"+removeFlag);
        dll.printDLL();
    }
}
