package Scenario;

interface Teaching{
	
	void Teach();
	
	default void role() {
		System.out.println("Role : Teaching");
	}
	
}

interface Evaluation{
	
	void evaulate();
	
	default void role() {
		System.out.println("Role : Evaulator");
	}
	
}

class Instructor implements Teaching , Evaluation{
	
	@Override
	public void Teach() {
		System.out.println("The Instructor teaches");
	}
	
	@Override
	public void evaulate() {
		System.out.println("The Instructor evaulates");
	}
	
	@Override
	public void role() {
		Teaching.super.role();
		Evaluation.super.role();
	}
	
}

public class OnlineEducationPlatform {

	public static void main(String[] args) {
		Instructor ins = new Instructor();
		ins.Teach();
		ins.evaulate();
		ins.role();
	}
}
