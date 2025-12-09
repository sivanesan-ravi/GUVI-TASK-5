package solutions;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Solution4 {
    //Rajesh has been given a task to create an app which takes the user's birthdate as input  and  calculates their age , you have to help him to build  this  app   using  the java.time.LocalDate class.
    //Input : Enter your birthdate (yyyy-mm-dd):1990-05-15
    //Output : Your age is : 33 years, 4 months , and 13 days.

    public static void main(String[] args) {
        createTask();
    }

    //input - "Enter your birthdate (yyyy-mm-dd): "
    //output - 1990 - 05 -15
    public static void createTask() {
    }

    public class AgeCalculator {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter your birthdate (yyyy-mm-dd): ");
            String birthdateStr = scanner.next();

            try {
                LocalDate birthdate = LocalDate.parse(birthdateStr);
                LocalDate today = LocalDate.now();
                Period period = Period.between(birthdate, today);

                int years = period.getYears();
                int months = period.getMonths();
                int days = period.getDays();

                System.out.println("Your age is: " + years + " years, " + months + " months, and " + days + " days.");
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please enter the date in yyyy-mm-dd format.");
            }
        }
    }
}


