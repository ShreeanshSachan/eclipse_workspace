package aswinque;

import java.util.Scanner;
public class que6 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		
		boolean[] seen = new boolean[256];
		boolean[] duplicate = new boolean[256];
		for(int i = 0 ; i<str.length() ; i++) {
			char c = str.charAt(i);
			if(!seen[c]) {
				seen[c] = true;
			}
			else {
				duplicate[c] = true;
			}
		}
		
		System.out.println("Printing Unique Characters : ");
		for(int i = 0 ; i<str.length() ; i++) {
			char c = str.charAt(i);
			if(seen[c] && !duplicate[c]) {
				System.out.println(c);
			}
		}
		
		sc.close();
		
	}

}
