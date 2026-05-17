package aswinque;

import java.util.*;

public class que33 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		
		int digits = 0;
		while(n != 0) {
			digits++;
			n/= 10;
		}
		
		System.out.println("No.of digits are : "+digits);
		
		sc.close();
	}
}
