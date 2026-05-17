package Strings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Question2 {

	public static void main(String[] args) {
		
		Scanner sc=  new Scanner(System.in);
		
		System.out.println("Enter the string");
		String str = sc.next();
		
		if(str.length()<2 || str.length()>10) {
			System.out.println("Length of the string needs to be between 2 and 10");
			sc.close();
			return;
		}
		
		for(int i = 0 ; i<str.length() ; i++) {
			if(!Character.isAlphabetic(str.charAt(i))) {
				System.out.println("The string should only contain alphabets");
				sc.close();
				return;
			}
		}
		
		String strlow = str.toLowerCase();
		
		int sum = 0;
		int avg = 0;
		
		for(int i = 0 ; i<str.length() ; i++) {
			sum += strlow.charAt(i);
		}
		
		avg = sum/str.length();
		
		char end = (char) avg;
		
		Map<Character,Integer> map = new LinkedHashMap<>();
		
		for (char ch : strlow.toCharArray()) {
	         map.put(ch, map.getOrDefault(ch, 0) + 1);
	    }
		 
	    StringBuilder sb = new StringBuilder();
	    for (Map.Entry<Character, Integer> entry : map.entrySet()) {
	         sb.append(entry.getKey());
	         sb.append(entry.getValue());
	     }
	     sb.append(end);
	        
	     System.out.println(sb.toString());

	     sc.close();
		
	}
}
