package java101;

class Equality{
	int x;
	Equality(int x){
		this.x = x;
	}
	
	boolean equals(Equality o2) {
		if(this.x == o2.x) {
			return true;
		}
		else {
			return false;
		}
	}
}

public class ObjectAsParameters{
	
	public static void main(String[] args) {
		
		Equality o1 = new Equality(10);
		Equality o2 = new Equality(10);
		Equality o3 = new Equality(8);
		
		System.out.println("Is o1 == o2 ? " + o1.equals(o2));
		System.out.println("Is o2 == o3 ? " + o2.equals(o3));
		
	}
}