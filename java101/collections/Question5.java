package collections;

import java.util.*;

class Employee{
	
	protected String ID;

	
	Employee(String ID){
		this.ID = ID;
	}
	
	@Override
	public int hashCode() {
		return 1;
	}
	
	@Override
	public boolean equals(Object obj) {
		return true;
	}
	
}
public class Question5 {

	public static void main(String[] args) {
		
		Hashtable<Employee , String> table = new Hashtable<>();
		
		Employee e1 = new Employee("E001");
		Employee e2 = new Employee("E002");
		Employee e3 = new Employee("E003");
		Employee e4 = new Employee("E004");
		
		table.put(e1, "Shreeansh");
		table.put(e2, "Arnav");
		table.put(e3, "Pancho");
		table.put(e4, "GadhaSwamy");
		
		System.out.println(table.get(e1));
		System.out.println(table.get(e2));
		System.out.println(table.get(e3));
		System.out.println(table.get(e4));
		
	}
}
