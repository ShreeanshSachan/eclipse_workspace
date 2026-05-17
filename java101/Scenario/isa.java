package Scenario;

class Parent{
	static void inherit() {
		System.out.println("from Parent");
	}
}
public class isa extends Parent{
	public static void main(String[] args) {
		inherit();
	}

}
