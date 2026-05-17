package aswinque;

import java.util.*;

public class que17 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Start enetring 10 numbers : ");
		
		int sum = 0;
		for(int i = 0 ; i<10 ; i++) {
			int n = sc.nextInt();
			sum += n;
		}
		
		double avg = sum/10.0;
		System.out.println("The average is : "+avg);
		
		sc.close();
	}
}
