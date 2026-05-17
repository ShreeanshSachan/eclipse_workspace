package moulikaques;

//Singleton classes : 
//classes that can't be inherited
//only one object of these classes can be ever created
// the Constructor can't be invoked
//can use a helper method to call the object

final class Singleton{
	
	private static final Singleton ins = new Singleton();
	
	private Singleton() {}
	
	public static Singleton getInstance() {
		return ins;
	}
	
}

public class Que1 {

	public static void main(String[] args) {
	
		Singleton obj1 = Singleton.getInstance();
		Singleton obj2 = Singleton.getInstance();
		
		//because only one object can ever be created both obj1 and obj2 refer to ins 
		if(obj1 == obj2) {
			System.out.println("Both references point to the same Singleton object");
		}
		
	}
}
