package Java8;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class Question3 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,2,1,4,5,2,7,4,7);
		
		Set<Integer> set = new HashSet<>();
		
		Predicate<Integer> duplicate = new Predicate<Integer>() {

			@Override
			public boolean test(Integer t) {
				return !set.add(t);
			}
		};
		
		li.stream().filter(duplicate).forEach(System.out::println);
		
	}
}
