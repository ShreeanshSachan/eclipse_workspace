package collections;

import java.util.*;

public class Question2 {

	public static void main(String[] args) {
		
		LinkedHashSet<Integer> LHset = new LinkedHashSet<>();
		
		LHset.add(10);
		LHset.add(20);
		LHset.add(50);
		LHset.add(40);
		LHset.add(60);
		
		HashSet<Integer> hashset = new HashSet<>();
		
		hashset.add(10);
		hashset.add(40);
		hashset.add(50);
		hashset.add(30);
		hashset.add(20);
		
		System.out.println("The Order in treeset : "+LHset);
		
		System.out.println("The Order in hashset : "+hashset);
		
	}
}
