package aswinque;

import java.util.*;

public class que36 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of the array : ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter the elements of the array : ");
		for(int i = 0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter degree of rotation : ");
		int num = sc.nextInt();
		
		num = num%n;
		
		System.out.println("Left Rotation : ");
		int k = 0;
		int[] left = new int[n];
		for(int i = num ; i<n ; i++) {
			left[k++] = arr[i];
		}
		for(int i = 0 ; i<num ; i++) {
			left[k++] = arr[i];
		}
		for(int x : left) {
			System.out.print(x+" ");
		}
		System.out.println();
		
		System.out.println("Right Rotation : ");
		k = 0;
		int[] right = new int[n];
		for(int i = n-num ; i<n ; i++) {
			right[k++] = arr[i];
		}
		for(int i = 0 ; i<n-num ; i++) {
			right[k++] = arr[i];
		}
		for(int x : right) {
			System.out.print(x+" ");
		}
		
		sc.close();
	}
}
