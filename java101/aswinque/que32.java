package aswinque;

import java.util.*;

public class que32 {
	
	private static void solve(int n) {
		
		int temp = n;
		int digits = 0;
		while(temp!=0) {
			temp /= 10;
			digits++;
		}
		
		int sum = 0;
		temp = n;
		while(temp != 0) {
			int x = temp%10;
			int a = Math.powExact(x, digits);
			sum += a;
			temp /= 10;
		}
		
		if(n == sum) {
			System.out.print(n+" ");
		}
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the range : ");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		for(int i = n1 ; i<n2 ; i++) {
			solve(i);
		}
		
		sc.close();
	}
}
