package aswinque;

import java.util.Scanner;

public class que1 {

	public static String reverse(String str) {
		
		String s = "";
		
		for(int i = str.length()-1 ; i>=0 ; i--) {
			s += str.charAt(i);
		}
		
		return s;
		
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string s1 : ");
		String s1 = sc.nextLine();
		
		System.out.println("Enter the string s2 : ");
		String s2 = sc.nextLine();
		
		System.out.println("The two strings are reverse of each other ? "+(s1.equals(reverse(s2))));
		
		sc.close();
		
		/*
		String reverse = new StringBuilder(s2).reverse().toString();
		System.out.println("Are the two strings reverse of each other ? "+s1.equals(reverse));
		*/
	}
}
