package Java8;

import java.util.Optional;
;

public class Question7 {

	public static void main(String[] args) {
		
		String s = "kafka";
		
		Optional<Character> ch = s.chars().mapToObj(c -> (char)c).filter(c -> s.indexOf(c) == s.lastIndexOf(c)).findFirst();
		
		ch.ifPresentOrElse(System.out::println , () -> System.out.println("There is no non-repeating character"));
	}
}
