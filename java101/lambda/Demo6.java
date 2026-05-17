// Passing Lambda Functions and Static Method Reference as Arguments

package lambda;

public class Demo6 {

    //Method that accepts a functional interface
    static String strfun(StringFunc sf, String s) {
        return sf.func(s);
    }

    //Static method to be used with method reference
    static String toUpperCaseStatic(String s) {
        return s.toUpperCase();
    }

    public static void main(String[] args) {

        String instr = "Plata o Plomo";
        String outstr;

        System.out.println("String before any operation : " + instr);

        //Lambda expression (single line)
        outstr = strfun((str) -> str.toUpperCase(), instr);
        System.out.println("String after lambda (uppercase) : " + outstr);

        //Static Method Reference
        //Equivalent to : (str) -> Demo6.toUpperCaseStatic(str)
        outstr = strfun(Demo6::toUpperCaseStatic, instr);
        System.out.println("String after static method reference : " + outstr);

    }
}
