package Java8;

import java.util.Optional;

public class Question8 {

	public static void main(String[] args) {
		
		String str = "nietzsche";
		
		Optional<Character> ch = str.chars().mapToObj(c -> (char)c).filter(c -> str.indexOf(c) != str.lastIndexOf(c)).findFirst();
		
		ch.ifPresentOrElse(System.out::println , () -> System.out.println("There is no repeating character"));
		
	}
}
