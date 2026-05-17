package aswinque;

import java.util.Scanner;

public class que12 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter both the strings : ");
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		
		boolean[] arr = new boolean[256];
		
		for(Character c : s2.toCharArray()) {
			arr[c] = true;
		}
		
		String res = "";
		for(Character c : s1.toCharArray()) {
			if(!arr[c]) {
				res += c;
			}
		}
		
		System.out.println("String 1 without characters in String 2 : "+res);
		sc.close();
	}
}
