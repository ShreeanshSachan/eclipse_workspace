//Throwing exceptions using lambda Function

package lambda;

@FunctionalInterface
interface SomeIF <T>{
	void func(T n);
}

class ValidationException extends RuntimeException{
	
	ValidationException(String message){
		super(message);
	}
	
}

class ValidationEngine {
	static <T> void process(T value ,  SomeIF<T> obj) {
		obj.func(value);
		System.out.println("Validation Successful : "+value);
		
	}
}
public class Demo3 {

	public static void main(String[] args) {
		
		SomeIF<Integer> intobj = (n) -> {
			
			if(n < 18) {
				throw new ValidationException("Age is less than 18");
			}
			
		};
		
		SomeIF<String> strobj = (email) -> {
			
			if(email == null || email.isEmpty()) {
				throw new ValidationException("Email field is empty");
			}
			else if(!email.contains("@")) {
				throw new ValidationException("Email has no @");
			}
			else if(!email.matches("^[a-z]*$")) {
				throw new ValidationException("Email should contain only lowercase characters");
			}
			
		};
		
		SomeIF<Double> doubleobj = (salary) -> {
			
			if(salary < 10000) {
				throw new ValidationException("Why you even working bro ?");
			}
			
		};
		
		try {
			
			ValidationEngine.process(22, intobj);
			ValidationEngine.process(14, intobj);
		}
		catch(ValidationException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			ValidationEngine.process("2026 me to duniya khatam hai", strobj);
			ValidationEngine.process("Shinzousasageyo123@gmail.com", strobj);
		}
		catch(ValidationException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			ValidationEngine.process(20000.0, doubleobj);
			ValidationEngine.process(5000.0, doubleobj);
		}
		catch(ValidationException e) {
			System.out.println(e.getMessage());
		}
		
	}
}
