package collections;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // add elements
        pq.add(40);
        pq.add(10);
        pq.add(30);
        pq.add(20);

        // head element
        System.out.println("Peek: " + pq.peek());

        // remove elements based on priority
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}

