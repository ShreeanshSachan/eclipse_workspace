package aswinque;

import java.util.*;

public class que38 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		
		String s = "";
		for(int i = 0 ; i<str.length() ; i++) {
			if(str.charAt(i) != ' ') {
				s+=str.charAt(i);
			}
		}
		
		System.out.println("String without spaces : "+s);
		
		sc.close();
	}
}
