package Java8;

import java.util.Arrays;
import java.util.List;

public class Question5 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,2,3,4,5,6,7,8);
		
		System.out.println(li.stream().count());
	}
}
