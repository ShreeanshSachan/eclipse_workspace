package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Question4 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(10,20,30,40,50);
		
		Optional<Integer> fe = li.stream().findFirst();
		
		fe.ifPresent(System.out::println);
	}
}
