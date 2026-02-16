package javaInterviewQuestions;

public class LargestOfThreeNumbers {

	public static void main(String[] args)
	{
		
//own logic		
//		int a=100,b=20,c=30;
//		
//		if(a>b && a>c)
//		{
//			System.out.println("a is the largest number"+a);
//		}
//		else if(b>a && b>c)
//		{
//			System.out.println("b is the largest number "+b);
//		}
//		else 
//		{
//			System.out.println("c is the largest numbre "+c);
//		}
		
		
		
//Ternary operators
		
		int a=10,b=200,c=30;
		
//		int largest =a>b?a:b;
//		//System.out.println(largest);
//		largest= c>largest?c:largest;
//		System.out.println(" the largest number"+largest);
		
		
		int largest =c>(a>b?a:b)?c:(a>b?a:b);
		System.out.println(largest);
		
		
	}
}
