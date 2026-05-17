package exceptions;

import java.io.FileInputStream;
import java.io.IOException;

class Demo5 {
    public static void main(String[] args) {

        try {
            FileInputStream fis = new FileInputStream("data.txt");
        }
        catch (IOException e) {
            System.out.println("File not found");
        }
    }
}


