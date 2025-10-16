package DSA.Queue;

public class QueueBasics {
    private Node first;
    private Node last;
    private int length;

    public QueueBasics(int value){
        Node newNode=new Node(value);
        first=newNode;
        last=newNode;
        length=1;
    }

    public void printQueue()
    {
        Node temp=first;
        System.out.println("Queue:");
        while (temp!=null)
        {
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void enqueue(int value)
    {
        Node newNode=new Node(value);
        if(length==0)
        {
            first=newNode;
            last=newNode;
        }
        else
        {
            last.next=newNode;
            last=newNode;
        }
        length++;
    }

    public Node dequeue()
    {
        if (length==0)
            return null;

        Node temp=first;
        first=first.next;
        temp.next=null;
        length--;
        if (length==0)
            last=null;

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
        QueueBasics queueBasics=new QueueBasics(5);
        queueBasics.printQueue();

        queueBasics.enqueue(6);
        queueBasics.enqueue(7);
        queueBasics.printQueue();

        Node dequeue = queueBasics.dequeue();
        System.out.println("Dequeued element:"+dequeue.value);
        queueBasics.printQueue();
    }
}
