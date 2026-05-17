package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Question10 {

	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(1,8,4,7,3,2,5,6);
		
		Comparator<Integer> com = new Comparator<Integer>() {

			@Override
			public int compare(Integer o1, Integer o2) {
				
				return o2.compareTo(o1);
			}
			
		};
		
		li.stream().sorted(com).forEach(t -> System.out.print(t+" "));
	}
}
