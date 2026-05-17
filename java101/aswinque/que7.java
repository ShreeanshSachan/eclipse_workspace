package aswinque;
import java.util.Scanner;

public class que7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = sc.nextLine();

        boolean[] seen = new boolean[256];
        boolean[] repeated = new boolean[256];

        System.out.print("Repeated characters: ");

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!seen[c]) {
                seen[c] = true;
            } 
            else if (!repeated[c]) {
                System.out.print(c);
                repeated[c] = true;
            }
        }

        sc.close();
    }
}
