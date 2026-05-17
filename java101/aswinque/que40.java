package aswinque;

import java.util.Scanner;

public class que40 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		
		String s = "";
		for(int i = 0 ; i<str.length() ; i++) {
			if(i == 0 || i == str.length()-1) {
				s += (char)(str.charAt(i) - 32);
				continue;
			}
			s+=str.charAt(i);
		}
		
		System.out.println("The new String is : "+s);
		
		sc.close();
	}
}
