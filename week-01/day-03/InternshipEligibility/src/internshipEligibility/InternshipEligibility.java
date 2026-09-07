package internshipEligibility;

import java.util.Scanner;

public class InternshipEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("How old Are you: ");
           int age = scanner.nextInt();
           scanner.nextLine();

        System.out.println("Are you currently studying(if yes enter true and if not enter false): ");
           boolean currentlyStudying = scanner.nextBoolean();

        System.out.println("Do you know Java(if yes enter true and if not enter false): ");
           boolean knowsJava = scanner.nextBoolean();

        System.out.println("Are you available for Internship(if yes enter true and if not enter false): ");
           boolean availableForInternship = scanner.nextBoolean();

           boolean eligible = age >=18 && currentlyStudying && knowsJava && availableForInternship;

        System.out.println("are you Eligible: " + eligible);





    }
}
