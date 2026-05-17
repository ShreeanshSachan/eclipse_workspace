package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Question12 {

	public static void main(String[] args) {
		
		List<String> li = Arrays.asList("abcdefg","abcdef","abcde","abcd","abc","ab");
		
		Predicate<String> p = new Predicate<String>() {

			@Override
			public boolean test(String t) {
				return t.length() > 5;
			}
			
		};
		
		li.stream().filter(p).forEach(str -> System.out.print(str+" "));
		
		
	}
}
