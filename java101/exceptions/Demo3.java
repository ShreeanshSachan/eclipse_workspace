package exceptions;

class Demo3 {
    public static void main(String[] args) {

        try {
            int x = 10 / 0;
            System.out.println("Result: " + x);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error");
        }
        
        //executes even when : 
        //No exception is thrown
        //an exception is thrown and caught
        //an exception is throw but no caught
        //a return or break exists in try or catch, finally would still be executed
        finally {
            System.out.println("Finally block executed");
        }
        //it does not execute when :
        //jvm stops abnormally
        //an infinite loop occurs in try block
    }
}

//try block can have either finally or catch, finally does not necessarilt come after a catch block