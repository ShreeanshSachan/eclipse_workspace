package java101;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Question1 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(2,34,678,3);
		
		Stream<Integer> s = li.stream();
		
		Stream<Integer> s1 = s.filter(i -> i%2 == 0);
		
		s1.forEach(System.out::println);
	}
}
