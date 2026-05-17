package collections;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        // List operations : O(1)
        list.add("A");
        list.add("B");
        list.add("C");
        list.add(1, "X");

        //O(n)
        System.out.println("Element at index 2: " + list.get(2));

        // Queue operations
        list.offer("D");       // add at end
        System.out.println("Peek: " + list.peek()); // first element
        System.out.println("Poll: " + list.poll()); // remove first

        // Deque operations
        list.addFirst("START");
        list.addLast("END");

        //O(1)
        list.removeFirst();
        list.removeLast();

        // Iteration
        for (String s : list) {
            System.out.println(s);
        }
	}
	
}
