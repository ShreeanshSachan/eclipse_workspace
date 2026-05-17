package Strings;

import java.util.Scanner;

public class Question3 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word");
        String word = sc.nextLine();

        if (word.contains(" ")) {
            System.out.println(word + " should not contain space");
            sc.close();
            return;
        }

        for (int i = 0; i < word.length(); i++) {
            if (!Character.isAlphabetic(word.charAt(i))) {
                System.out.println(word + " is invalid");
                sc.close();
                return;
            }
        }

        word = word.toLowerCase();

        StringBuilder remaining = new StringBuilder();
        boolean allPrime = true;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int ascii = ch;

            if (!isPrime(ascii)) {
                remaining.append(ch);
                allPrime = false;
            }
        }

        if (allPrime) {
            System.out.println(word + " contains only ASCII prime numbers");
            sc.close();
            return;
        }

        remaining.reverse();
        System.out.println("The new word formed is " + remaining);

        sc.close();
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
