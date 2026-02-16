package assignment;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {

		
//		  Scanner input =new Scanner(System.in); 
//		  System.out.println("Enter a number ");
//		  int number =input.nextInt(); 
//		  int count=0;
//		  
//		  if(number==0) {
//		   count=1; 
//		   } 
//		   else 
//		   { 
//		   while(number !=0)
//		    { 
//		   number =number /10;
//		  count++; 
//		  }
//		   } 
//		   System.out.println("no of digits count: " + count);
		 
		
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		int num = sc.nextInt();
//		int count=0;
//		
//		if(num==0)
//		{
//			count=1;
//		}
//		else
//		{
//			while(num!=0)
//			{
//				num = num/10;
//				count++;
//			}
//		}
//		System.out.println(count);
		
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		int evencount=0;
		int oddcount=0;
		
		if(evencount==0)
		{
			nu
		}
		
	
		
		 /*Scanner input =new Scanner(System.in);
		 System.out.println("Enter number:");
		 int number=input.nextInt();
		 int evenCount=0;
		 int oddCount=0;
		 
		 if(number==0)
		 {
			 evenCount=1;
		 }
		 else {
			 while(number !=0)
			 {
				 int remainder =number % 10;
				 if(number%2==0) {
					 evenCount++;
				 }
				 else {
					 if(number %2!=0) {
						 oddCount++;
					 }
					
				 }
				 
				 number =number/10; 
			 }
			 System.out.println(evenCount);
			 
			 System.out.println(oddCount);
			 
		 }*/
		
		//reverse number
		
		/*Scanner input=new Scanner(System.in);
		System.out.println("Enter a number:");
		int number=input.nextInt();
		int reversedNumber=0;
		
		while(number !=0)
		{
			int remainder= number %10;
			reversedNumber=reversedNumber *10 + remainder;
			number =number/10;
		}
		System.out.println(reversedNumber);
		*/
		
		
		// Palindrome number
		
	/* 	Scanner input= new Scanner(System.in);
		System.out.println("Enter a number");
		int number=input.nextInt();
		int originalNumber=number;
		int reversedNumber=0;
		
		while(number!=0)
		{
			int remainder= originalNumber %10;
			reversedNumber= reversedNumber*10  + remainder;
			number=number/10;
		}
			if(originalNumber==reversedNumber)
			{
				System.out.println("palindrome Number is " + originalNumber);
			}
			else
			{
				System.out.println("Palindrome Number is "+ originalNumber);
			}
			*/
		
		   
		   
		/*Scanner input= new Scanner(System.in);
		int number=input.nextInt();
		int originalNumber=number;
		int reversedNumber=0;
	
		while(number!=0)
		{
			int remainder =originalNumber % 10;
			reversedNumber= reversedNumber *10 + remainder;
			number = number /10;
		}
			if(originalNumber ==reversedNumber )
			{
				System.out.println("Palindrome number is " + originalNumber);
			}
			else
			{
				System.out.println( originalNumber);
			}*/
		
			
		}
	

}
