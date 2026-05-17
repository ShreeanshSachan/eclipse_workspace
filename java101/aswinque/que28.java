package aswinque;

import java.util.*;

public class que28 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		
		System.out.println("Prime Factors of "+n+" are : ");
		for(int i = 2 ; i<=n/i ; i++) {
			while(n%i == 0) {
				System.out.print(i+" ");
				n /= i;
			}
		}
		if(n>1) {
			System.out.print(n);
		}
		
		sc.close();
	}
}
