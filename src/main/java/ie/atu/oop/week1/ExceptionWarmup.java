package ie.atu.oop.week1;

import java.util.Scanner;

public class ExceptionWarmup {
    public static  void main (String[] args){
        Scanner sca = new Scanner(System.in);
        boolean  valid = false;
        while (!valid) {
            System.out.print("Enter a page count: ");
            String text = sca.nextLine();
            try {
                int pageCount = Integer.parseInt(text);
                valid = true;
                System.out.println("Page count = " + pageCount);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
        System.out.println("Program continues.");
    }
}

