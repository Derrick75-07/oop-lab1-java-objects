package ie.atu.oop.week1;

import java.util.Scanner;

public class ExceptionWarmup {
    public static  void main (String[] args){
        Scanner sca = new Scanner(System.in);
        boolean  valid = false;
        while (!valid) {
            System.out.println("Enter a number: ");
            String text = sca.nextLine();
            try {
                int pageCount = Integer.parseInt(text);
                valid = true;
                System.out.println("you entered " + text);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}

