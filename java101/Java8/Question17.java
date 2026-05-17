package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;

public class Question17 {

	public static void main(String[] args) {
		
		List<String> li = Arrays.asList("USA", "Japan", "France", "Germany", "Italy", "U.K.","Canada");
		
		Function<String,String> f = new Function<String,String>() {

			@Override
			public String apply(String t) {
				return t.toUpperCase();
			}
			
		};
		
		BinaryOperator<String> b = new BinaryOperator<String>() {

			@Override
			public String apply(String t, String u) {
				return t+","+u;
			}
			
		};
		
		Optional<String> str = li.stream().map(f).reduce(b);
		
		str.ifPresentOrElse(System.out::println , () -> System.out.println("There are no elements in the List"));
	}
}
