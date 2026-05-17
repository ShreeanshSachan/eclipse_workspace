package Strings;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Question5 {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee name");
        String name = sc.nextLine();

        if (!name.matches("[a-zA-Z]+")) {
            System.out.println("Invalid name");
            sc.close();
            return;
        }

        name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();

        System.out.println("Enter joining date");
        String dateInput = sc.nextLine();

        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate joiningDate;

        try {
            joiningDate = LocalDate.parse(dateInput, formatter);
        } 
        catch(DateTimeParseException e) {
            System.out.println("Invalid date format");
            sc.close();
            return;
        }

        LocalDate today = LocalDate.now();

        LocalDate anniversaryThisYear=joiningDate.withYear(today.getYear());

        if(today.equals(anniversaryThisYear)) {
            System.out.println("Happy Work Anniversary, " + name + "!");
            sc.close();
            return;
        }

        LocalDate nextAnniversary = anniversaryThisYear;
        if(today.isAfter(anniversaryThisYear)) {
            nextAnniversary = anniversaryThisYear.plusYears(1);
        }

        long daysRemaining = nextAnniversary.toEpochDay() - today.toEpochDay();

        System.out.println("Hello "+name+", your next work anniversary is in "+daysRemaining+" days.");
        sc.close();
	}
}
