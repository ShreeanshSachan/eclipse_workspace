package aswinque;

import java.util.Scanner;

public class que2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int curr_sum = arr[0];
        int min_sum = arr[0];
        for (int i = 1; i < n; i++) {
            curr_sum = Math.min(arr[i], curr_sum + arr[i]);
            min_sum = Math.min(min_sum, curr_sum);
        }
        System.out.println("The Smallest Sum of consecutive elements: " + min_sum);
        sc.close();
    }
}
