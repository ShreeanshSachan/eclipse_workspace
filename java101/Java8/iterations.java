package Java8;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class iterations {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,2,3,4,5,6);
		
		//External Iterations : the interations are made from outside the object
		//Traditional For loop
		
		/*
		for(int i = 0 ; i<6 ; i++) {
			System.out.println(li.get(i));
		}
		*/
		
		//Using Iterators
		
		/*
		Iterator<Integer> it = li.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		*/
		
		//Using for-each (advanced loops) loop
		
		/*
		for(Integer x : li) {
			System.out.println(x);
		}
		*/
		
		// Internal Iterations : Using Streams
		
		//forEach creates an object of Consumer interface which is a functional interface, meaning lambda expressions can be used to define it.
		//the method's name in the Consumer interface is accept(), return type void, and takes one parameter of an datatype.
		li.forEach(i -> System.out.println(i));
		
		Consumer<Integer> c = new Consumer<Integer>() { //we use an anonymous class here, Consumer is not a class. Interger is an object 
			@Override
			public void accept(Integer i) {  //this is the functional interface's method.
				System.out.println(i);
			}
		};
		
		List<Integer> li2 = Arrays.asList(10,20,30,40,50);
		
		//li2.forEach(c);
		
		li2.forEach(System.out::println); //method as reference
		
		li2.forEach(iterations::increment2);
		
	}
	
	public static void increment2(int i) {
		System.out.println(i+2);
	}
}
