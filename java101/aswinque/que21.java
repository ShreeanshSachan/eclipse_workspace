package aswinque;

import java.util.Scanner;

public class que21 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of elements in the array : ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		int small = 100000;
		int large = -1000000;
		for(int i = 0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
			small = Math.min(small, arr[i]);
			large = Math.max(large, arr[i]);
		}
		
		System.out.println("The smallest and largest elements from the array are : "+small+" "+large);
		
		sc.close();
	}
}
