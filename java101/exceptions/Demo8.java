package exceptions;

//creates domain-specific exceptions classes to handle exceptions that aren't standard
//helps describe the problems
//to implement we extend Exception class, which takes one string input, which is the msg
class InvalidBalanceException extends Exception {

    InvalidBalanceException(String msg) {
        super(msg);
    }
}

class Demo8 {

	//unsure if the exception would occur
    static void withdraw(double balance, double amount) throws InvalidBalanceException {
        if (amount > balance) {
            throw new InvalidBalanceException("Insufficient balance");
        	//System.out.println("Insufficent Balance");
        }
        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args) {

        try {
            withdraw(5000, 8000);
        }
        catch(InvalidBalanceException e) {
        	//getMessage() is the method of Exception class, returns the msg string
            System.out.println(e.getMessage());
        }
    }
}


//custom exception : ectend the Exception class 
//Exception class :  it has a constructor -> which takes a single string 
// it also has a method called getMessage() :  this method is used to return the string which was passed earlier

//throw keyword and create a Custome Exception's Object passing the string

//main() - > try {} -> withdraw() -> this could potentiallly throw me an error 
//create the CustomException's Object passing the msg -> -> try {} - > error has occured -> call the catch to handle it
//to return the message we use the getMessage() method, returns the msg passed earlier -> ends there.