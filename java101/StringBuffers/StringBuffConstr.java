package StringBuffers;

public class StringBuffConstr {

	public static void main(String[] main) {
		// StringBuffer() 
		//default capacity = 16
        StringBuffer sb1 = new StringBuffer();
        System.out.println(sb1);
        System.out.println("Capacity: " + sb1.capacity());
        
        // StringBuffer(int capacity)
        //creating stringbuffer with initial capacity
        StringBuffer sb2 = new StringBuffer(50);
        System.out.println("Capacity: " + sb2.capacity());

        // StringBuffer(String str)
        //creating stringbuffer with a String
        StringBuffer sb3 = new StringBuffer("Heisenberg");
        System.out.println(sb3);
        // Capacity = str.length() + 16
        System.out.println("Capacity: " + sb3.capacity());

        // appending data (modifies the same object)
        // StringBuffer append(String str)
        sb3.append(" says");
        sb3.append(" I am the danger");
        System.out.println(sb3);

        //inserting data at a specific position
        // StringBuffer insert(int offset, String str)
        sb3.insert(10, " White");
        System.out.println(sb3);

        //replacing part of the buffer
        // StringBuffer replace(int start, int end, String str)
        sb3.replace(0, 10, "Walter");
        System.out.println(sb3);

        // deleting characters
        // StringBuffer delete(int start, int end)
        sb3.delete(6, 11);
        System.out.println(sb3);

        // reversing the content
        // StringBuffer reverse()
        sb3.reverse();
        System.out.println(sb3);
        
        // void ensureCapacity(int minimumCapacity)
        StringBuffer sb = new StringBuffer("Shingeki no Kyojin");
        sb.ensureCapacity(40);
        System.out.println("After ensureCapacity: " + sb.capacity());
        
        // int length()
        System.out.println("Length: " + sb.length());
        
        // void setLength(int newLength)
        sb.setLength(12);
        System.out.println("After setLength: " + sb);
        
        // char charAt(int index)
        System.out.println("Character at index 2: " + sb.charAt(2));

        // void setCharAt(int index, char ch)
        sb.setCharAt(2, 'A');
        System.out.println("After setCharAt: " + sb);
        
        // void getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin)
        char arr[] = new char[5];
        sb.getChars(0, 5, arr, 0);
        System.out.println(arr);
        
        // StringBuffer delete(int start, int end)
        sb.delete(0, 3);
        System.out.println("After delete: " + sb);
        
        // StringBuffer deleteCharAt(int index)
        sb.deleteCharAt(2);
        System.out.println("After deleteCharAt: " + sb);
        
        // String substring(int start, int end)
        String sub = sb.substring(1, 5);
        System.out.println("Substring: " + sub);
	}
}
