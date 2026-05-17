//Passing Lambda Functions as Arguments to a method

package lambda;


@FunctionalInterface
interface StringFunc{
	
	String func(String s);
	
}

public class Demo4 {
	
	static String strfun(StringFunc sf , String s) {
		
		return sf.func(s);
		
	}

	public static void main(String[] args) {
		
		String instr = "With great power comes great responsibility";
		String outstr;
		
		System.out.println("String before any operation : "+instr);
		
		outstr = strfun((str) -> str.toUpperCase() , instr);
		
		System.out.println("String after lambda : "+outstr);
		
		outstr = strfun((str) ->{
			String res = "";
			int n = str.length()-1;
			for(int i = n ; i >= 0 ; i--) {
				res += str.charAt(i);
			}
			return res;
		},instr);
		
		System.out.println("instr after reversing is : "+outstr);
		
		StringFunc removespace = (str) ->{
			String res = "";
			for(int i = 0 ; i < str.length() ; i++) {
				if(str.charAt(i) != ' ') {
					res += str.charAt(i);
				}
			}
			return res;
		};
		
		System.out.println("String without white Spaces : "+strfun(removespace,instr));
	}
}
