package aswinque;

import java.util.Scanner;

public class que9 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string : ");
		String str = sc.nextLine();
		
		int count_vowel = 0;
		int count_conso = 0;
		
		for(Character c : str.toCharArray()) {
			if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				count_vowel++;
			}
			else {
				count_conso++;
			}
		}
		
		System.out.println("String "+str+" contains "+count_vowel+" vowels and "+count_conso+" consonants");
		sc.close();
	}
}
