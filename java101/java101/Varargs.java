package java101;

public class Varargs {
	
	static void test(int v[]) {
		System.out.println("No.of Arguments : "+v.length);
		for(int x : v) {
			System.out.println(x+" ");
		}
		System.out.println();
	}
	
	static void vartest(int ... v) {
		System.out.println("No.of Arguments : "+v.length);
		for(int x : v) {
			System.out.println(x+" ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int[] n1 = {1};
		int[] n2 = {1,2,3};
		int[] n3 = {};
		
		System.out.println("Using [] convention\n");
		
		test(n1);
		test(n2);
		test(n3);
		
		System.out.println("Using ... convention\n");
		
		vartest(n1);
		vartest(n2);
		vartest(n3);
		
	}
}
