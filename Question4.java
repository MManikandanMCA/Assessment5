package assessment5;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Question4 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your birthdate (yyyy-mm-dd): ");
        //get input
        String birthInput = scanner.nextLine();
        // Convert input string to LocalDate
        LocalDate birthDate = LocalDate.parse(birthInput);
        // Get today date
        LocalDate today = LocalDate.now();
        // Calculate the age
        Period age = Period.between(birthDate, today);
        // Print the age
        System.out.println("Your age is: " + age.getYears() + " years, " + age.getMonths() + " months, and " + age.getDays() + " days.");


	}

}
