package assignment;

import java.util.Scanner;


  public class SumOfDigits {
  
  public static void main(String[] args) {
  
		/*
		 * Scanner input =new Scanner(System.in); System.out.println("Enter a number");
		 * int number =input.nextInt(); int sum=0;
		 * 
		 * // Special case for negative numbers if (number ==0) { sum=0; // Convert to
		 * positive manually }
		 * 
		 * // Calculate sum of digits using a loop while (number != 0) { int digit =
		 * number % 10; // Extract the last digit sum += digit; // Add the digit to the
		 * sum number = number / 10; // Remove the last digit }
		 * 
		 * System.out.println("The sum of digits is: " + sum);
		 */
  
		/*
		 * Scanner input =new Scanner(System.in); int number=input.nextInt(); int sum=0;
		 * 
		 * if(number==0) { sum=1;
		 * 
		 * }
		 * 
		 * while(number !=0) { int remainder = number % 10; sum +=remainder; number
		 * =number/10; }
		 * 
		 * System.out.println(sum);
		 */
	
	  Scanner input= new Scanner(System.in);
	  System.out.println("Enter number:");
	  int number =input.nextInt();
	  int sum=0;
	  
	  if( number==0)
	  {
		  sum=1;
	  }
		 while(number!=0)
		 {
			 int remainder = number % 10  ;
			 sum+=remainder;
			// sum++;
			 number =number /10;
		 }
		 System.out.println(sum);
	  }
		
  }
  
  
 
