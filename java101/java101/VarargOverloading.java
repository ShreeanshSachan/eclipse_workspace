package java101;

public class VarargOverloading {

    static void add(int a, int b) {
        System.out.println("add(int, int) called");
        System.out.println("Sum = " + (a + b));
    }

    static void add(int... numbers) {
        System.out.println("add(int...) called");

        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }

        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args) {

        add(10, 20);           
        add(5, 10, 15);        
        add(100);              
        add(); 
    }
}


