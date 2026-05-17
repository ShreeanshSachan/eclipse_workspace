package aswinque;

import java.util.Scanner;

public class que4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the numbers : ");
		int base = sc.nextInt();
		int exp = sc.nextInt();
		
		double res = 1;
		for(int i = 1 ; i<=exp ; i++) {
			res /= base;
		}
		System.out.println(base +" power "+exp+" is : "+res);
		sc.close();
	}
}
