package aswinque;

import java.util.*;

public class que30 {

	private static int factorial(int x) {
		
		int prod = 1;
		while(x>0) {
			prod*=x;
			x--;
		}
		
		return prod;
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		
		int sum = 0;
		int temp = n;
		while(temp != 0) {
			int x = temp%10;
			int a = factorial(x);
			sum+=a;
			temp /= 10;
		}
		
		System.out.println("Is "+n+" a Strong Number ? "+(n == sum));
		
		sc.close();
	}
}
