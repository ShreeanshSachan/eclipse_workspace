package java101;


//methods declared as static have several restrictions : 
//1. they can only directly call other static methods
//2. they can only directly access static methods
//3. they cannot refer to this or super in any way
public class Static {
	
	static int a = 4;
	static int b;
	
	static void meth(int x) {
		System.out.println("x : "+x);
		System.out.println("a : "+a);
		System.out.println("b : "+b);
	}
	
	//to initialize a static variable a static block can be declared
	static {
		System.out.println("Static block initialized.");
		b = a*4;
	}
	
	public static void main(String[] args) {
		meth(10);
	}
	
}
//as soon as Static class is loaded, all static statements are run. First, a is set to 3, then the static block executes, which prints a message
//and then initializes b to a*4. in main(), meth() is called passing 42 to x.
//finally, the three println() statements are executed
