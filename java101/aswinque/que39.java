package aswinque;

import java.util.*;

public class que39 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		
		int n = str.length();
		boolean flag = true;
		for(int i = 0 ; i<(n+1)/2 ; i++) {
			if(str.charAt(i) != str.charAt(n-i-1)) {
				flag = false;
				break;
			}
		}
		
		if(flag) {
			System.out.println("The String is a Palindrome");
		}
		else {
			System.out.println("The String is not a Palindrome");
		}
	}
}
