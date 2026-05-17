package collections;

import java.util.*;

class Person implements Comparable<Person>{
	
	protected int height;
	protected int weight;
	protected String name;
	
	Person(int weight , int height , String name){
		this.weight = weight;
		this.height = height;
		this.name = name;
	}
	
	@Override
	public int compareTo(Person o) {
		
		if(this.weight == o.weight) {
			return this.height - o.weight;
		}
		
		return this.weight - o.weight;
	}
	
}
public class Question1 {

	public static void main(String[] args) {
		
		TreeSet<Person> set = new TreeSet<>();
		
		set.add(new Person(70, 175, "Rahul"));
        set.add(new Person(65, 170, "Amit"));
        set.add(new Person(70, 165, "Suresh"));
        set.add(new Person(60, 160, "Ravi"));
        set.add(new Person(65, 180, "Ankit"));
        
        for(Person p : set) {
        	System.out.println("Name : "+p.name+" Height : "+p.height+" Weight : "+p.weight);
        }
		
	}
}
