//Variable Capturing

//the variable num need to be final or effectively final
//A variable is effectively final if:
//1.It is assigned only once
//2.Its value is never changed

package lambda;

interface IF{
	int func(int n);
}

public class Demo5 {

	public static void main(String[] args) {
		//local variable
		int num = 5;
		
		//referencing the interface
		IF temp = (n) -> {
			int v = num + n;
			return v;
		};
		
		//print it out
		 num = 10;
		 //the value is immutable now.
		System.out.println(temp.func(10));
		System.out.println(num);
	}
}


//it creates a refernce for the lambda expression using "invokeDynamic" and runtime linking

//it can only take the value of it and not change it.

//it capture the value of the variable not the reference

//local variables are stored in a stack, your lambda implementation happens in heap.
//if the value of the variable in stack changes, then there.

//forces us to declare the variable as final or effectively final.
//final : constant
//effectively final : 
//1.you can assign a value to the var only once.
//2.the value should not changed.

