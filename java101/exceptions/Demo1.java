package exceptions;

class Demo1 {
    public static void main(String[] args) {

        try {
        	int a = 10/0;
        }
        catch(Exception e) {
        	System.out.println("The program crashes");
        }
    }
}

//try : you can only have one try block for multip
//catch
//finally

//to handle an exception you need a try and a catch block
//in the try block u put the part of code which could an error