package aswinque;

import java.util.Scanner;

public class que41 {
	
	private static void encodeMessage(String msg) {
		
		if(msg.length() <= 4) {
			System.out.println("The string <"+msg+"> has minimum length");
			return;
		}
		else {
			for(int i = 0 ; i<msg.length() ; i++) {
				if(msg.charAt(i) == ' ') {
					System.out.println("The String <"+msg+"> should not contain space");
					return;
				}
			}
			int n = msg.length();
			StringBuilder s = new StringBuilder();
			for(int i = 0 ; i<n ; i++) {
				s.append((char)(msg.charAt(i)-n));
			}
			System.out.println("Encoded Message : "+s);
		}
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		
		encodeMessage(str);
		
		sc.close();
	}
}
