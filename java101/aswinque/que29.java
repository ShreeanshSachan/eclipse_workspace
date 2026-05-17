package aswinque;

import java.util.*;

public class que29 {
	
	private static boolean prime(int num) {

		for(int i = 2 ; i <= (num+1)/2 ; i++) {
			if(num%i == 0) {
				return false;
			}
		}
		
		return true;
		
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the left and right extremes : ");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		for(int i = n1 ; i<=n2 ; i++) {
			if(prime(i)) {
				System.out.print(i+" ");
			}
		}
		
		sc.close();
		
	}	
}
