package exceptions;

class Demo6 {

	//throws: declares that a method could throw a specific exception
	//indicates what exception could be thrown
	//responsibility is transfered to the caller
	//can represent multiple exceptions separated by a comma(,)
	
    static void divide(int a, int b) throws ArithmeticException {
        System.out.println(a / b);
    }

    public static void main(String[] args) {

    	//it returns back to the caller
        try {
            divide(10, 0);
        }
        catch (ArithmeticException e) {
            System.out.println("Handled in main");
        }
    }
}

//throw vs throws :
//throw : actively throws an exception (used in method body)
//throws : declares that a method might throw exceptions (used in method signatures)

//whenever you've got to catch an error occuring in some other method besides main() '


//main()-> try -> divide() (throws ArithmeticException)-> exectues divide -> encounters error -> returns back to the caller(in our case is the main method)
//control shifts to catch block to handle error.