package aswinque;

import java.util.*;

public class que37 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string : ");
		String str = sc.nextLine();
		int i = 0;
		try {
			
			while(str.charAt(i) != '\0') {
				i++;
			}
		}
		catch(StringIndexOutOfBoundsException e) {}
		
		System.out.println("The length of the string is : "+i);
		
		sc.close();
	}
}
