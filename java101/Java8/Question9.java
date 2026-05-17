package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Question9 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,8,2,7,6,3,4,5);
		
		li.stream().sorted().forEach(t -> System.out.print(t+" "));
	}
}
