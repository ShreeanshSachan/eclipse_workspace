package java101;

public class VarargAmbiguity {
	
	static void vartest(int ... v) {
		System.out.println("No.of Integer Arguments : "+v.length);
		for(int x : v) {
			System.out.println(x+" ");
		}
		System.out.println();
	}
	
	static void vartest(boolean ... v) {
		System.out.println("No.of Boolean Arguments : "+v.length);
		for(boolean x : v) {
			System.out.println(x+" ");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		vartest(1,2,3);
		vartest(true,false,true);
		vartest(); //Error : Ambiguity
		//because both bool and int versions can accept 0 parameters making it hard to decide which method is to be executed
	}
}
