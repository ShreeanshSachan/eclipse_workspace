package collections;

import java.util.ArrayDeque;

public class ArrayDequeDemo {

    public static void main(String[] args) {

        ArrayDeque<Integer> dq = new ArrayDeque<>();

        // Queue behavior
        dq.offer(10);
        dq.offer(20);
        dq.offer(30);
        System.out.println("Poll: " + dq.poll());

        // Stack behavior
        dq.push(40);
        dq.push(50);
        System.out.println("Pop: " + dq.pop());

        // Deque operations
        dq.addFirst(5);
        dq.addLast(60);

        System.out.println("Peek First: " + dq.peekFirst());
        System.out.println("Peek Last: " + dq.peekLast());
    }
}

