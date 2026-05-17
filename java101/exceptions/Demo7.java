package exceptions;

class Demo7 {

    static void checkAge(int age) {
        if (age < 18) {
        	//throw : 
        	//used to explicitly throw an exception
        	//allows to manually trigger an exception
        	//creates a new exception object and disrupts normal program flow
            throw new IllegalArgumentException("");
        }
        System.out.println("Eligible to vote");
    }

    public static void main(String[] args) {
        checkAge(15);
    }
}



//throw : u are sure that the error occurs
//throws : when u think it might happen

//msin() - > checkAgr() - > encounters an error -> it creates an object of IllegalArgumentException -> passing (Not eligible to vote) - > 
