//Single Line Lambdas

package lambda;

interface MyNum{
	double getValue();
}

interface NumericTest{
	boolean testNumber(int n);
}


public class Demo1 {

	public static void main(String[] args) {
		MyNum num;
		num = () -> 123.45;
		
		System.out.println("The return value of the lambda function is : "+num.getValue());
		
		num = () -> Math.random()*100;
		
		System.out.println("Randomized Number : "+num.getValue());
		System.out.println("Another randomized Number : "+num.getValue());
		
		//because the functional interface returns a double, there is a type mismatch
		//num = () -> "abc";

		//if the type is not explicitly stated, Java automatically infers the datatype
		NumericTest nt = (n) -> (n%2) == 0;
		
		System.out.println("Is 101 an even number : "+nt.testNumber(101));
		
		//type can be explicitly stated
		nt = (int n) -> n >= 0;
		
		System.out.println("number 101 is positive ? "+nt.testNumber(101));
	}
}
