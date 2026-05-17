package java101;

class Class1{
	int x1,x2;
	
	Class1(int a, int b){
		x1 = a;
		x2 = b;
	}
	//passing by reference
	void method(Class1 o) {
		o.x1 += 2;
		o.x2 -= 2;
	}
	//passing by value
	void method(int a , int b) {
		a+=2;
		b-=2;
	}
}

public class PassByReference {

	public static void main(String[] args) {
		int a = 10 , b = 10;
		Class1 o1 = new Class1(a,b);
		System.out.println("The values before passing by value : "+a+" "+b);
		o1.method(a,b);
		System.out.println("The values after passing by value : "+a+" "+b);
		System.out.println("The values before passing by reference : "+o1.x1+" "+o1.x2);
		o1.method(o1);
		System.out.println("The values after passing by reference : "+o1.x1+" "+o1.x2);
		
	}
}
