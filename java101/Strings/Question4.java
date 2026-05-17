package Strings;

import java.util.Scanner;

class RomanNumeralProcessor {

    public static boolean isValidRoman(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch != 'I'&& ch !='V' && ch!= 'X'&& ch != 'L' && ch != 'C'&& ch !='D' && ch !='M') {
                return false;
            }
        }
        return true;
    }

    public static int convertToInteger(String s) {
        int total = 0;

        for(int i = 0; i < s.length(); i++) {
            int current = valueOf(s.charAt(i));

            if(i + 1 < s.length()) {
                int next = valueOf(s.charAt(i + 1));

                if(current < next) {
                    total -= current;
                } 
                else{
                    total += current;
                }
            } 
            else{
                total += current;
            }
        }
        return total;
    }

    private static int valueOf(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}

public class Question4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Roman Numberal");
		String str = sc.next();
		
		if(!RomanNumeralProcessor.isValidRoman(str)) {
	          System.out.println("Invalid Roman String");
	          sc.close();
	          return;
	    }
		
		int result = RomanNumeralProcessor.convertToInteger(str);
        System.out.println(result);
        
		sc.close();
		
	}
}
