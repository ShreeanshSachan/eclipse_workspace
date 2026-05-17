package aswinque;

import java.util.*;

public class que31 {

	private static void solve(int n,int digits) {
	
		int sum = 0;
		int temp = n;
		while(temp != 0) {
			int x = temp%10;
			int a = Math.powExact(x, digits);
			sum += a;
			temp /= 10;
		}
		
		System.out.println("Is "+n+" a ArmStrong Number ? "+(sum == n));
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		
		int temp = n;
		int digits = 0;
		while(temp!=0) {
			temp /= 10;
			digits++;
		}
		
		solve(n,digits);
		
		sc.close();
	}
}
