package exceptions;

class Demo4 {
    public static void main(String[] args) {

        String s = null;

        try {
            System.out.println(s.length());
        }
        catch (NullPointerException e) {
            System.out.println("Null value encountered");
        }
    }
}

