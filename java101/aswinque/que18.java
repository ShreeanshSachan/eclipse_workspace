package aswinque;

import java.util.*;

public class que18 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of numbers to be accepted : ");
		int n = sc.nextInt();
		
		int eve_sum = 0;
		int cou_eve = 0;
		int odd_sum = 0;
		int cou_odd = 0;
		
		for(int i = 0 ; i<n ; i++) {
			int num = sc.nextInt();
			if(num%2 == 0) {
				eve_sum += num;
				cou_eve++;
			}
			else {
				odd_sum += num;
				cou_odd++;
			}
		}
		
		double eve_avg = eve_sum / cou_eve;
		double odd_avg = odd_sum / cou_odd;
		
		System.out.println("Even Average : "+eve_avg+"\nOdd Average : "+odd_avg);
		
		sc.close();
	}
}
