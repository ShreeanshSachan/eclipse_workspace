package Strings;

public class StringConstructors {
	
	public static void main(String[] args) {
		char c[] = {'a','b','c','d','e','f'};
		//initializing empty string
		String s = new String();
		System.out.println(s);
		//Initializing using char array
		String s1 = new String(c);
		System.out.println(s1);
		//String(char array , int startIndex , int noofchars)
		String s2 = new String(c,2,3);
		System.out.println(s2);
		//passing string object as parameter
		String s3 = new String(s2);
		System.out.println(s3);
		//passing byte array
		byte ascii[] = {65,66,67,68,69,70};
		String s4 = new String(ascii);
		System.out.println(s4);
		//the contents of the array are simply copied or passed by value, any changes made afterwards are not reflected on the string
		//objects of stringbuffer and stringbuilder can be passed as well
		String obj = "Java";
		String obj2 = "Java";
		//obj and obj2 point to the same address, JVM checks for Java again and finds that it already exosts so it does not create a new object rather references the same obj
		//this mechanism is String constant pool
		System.out.println(obj == obj2);
		String obj3 = new String("Java");
		System.out.println((obj == obj3) + " "+ (obj.equals(obj3)));
	}
}
