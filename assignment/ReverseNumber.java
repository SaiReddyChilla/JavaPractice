package assignment;

import java.util.Scanner;


public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();  // For example, 456.
        int reversedNumber = 0;

        while (number != 0) {
            // Peel off the last digit
            int lastDigit = number % 10;

            // Add it to the reversed number
            reversedNumber = reversedNumber * 10 + lastDigit;

            // Remove the last digit from the original number
            number = number / 10;
        }

        System.out.println("Reversed number: " + reversedNumber);  // Output will be 654!
        scanner.close();
    }
}