package DSA.Graphs;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueTest {
    public static void main(String[] args) {
        PriorityQueue<Integer> priorityQueue=new PriorityQueue<>();
        priorityQueue.add(39);
        priorityQueue.add(45);
        priorityQueue.add(3);
        priorityQueue.add(9);

        System.out.println(priorityQueue.peek());

        //In Java, Priority Queue, by default implement min Priority Queue,
        // If we need to change the order of Priority Queue from min to max Priority Queue, then we use some methods as follows:

        //Using default Comparator Collections.reverseOrder()
        PriorityQueue<Integer> priorityQueue2=new PriorityQueue<>(Comparator.reverseOrder());
        priorityQueue2.add(39);
        priorityQueue2.add(45);
        priorityQueue2.add(3);
        priorityQueue2.add(9);

        System.out.println(priorityQueue2.peek());

        //Using custom Comparator
        PriorityQueue<Integer> pQueue
                = new PriorityQueue<>(
                new Comparator<Integer>() {

                    // Compare method for place element in
                    // reverse order
                    public int compare(Integer a, Integer b)
                    {
                        if (a < b)
                            return 1;
                        if (a > b)
                            return -1;
                        return 0;
                    }
                });

            pQueue.add(10);
            pQueue.add(15);
            pQueue.add(20);
            pQueue.add(5);

        System.out.println(pQueue.peek());


        //Using lambda expression
        PriorityQueue<Integer> prQueue=new PriorityQueue<>((a,b)->b.compareTo(a));
        prQueue.add(10);
        prQueue.add(15);
        prQueue.add(20);
        prQueue.add(5);

        System.out.println(prQueue.peek());
    }
}
