package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Stream;

public class Question19 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29);
		
		System.out.println("The Number of elements in the list : "+li.stream().count());
		
		BinaryOperator<Integer> small = new BinaryOperator<Integer>() {

			@Override
			public Integer apply(Integer t, Integer u) {
				if(t<u) {
					return t;
				}
				return u;
			}
			
		};
		
		Optional<Integer> min = li.stream().reduce(small);
		
		min.ifPresent(m -> System.out.println("The Minimum element in list is : " + m));

		BinaryOperator<Integer> large = new BinaryOperator<Integer>() {

			@Override
			public Integer apply(Integer t, Integer u) {
				if(t>u) {
					return t;
				}
				return u;
			}
			
		};
		
		Optional<Integer> max = li.stream().reduce(large);
		
		max.ifPresent(m -> System.out.println("The Maxiumu element in the list is : "+m));
		
		BinaryOperator<Integer> add = new BinaryOperator<Integer>() {

			@Override
			public Integer apply(Integer t, Integer u) {
				return t+u;
			}
			
		};
		
		Optional<Integer> sum = li.stream().reduce(add);
		
		sum.ifPresent(m -> System.out.println("The Sum of all the elements in the list is : "+m));
		
		if(sum.isPresent()) {
			long count = li.stream().count();
			double avg = (double)sum.get()/count;
			System.out.println("The Average of all elements in the list are : "+avg);
		}
		else {
			System.out.println("The list has no elements");
		}
		
	}
}
