package aswinque;

import java.util.*;
public class que26 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array : ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		System.out.println("Enter the elements : ");
		for(int i = 0 ; i <n ; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Displaying Odd numbers : ");
		for(int x : arr) {
			if(x%2 == 1) {
				System.out.print(x+" ");
			}
		}
		System.out.println();
		
		System.out.println("Displaying Even Numbers : ");
		for(int x : arr) {
			if(x%2 == 0) {
				System.out.print(x+" ");
			}
		}
		
		sc.close();
	}
}
