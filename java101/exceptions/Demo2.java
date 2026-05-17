package exceptions;

class Demo2 {
    public static void main(String[] args) {

        try {
            int[] arr = new int[3];
            arr[5] = 10;
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }
        catch (Exception e) {
            System.out.println("Some error occurred");
        }
    }
}


//u can have multiple catch blocks
//how u write catch blocks depends on the severity of the exception 
//always write the special exceptions first 
//follow those by generic exceptions if needed

