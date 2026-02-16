package javaInterviewQuestions;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args)
	{
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter a String");
		
		String str = sc.next();
		String org_str= str;
		String rev="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		if(org_str==rev)
		{
			System.out.println(org_str+"String is palindrome ");
		}
		else
		{
			System.out.println(org_str+" String is not a palindrome ");
		}
	}
	
}
