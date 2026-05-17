package aswinque;

import java.util.*;

public class que16 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		String str = Integer.toString(num);
		char[] c = str.toCharArray();
		Arrays.sort(c);
		String res = new String(c);
		
		System.out.println("Number with sorted digits : "+res);
		sc.close();
	}
}
