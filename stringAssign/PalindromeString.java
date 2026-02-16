package stringAssign;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {

		Scanner input= new Scanner(System.in);
		System.out.println("Enter  String: ");
		String place= input.next();
		String original_str=place;
		String rev="";
		
		for(int i=place.length()-1;i>=0;i--)
		{
			rev= rev+place.charAt(i);
			
		}
		if(original_str.equals(rev))
		{
			System.out.println("Number is palindrome: "+rev);
		}
		else
		{
			System.out.println("Number is not a palindrome: "+rev);
		}
		
	}

}
