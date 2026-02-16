package assignment;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		
		/* Scanner scanner = new Scanner(System.in);

	        // Input a number
	        System.out.print("Enter a number: ");
	        int number = scanner.nextInt();

	        int originalNumber = number; // Store the original number
	        int reversedNumber = 0;

	        // Reverse the number using a loop
	        while (number != 0) {
	            int digit = number % 10; // Extract the last digit
	            reversedNumber = reversedNumber * 10 + digit; // Build the reversed number
	            number /= 10; // Remove the last digit
	        }

	        // Check if the original number and reversed number are the same
	        if (originalNumber == reversedNumber) {
	            System.out.println(originalNumber + " is a palindrome number.");
	        } else {
	            System.out.println(originalNumber + " is not a palindrome number.");
	        }*/

		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a number ");
		int number =input.nextInt();
		int originalNumber=number;
		int reversedNumber=0;
		
		while(number!=0)
		{
			int remainder= number % 10;
			reversedNumber= reversedNumber * 10+ remainder;
			number =number /10;
		}
			if(originalNumber==reversedNumber)
			{
				System.out.println("Number is a palindrome " + originalNumber);
			}
			else
			{
				System.out.println("Number is not a palindrome " + originalNumber);
			}
			
		
		
	}

}
