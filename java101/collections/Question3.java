package collections;

import java.util.*;

public class Question3 {

	public static void main(String[] args) {
		
		ArrayList<Character> al = new ArrayList<>();
		
		al.add('a');
		al.add('b');
		al.add('c');
		al.add('d');
		al.add('e');
		
		ListIterator<Character> itr = al.listIterator(al.size());
		
		while(itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
	}
}
