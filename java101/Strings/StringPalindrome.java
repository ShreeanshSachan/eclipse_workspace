package Strings;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		int i = 0 , j = str.length()-1;
		boolean flag = false;
		str.toLowerCase();
		while(i<=j) {
			if(str.charAt(i) != str.charAt(j)) {
				flag = true;
				break;
			}
			i++;
			j--;
		}
		if(flag) {
			System.out.println("String is not a Palindrome");
		}
		else {
			System.out.println("String is a Palindrome");
		}
		sc.close();
	}
}
