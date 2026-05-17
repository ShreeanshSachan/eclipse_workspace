package java101;

class AA{
	void call() {
		System.out.println("Inside A's call method");
	}
}

class BB extends AA{
	void call() {
		System.out.println("Inside B's call method");
	}
}

class C extends BB{
	void call() {
		System.out.println("Inside C's call method");
	}
}

public class DynamicMethodDispatch {

	public static void main(String[] args) {
		AA a = new AA();
		BB b = new BB();
		C c = new C();
		
		AA r;
		
		r = a;
		r.call();
		
		r = b;
		r.call();
		
		r = c;
		r.call();
		
	}
}
