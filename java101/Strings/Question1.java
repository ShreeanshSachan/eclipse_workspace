package Strings;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Question1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence : ");
        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ' && !Character.isLetter(ch)) {
                System.out.println("Enter a valid sentence, the sentence should contain only alphabets and spaces");
                sc.close();
                return;
            }
        }

        String[] arr = str.split(" ");

        for (String s : arr) {
            Set<Character> set = new HashSet<>();
            for (char ch : s.toLowerCase().toCharArray()) {
                set.add(ch);
            }

            int count = 0;

            if (s.length() % 2 == 0) {
                for (char ch : set) {
                    if (isVowel(ch)) {
                        count++;
                    }
                }
                System.out.println("There are "+count+" vowels in the word "+s);

            } else {
                for (char ch : set) {
                    if (!isVowel(ch)) {
                        count++;
                    }
                }
                System.out.println("There are "+count+" consonants in the word " +s);
            }
        }

        sc.close();
    }
    static boolean isVowel(char ch) {
        return ch =='a'||ch =='e'||ch=='i'||ch =='o'||ch =='u';
    }
}
