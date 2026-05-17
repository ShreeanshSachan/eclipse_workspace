package aswinque;

import java.util.*;

public class que25 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array : ");
		int n = sc.nextInt();
		
		int[] arr1 = new int[n];
		int[] arr2 = new int[n];
		
		System.out.println("Populate Array-1 : ");
		for(int i = 0 ; i<n ; i++) {
			arr1[i] = sc.nextInt();
			arr2[i] = arr1[i];
		}
		
		System.out.println("Elements in array-2 are : ");
		for(int x : arr2) {
			System.out.print(x+" ");
		}
		
		sc.close();
	}
}
