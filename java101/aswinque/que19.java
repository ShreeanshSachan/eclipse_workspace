package aswinque;

import java.util.Scanner;

public class que19 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String str = sc.nextLine();
		
		int freq = 0;
		for(Character ch : str.toCharArray()) {
			if(ch == 'a') {
				freq++;
			}
		}
		
		System.out.println("a repeats : "+freq+" times");
		
		sc.close();
	}

}
