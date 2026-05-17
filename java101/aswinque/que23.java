package aswinque;

import java.util.Scanner;

public class que23 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of the array : ");
		int n = sc.nextInt();
		
		if(n == 0) {
			System.out.println("No elements in the array");
			return;
		}
		else if(n == 1) {
			System.out.println("Array has only one element");
			return;
		}
		else if(n == 2){
			System.out.println("Enter the numbers : ");
			int n1 = sc.nextInt();
			int n2 = sc.nextInt();
			System.out.println("The second largest number is : "+Math.min(n1, n2));
			return;
		}
		
		System.out.println("Enter the Numbers : ");
		int[] arr = new int[n];
		int big = Integer.MIN_VALUE;
		int big2 = Integer.MIN_VALUE;
		
		for(int i = 0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
			if(arr[i] > big) {
				big2 = big;
				big = arr[i];
			}
			else if(arr[i] > big2 && arr[i] < big) {
				big2 = arr[i];
			}
		}
		System.out.println("The second largest number is : "+big2);
		
		sc.close();
	}
}
