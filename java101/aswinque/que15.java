package aswinque;

import java.util.*;

public class que15 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string : ");
		String str = sc.nextLine();
		
		char[] c = str.toLowerCase().toCharArray();
		Arrays.sort(c);
		String res = new String(c);
		
		System.out.println("String with characters arranged alphabetically : "+res);
		
		sc.close();
	}
}
