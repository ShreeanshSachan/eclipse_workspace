package aswinque;

import java.util.Scanner;

public class que11 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String s1 = "Java";
		
		char[] arr = {'J','a','v','a'}; 
		
		String s2 = new String(arr);
		
		System.out.println("Are s1 and s2 equal using equals() ? "+s1.equals(s2));
		
		System.out.println("Are s1 and s2 equal using == ? "+(s1 == s2));
		
		sc.close();
	}
}
