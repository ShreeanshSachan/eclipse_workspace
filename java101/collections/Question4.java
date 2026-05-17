package collections;

import java.util.*;

class Date{
	
	protected int day;
	protected int month;
	protected int year;
	
	Date(int day , int month , int year){
		this.day = day;
		this.month = month;
		this.year =year;
	}
	
	@Override
	public int hashCode() {
		return day+month*30;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		if(!(obj instanceof Date)) {
			return false;
		}
		
		Date d = (Date)obj;
		return this.day == d.day && this.month == d.month;
	}
	
}
public class Question4 {

	public static void main(String[] args) {
		
		HashMap<Date,String> mp = new HashMap<>();
		
		Date d1 = new Date(22,9,2007);
		Date d2 = new Date(26,1,2004);
		Date d3 = new Date(22,9,2003);
		
		mp.put(d1,"Arnav");
		mp.put(d2, "Shreeansh");
		mp.put(d3, "Sujal");
		
		System.out.println(mp.get(d1));
		System.out.println(mp.get(d2));
		System.out.println(mp.get(d3));
	}
}
