package Strings;

public class StringOperations {

	public static void main(String[] args) {
		String s = "Java";
		System.out.println(s.length());
		String name = "John Snow";
		String concatString = name + ",the king in the north !!";
		System.out.println(concatString);
		int x = 9;
		String constr = "Naruto carries the power of the "+x+"-tailed fox";
		System.out.println(constr);
		String str1 = "four : "+2+2;
		System.out.println(str1); // not four : 4 but four : 22
		System.out.println(String.valueOf(x));
		
		//charAt() : fetches element at that index
		System.out.println(str1.charAt(3));
		
		//getChars() : fetches multiple elements
		//void getChars(int sourceStart , int sourceEnd , char arr[] , int targetStart)
		char arr[] = new char[4];
		concatString.getChars(7, 11, arr, 0);
		System.out.println(arr);
		
		// getBytes() : converts the string into a byte array (ASCII / UTF-8 encoding)
        // Syntax: byte[] getBytes()
        byte[] byteArr = concatString.getBytes();
        System.out.println("Byte array of concatString:");
        for (byte b : byteArr) {
            System.out.print(b + " "); // prints ASCII value of each character
        }
        System.out.println();
        
        // toCharArray() : converts the entire string into a char array
        // Syntax: char[] toCharArray()
        char[] charArr = concatString.toCharArray();
        System.out.println("Char array of concatString:");
        for (char c : charArr) {
            System.out.print(c + " "); // prints each character
        }
        System.out.println();
        
        //equals() and equalsIgnoreCase() 
        //boolean equals(object str) / boolean equalsIgnoreCase(object str)
        String x1 = "Hello";
        String x2 = "HELlo";
        System.out.println("equals : "+(x1.equals(x2))+" equalsIgnoreCase : "+(x1.equalsIgnoreCase(x2)));
        
        String lawyer1 = "Harvey Specter";
        String lawyer2 = "Harvey Spectacles";

        // regionMatches() : compares a specific part of strings
        // In Suits, Harvey only cares about the first 12 characters to see if someone is “Harvey Specter”
        //boolean regionMatches(int startIndex, String str2, int str2StartIndex , int str2EndIndex)
        boolean isHarvey = lawyer1.regionMatches(0, lawyer2, 0, 12); 
        System.out.println("Is this really Harvey? " + isHarvey);

        // ignore case example
        //boolean regionMatches(boolean ignoreCase, int StartIndex , String str2 , int numChars)
        String lawyer3 = "harvey specter";
        boolean isHarveyIgnoreCase = lawyer1.regionMatches(true, 0, lawyer3, 0, 12);
        System.out.println("Is this Harvey (cases ignored)? " + isHarveyIgnoreCase);
        
        //startsWith() and endsWith() : returns boolean values
        String attack = "Kamehameha!!!";
	     if (attack.endsWith("!!!")) {
	         System.out.println("This is serious business! Maximum power!");
	     } else {
	         System.out.println("Just a warm-up");
	     }

	     String chem1 = "Blue Sky";
         String chem2 = "Heisenberg Special";

         // compareTo() : compares two strings lexicographically
         // Returns 0 if equal, <0 if first string comes before second, >0 if after
         //returns -6 because chem1[0] - chem2[0] = 'B'-'H' = -6
         int result = chem1.compareTo(chem2);
         System.out.println("Blue Sky vs Heisenberg Special: " + result);
         if (result < 0) {
        	 System.out.println("Blue Sky formula takes the lead! Walter is happy.");
         } else if (result > 0) {
        	 System.out.println("Heisenberg Special dominates! Jesse better watch out.");
         } else {
        	 System.out.println("Both formulas are identical! Walter approves.");
         }
         
         //indexOf() and lastIndexOf()
         //int indexOf(char ch)
         //int indexOf(char ch, int fromIndex)
         //int indexOf(String str)
         //int indexOf(String str, int fromIndex)
         String text = "Breaking Bad";
         int firstB = text.indexOf('B');      // First 'B'
         int firstA = text.indexOf('a');      // First 'a'
         int from5 = text.indexOf('a', 5);    // First 'a' after index 5

         System.out.println(firstB); // 0
         System.out.println(firstA); // 3
         System.out.println(from5);  // 8
         
         String dialogue = "   I am the one who knocks   ";

         // substring() : extracts a portion of the string
         // substring(int beginIndex)
         // substring(int beginIndex, int endIndex)
         // beginIndex → inclusive, endIndex → exclusive
         String part = dialogue.substring(7, 24);
         System.out.println(part);   // the one who knocks

         // concat() : joins two strings
         // Works like + but only for strings
         String fullDialogue = part.concat("!");
         System.out.println(fullDialogue);

         // replace() : replaces characters or substrings
         // replace(oldChar, newChar)
         // replace(oldString, newString)
         String politeVersion = fullDialogue.replace("knoc", "rings the bell");
         System.out.println(politeVersion);

         // trim() : removes leading and trailing spaces only
         String trimmedDialogue = dialogue.trim();
         System.out.println(trimmedDialogue);
         
         String gojoLine = "Between heaven and hell, I alone stand chosen";

         // toUpperCase() : converts all characters to uppercase
         String awakenedGojo = gojoLine.toUpperCase();
         System.out.println(awakenedGojo);

         // toLowerCase() : converts all characters to lowercase
         String enlightenedGojo = gojoLine.toLowerCase();
         System.out.println(enlightenedGojo);
         if (awakenedGojo.contains("CHOSEN")) {
             System.out.println("Limitless understood. Hollow Purple unlocked.");
         }
         
         //split() : splits the string based on a passed regex
         //String[] split(String regExp)
         String curseSpeech = "Infinity,Limitless,Domain,Expansion";
         String[] techniques = curseSpeech.split(",");
         System.out.println("Techniques unlocked:");
         for (String tech : techniques) {
             System.out.println(tech);
         }
         
        
	}
}
