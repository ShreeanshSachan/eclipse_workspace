package java101;

class Animal{
	
	void sound() {
		System.out.println("Animal Sound");
	}
	
}

class Dog extends Animal{
	
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
	
	void fetch() {
		System.out.println("Dog fetches");
	}
	
}

public class upcasting {

	public static void main(String[] args) {
		
		//explicit casting is not required
		//converts a subclass reference into a superclass reference
		Animal a = new Dog();
		//overridden methods execute child version
		a.sound();
		//a.fetch();  only methods of the parent are applicable
		
		
	}
}
