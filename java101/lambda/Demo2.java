//Block Lambdas

package lambda;

interface BlockLambdas{
	
	int factorial(int n) throws Exception;
	
}

interface StringReversal{
	
	String reverse(String str) throws Exception;
	
}

public class Demo2 {

	public static void main(String[] args) {
		
		BlockLambdas lambda = (n) -> {
			if(n < 0) {
				throw new Exception("Negative Numbers dont have factorials");
			}
			int fact = 1;
			for(int i = 2 ; i<=n ; i++) {
				fact *= i;
			}
			return fact;
		};
		
		try {
			System.out.println("Factorial of 6 is "+lambda.factorial(6));
			
			System.out.println("Factorial of -2 is "+lambda.factorial(-2));
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Program execution continues....");
		
		StringReversal strobj = (str) ->{
			
			if(str == null || str.isEmpty()) {
				throw new Exception("Null String or Empty String");
			}
			
			String res = "";
			for(int i = str.length()-1 ; i >= 0; i--) {
				res += str.charAt(i);
			}
			return res;
			
		};
		
		try {
			System.out.println("Reverse of LAMBDA is "+strobj.reverse("LAMBDA"));
			System.out.println("Reverse of   is "+strobj.reverse(null));
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		
	}
}
