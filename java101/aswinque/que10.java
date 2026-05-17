package aswinque;

import java.util.Scanner;

public class que10 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the digit String : ");
		String str = sc.nextLine();
		
		int num = Integer.parseInt(str);
		
		System.out.println(num);
		
		sc.close();
	}
}
