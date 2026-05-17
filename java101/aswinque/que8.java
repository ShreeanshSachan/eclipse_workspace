package aswinque;

import java.util.Scanner;

public class que8 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String str = sc.nextLine();
		
		System.out.println("Enter the character : ");
		char c = sc.next().charAt(0);
		
		int freq = 0;
		for(Character ch : str.toCharArray()) {
			if(ch == c) {
				freq++;
			}
		}
		
		System.out.println("Character "+c+" is repeated : "+freq);
		
		sc.close();
	}

}
