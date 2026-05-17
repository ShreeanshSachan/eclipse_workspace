package Java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Question14 {
	
	public static void main(String[] args) {
		
		List<Integer> li = Arrays.asList(2,3,34,5,5,4,3,3,3);
		
		Map<Integer,Long> mp = li.stream().collect(Collectors.groupingBy(n->n, LinkedHashMap::new,Collectors.counting()));
		
		mp.forEach((ele,freq) -> System.out.println(ele+ " -> "+freq));
	}

}
