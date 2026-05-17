package optionalClasses;

import java.util.Optional;

public class Demo1 {

	public static void main(String[] args) {
		
		String[] words = new String[10];
		Optional<String> checkNull = Optional.ofNullable(words[5]);
		if(checkNull.isPresent()) {
			String str = words[5].toLowerCase();
			System.out.println(str);
		}
		else {
			System.out.println("word is NULL");
		}
		
		words[2] = "Say my Name\nYou are Heisenberg.\nYou are goddamn right !!!";
		
		Optional<String> emptystr = Optional.empty();
		System.out.println(emptystr);
		
		Optional<String> value = Optional.of(words[2]);
		System.out.println(value);
		
		System.out.println(value.get());
		System.out.println(value.hashCode());
		System.out.println(value.isPresent());
		
	}
}
