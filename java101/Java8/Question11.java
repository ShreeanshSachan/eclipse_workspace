package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Question11 {

	public static void main(String[] args) {
		
		List<Integer> li1 = Arrays.asList(1,2,3,4);
		
		List<Integer> li2 = Arrays.asList(5,6,7,8);
		
		Stream.concat(li1.stream(), li2.stream()).forEach(t -> System.out.print(t+" "));
		
	}
}
