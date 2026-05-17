package aswinque;

import java.util.Scanner;


public class que27 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the sizes of 2 arrays : ");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		int[] arr1 = new int[n1];
		int[] arr2 = new int[n2];
		
		System.out.println("Enter the elements for Array-1 : ");
		for(int i = 0 ; i<n1 ; i++) {
			arr1[i] = sc.nextInt();
		}
		
		System.out.println("Enter the elements for Array-2 : ");
		for(int i = 0 ; i<n2 ; i++) {
			arr2[i] = sc.nextInt();
		}
		
		int[] res_arr = new int[n1+n2];
		System.out.println("Merging two arrays into one : ");
		for(int i = 0 ; i<n1+n2 ; i++) {
			if(i<n1) {
				res_arr[i] = arr1[i];
			}
			else {
				res_arr[i] = arr2[i-n1];
			}
		}
		
		for(int x : res_arr) {
			System.out.print(x + " ");
		}
		
		sc.close();
	}
}
