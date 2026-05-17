package java101;

class Stack{
	int curr = -1;
	int[] arr = new int[10];
	
	Stack() {
		System.out.println("Stack Created");
	}
	
	void push(int x) {
		if(curr > 9) {
			System.out.println("Stack is full");
		}
		else {
			arr[++curr] = x;
		}
	}
	
	int pop() {
		if(curr < 0) {
			System.out.println("Stack Empty");
			return Integer.MIN_VALUE;
		}
		else {
			return arr[curr--];
		}
	}
}

public class StackEx{
	
	public static void main(String[] args) {
		Stack st1 = new Stack();
		System.out.println("Pushing elements in Stack : ");
		for(int i = 0 ; i<10 ; i++) {
			System.out.println("Pushing : "+i);
			st1.push(i);
		}
		System.out.println("Popping elements from Stack : ");
		for(int i = 0 ; i<10 ; i++) {
			System.out.println(st1.pop());
		}
		
	}
}
