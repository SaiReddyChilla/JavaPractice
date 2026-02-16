package day3;

import java.util.Scanner;

public class TernaryOperator {

	public static void main(String[] args) {
		
		// var= exp ? result1 : result2;
		
		//Ex1
		
		//smallest of 2 numbers
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		
		 // int a=100, b=200;
		  
		  int res=(num1<=num2) ? num1:num2;
		  
		  System.out.println(res);
		 
		
		//Example2
		
//		
//		  int person_age=10;
//		  
//		  String res=((person_age) >=18? "Eligible": "Not eligible");
//		  
//		  System.out.println(res);
		 
		
		//Example 4
		
		
//		  int x=9;
//		  
//		  int res1=(x==1 ? 100:200);
//		  
//		  System.out.println(res1);
		 
		
//	int x=0;
//	int res =(x==1) ? 100:200;
//	System.out.println(res);
		  
		 
		  
		  
		
	}
}
