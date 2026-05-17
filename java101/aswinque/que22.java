package aswinque;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class que22 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of elements in the array : ");
		int n = sc.nextInt();
		
		Map<Integer,Integer> map = new HashMap<>();
		int[] arr = new int[n];
		
		System.out.println("Start populating the array : ");
		for(int i = 0 ; i<n ; i++) {
			arr[i] = sc.nextInt();
			if(map.get(arr[i]) == null) {
				map.put(arr[i], 1);
			}
			else {
				map.put(arr[i],map.get(arr[i])+1);
			}
		}
		
		System.out.println("Printing non-repeated numbers : ");
		for(int x : arr) {
			if(map.get(x) == 1) {
				System.out.print(x+" ");
			}
		}
		
		sc.close();
	}
}
