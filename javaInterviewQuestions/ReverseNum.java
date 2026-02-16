package javaInterviewQuestions;

import java.util.Scanner;

public class ReverseNum {

	public static void main(String[] args) {

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number:");
//		int num= sc.nextInt();
	
		
// 1. using Algorithm
		
//		int rev =0;
//		
//		while(num!=0)
//		{
//			rev= rev*10+num%10;
//			num=num/10;
//			
//		}
//		System.out.println("Reverse number is "+rev);
		
		//practise
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		
		int rev=0;
		 
		while(num!=0)
		{
			rev = rev*10+num%10;
			num = num/10;
		}
		
		
//2.using StringBuffer class
		
//		StringBuffer sb = new StringBuffer(String.valueOf(num));
//		StringBuffer rev = sb.reverse();
//		System.out.println("Reverse number is : "+rev);
		
//		StringBuffer sb = new StringBuffer();
//		sb.append(num);
//		StringBuffer rev = sb.reverse();
//		System.out.println("Reverser number is : "+rev);
		
		
		
//3.using StringBuilder class
		
		StringBuilder sbl = new StringBuilder();
		
		sbl.append(num);
		StringBuilder rev = sbl.reverse();
		System.out.println("Reverse number is: "+rev);
		
	}

}
