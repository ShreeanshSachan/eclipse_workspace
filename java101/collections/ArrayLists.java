package collections;

import java.util.*;

public class ArrayLists {

	public static void main(String[] args) {
		
		 ArrayList<Integer> list = new ArrayList<>();

	        // add elements
	        list.add(10);
	        list.add(20);
	        list.add(30);

	        // add element at index : O(1)
	        list.add(1, 15);

	        // get element : O(1)
	        System.out.println("Element at index 2: " + list.get(2));

	        // update element
	        list.set(2, 25);

	        // remove element by index : O(n)
	        list.remove(0);

	        // check size
	        System.out.println("Size: " + list.size());

	        // check element existence
	        System.out.println("Contains 20? " + list.contains(20));

	        // iterate using iterator : O(n)
	        Iterator<Integer> it = list.iterator();
	        while (it.hasNext()) {
	            System.out.println(it.next());
	        }

	        // check empty
	        System.out.println("Is empty? " + list.isEmpty());

	        // clear list
	        list.clear();
	        System.out.println("After clear, size: " + list.size());

	}
}
