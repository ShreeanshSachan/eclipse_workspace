package exceptions;

@FunctionalInterface
interface ErrorHandler {
	//has only one method declaration
    void Error(String msg);
}

class Service {

    void meth(ErrorHandler obj) {
        try {
            int x = 10 / 0;
        }
        catch (Exception e) {
            obj.Error("Processing failed");
        }
    }
}

class Demo9 {
    public static void main(String[] args) {

        Service s = new Service();
        
        //lambda function
        ErrorHandler lambda = (msg) -> System.out.println(msg);
        s.meth(lambda);
    }
}

//lambda+exception handling
// Functiaonal interface : interface with one an only one method
//if a interface is a FI then u can use the lambda expression
//(msg) -> System.out.println(msg);
// on the left side : are the arguments which we pass
//on the right side : is the definition of that method
//one is the single way
//{ }-> enclose all the definition in a block


