package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;

public class Question6 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,8,2,7,3,6,4,5);
		
		BinaryOperator<Integer> b = new BinaryOperator<Integer>() {
			@Override
			public Integer apply(Integer t, Integer u) {
				if(t>u) {
					return t;
				}
				return u;
			}	
		};
		
		Optional<Integer> maxele = li.stream().reduce(b);
		
		maxele.ifPresent(System.out::println);
	}
}
