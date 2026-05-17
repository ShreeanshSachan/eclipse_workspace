package lambda;

@FunctionalInterface
interface MyInterface{
	double func(); // abstract
	//could have multiple default and static methods in it.
}


//good for documentation
//also the compiler now check if the interface holds exactly one SAM
@FunctionalInterface
interface Block{
	int fact(int n) throws Exception;
}

interface stringIF{
	String apply(String s);  //SAM
	
	static String strfun(stringIF sf , String s) { // param : lambda expr , a string
		return sf.apply(s); // calling SAM using the interface reference.
	}
	
}
public class Presentation {

	//static method
	static String ToUpper(String s) {
		return s.toUpperCase();
	}
	
	public static void main(String[] args) {
		
		MyInterface ref =  () -> 123; // lambda expression

		System.out.println(ref.func());
		
		MyInterface ref1 = () -> Math.random()*100;
		
		System.out.println(ref1.func());
		
		Block o = (n) -> {
				if(n<0) {
					throw new Exception("Negative numbers dont have factorials");
				}
				int fact = 1;
				for(int i = 2 ; i<= n ; i++) {
					fact *= i;
				}
				return fact;
			};
		try {
			System.out.println(o.fact(-1)); // the control is given to the catch block
			System.out.println(o.fact(4));
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		String str = "qwerty";
		stringIF sf = (s) -> s.toUpperCase();
		stringIF refer;
		String out = stringIF.strfun(sf,str);
		
		System.out.println(out);
		
		//Method References 
		
		String outstr = stringIF.strfun(Presentation::ToUpper, str);
		
		System.out.println(outstr);
		
	}
}


//functional and lambda expressions ? 
//java-8 and functional programming : logic to an object

//functional interface : only one abstract method (Single Abstract Method aka SAM)


//lambda expression : single line le , block le

//single Line: (param) -> //the implementation.

//block : (param) -> { body of the implementation};

//method referneces : 3 types

//static method reference :  ClassNAame::functionName
//instance method reference: Object::functionName
//generic method reference ::ClassName<Type> :: FunctionName<T,R>;

//constructors as reference
//className::new
