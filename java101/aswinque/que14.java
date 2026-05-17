package aswinque;

import java.util.Scanner;

public class que14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the strings : ");
        String str1 = sc.nextLine().toLowerCase();
        String str2 = sc.nextLine().toLowerCase();

        int[] freq = new int[26];
        for (char c : str1.toCharArray()) {
            freq[c - 'a']++;
        }

        for (char c : str2.toCharArray()) {
            freq[c - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                System.out.println("The strings are not anagram");
                return;
            }
        }

        System.out.println("The strings are anagram");
        sc.close();
    }
}
