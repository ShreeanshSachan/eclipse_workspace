package java101;

class A{
	int i,j;
	
	void print_i_j() {
		System.out.println("i : "+i+"\nj : "+j);
	}
}

class B extends A{
	int k;
	
	void print_k() {
		System.out.println("k : "+k);
	}
	
	void sum() {
		int sum = i+j+k;
		System.out.println("The sum of i,j,k is : "+sum);
	}
}
public class Inheritance101 {

	public static void main(String[] args) {
		A obj_a = new A();
		B obj_b = new B();
		
		obj_a.i = 10;
		obj_a.j = 20;
		obj_a.print_i_j();
		System.out.println();
		
		obj_b.i = 7;
		obj_b.j = 8;
		obj_b.k = 9;
		obj_b.print_i_j();
		obj_b.print_k();
		obj_b.sum();
		
	}
}
