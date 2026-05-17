package Strings;

import java.util.Scanner;

public class NoofwordsinSentence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String[] arr = str.split(" ");
		int count = 0;
		for(String x : arr) {
			count++;
		}
		System.out.println(count);
		sc.close();
	}
}
