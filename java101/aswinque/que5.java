package aswinque;

import java.util.Scanner;

public class que5 {

    public static String recurreverse(String str, int start, int end) {
        if (start > end) {
            return "";
        }
        return str.charAt(end) + recurreverse(str, start, end - 1);
    }

    public static String reverse(String str) {
        String s = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            s += str.charAt(i);
        }
        return s;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        System.out.println("Reversed string using recursion: " +recurreverse(str, 0, str.length() - 1));

        System.out.println("Reversed string without using recursion: " +reverse(str));

        sc.close();
    }
}
