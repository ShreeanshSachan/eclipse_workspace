package java101;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Question2 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,2,11,22,111,222,1111,2222);
		
		Stream<Integer> s = li.stream();
		
		Stream<String> s1 = s.map(String::valueOf);
		
		Stream<String> s2 = s1.filter(str -> str.startsWith("1"));
		
		Stream<Integer> s3 = s2.map(Integer::valueOf);
		
		s3.forEach(System.out::println);
		
	}
}
