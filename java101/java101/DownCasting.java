package java101;

class Animall{
	
	void sound() {
		System.out.println("Animal makes sound");
	}
	
}

class Cat extends Animall{
	
	@Override
	void sound() {
		System.out.println("Cat purrs");
	}
	
	void sleep() {
		System.out.println("Cat sleeps");
	}
}
public class DownCasting {

	public static void main(String[] args) {
		
		
		//converting a superclass reference into a subclass reference
		Animall a = new Cat();
		//needs explicit declaration
		Cat c = (Cat) a;
		c.sound();
		c.sleep();
		
		//gives error 
		
		Animall an = new Animall();
		/*
		Cat ca = (Cat) an;
		ca.sleep();
		*/
		
		//to ensure that the object references it's class properly we use instanceOf operator
		if (an instanceof Cat) {
			//an is not of class Cat
			//this block is never entered
            Cat ca = (Cat) an;   // safe downcasting
            ca.sleep();;
        }
	}
	
}
