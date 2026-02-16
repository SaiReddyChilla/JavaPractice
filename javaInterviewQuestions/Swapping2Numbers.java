package javaInterviewQuestions;

public class Swapping2Numbers {

	public static void main(String[] args) {

		int a =10, b=20;
		
		System.out.println("Before swapping values are "+a+" "+b);
	
//Logic1 - Third Variable	
		
//		int t=a;
//		a=b;
//		b=t;
//		System.out.println("a vaue after swapping "+a);
//		System.out.println("b value after swapping "+b);
		
		
		
//Logic2 - use + & - without using third variable
		
//		a=a+b;
//		b=a-b;
//		a=a-b;
//		System.out.println("After swapping two numbers "+a+" after swaping b value is "+b);

		
//Logic3- use * & / without using third variable 
//here a & b values should not be Zero
		
//		a=a*b;
//		b=a/b;
//		a=a/b;
//		System.out.println("After swapping two numbers "+a+" after swaping b value is "+b);

		
//Logic4: single statement
		//a=10, b=20;
		
		b=a+b-(a=b);
		System.out.println("After swapping two numbers "+a+" after swaping b value is "+b);

		
	}

}
