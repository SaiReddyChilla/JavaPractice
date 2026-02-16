package day3;

import java.util.Scanner;


public class AssignementOperator {

	public static void main(String[] args) {
		
		//Assignment operators
		
		//ex1
//		
//		  int a=10; 
//		  a+=5; //a=a+5; 
//		  System.out.println(a);	// o/p:15
//		 
		
		//ex2
		
		
//		  int a=100; 
//		  a-=80; 	//a-=80; 
//		  System.out.println(a);
//		 
		
		//ex3
		/*
		 * int a=10; 
		 * a*=2; 
		 * System.out.println(a);
		 */
		
		//ex4;
		/*
		 * int a=10;
		 *  a/=2;
		 *   System.out.println(a);
		 */
		
		//ex5
//		int a=10;
//		a%=2;
//		System.out.println(a);
//		
		
		
//		
//		int x=25;
//		
//		x+=25;//+ operator
//		System.out.println(x);
//		
//		 x=50;
//		x-=25;// - operator
//		System.out.println(x);
//		
//		x=60;
//		x*=10; // mult operator
//		System.out.println(x);
//		
//		x=80;
//		x/=2;
//		System.out.println(x);
//		
//		x=90;
//		x%=3;
//		System.out.println(x);
//		
		
		// teranory operators
		
//		Scanner sc= new Scanner(System.in);
//		System.out.println("Enter age ");
//		int age=sc.nextInt();		//initailze
//		
//		String vote=(age>=18? "Eligiable": "Not eligiable");
//		
//		System.out.println(vote);
//		
		// Ternary operators
		
		int a=28;
		int b=30;
		int value= a>50? a:b;
		System.out.println(value);
		
		int amnt= 100;
		String dis= (amnt>=100)? "diseligible" : "NoDiscountEligible" ;
		
	}
	}


