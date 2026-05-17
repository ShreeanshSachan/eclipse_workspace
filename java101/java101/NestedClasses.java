package java101;

// Outer class
class Outer {
    int x = 100;
    void test() {

        // Creating an object of the Inner class
        // Inner class object is tied to the Outer class object
        Inner in = new Inner();
        // Calling method of Inner class
        in.display();
        // Printing message from Outer class method
        System.out.println("Hello from test()");
        // Printing value of x from Outer class
        System.out.println("Printing x from Outer : " + x);
    }
    // Inner class (nested class)
    // This class belongs to the Outer class
    class Inner {
    	int y = 10;
        // Method of the Inner class
        void display() {
            // Inner class can directly access variables of Outer class
            System.out.println("Display x : " + x);
            // Modifying the Outer class variable
            x += 10;
            // Printing updated value of x
            System.out.println("Display updated x : " + x);
        }
    }
    //the scope of y is within inner class and cannot be used by outer class
    void show_y() {
    	//System.out.println("Printing y : "+y);
    }
    
}

public class NestedClasses {
    public static void main(String[] args) {
        Outer out = new Outer();
        out.test();
    }
}

