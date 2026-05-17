package Java8;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Question18 {

	public static void main(String[] args) {
		
		List<Integer> values = Arrays.asList(1,2,2,3,3,4,5,6);

		// Stream can only be used once, every execution		
		// stream() : creates an object of Stream Interface
		Stream s = values.stream();
		
		Function<Integer,Integer> f = new Function<Integer,Integer>(){

			@Override
			public Integer apply(Integer t) {
				return t*t;
			}
			
		};
		
		Stream s1 = s.map(f);
		s1.forEach(System.out::println);
		
		// A simpler way to write the same thing, 
		
		//Use lambda Functions + method passed as a reference
		//forEach() : it is a terminating function
		
		Set<Integer> set = new HashSet<Integer>();
		
		Predicate<Integer> p = new Predicate<Integer>() {

			@Override
			public boolean test(Integer t) {
				return set.add(t);
			}
			
		};
		
		values.stream().filter(p).map(i->i*i).forEach(System.out::println);
	}
}
