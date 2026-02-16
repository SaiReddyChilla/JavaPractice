package javaInterviewQuestions;


//Factorial !5= 5*4*3*2*1 =120;


public class FactorialNumber {

	public static void main(String[] args) {

//		int num=5;
		
//		long factorial = 1;
//		
//		for(int i=1;i<=num;i++)
//		{
//			factorial = factorial * i;	// 1*1 (1*2) (2*3) (6*4) (24*5)
//		}
//		System.out.println(factorial);	//120
		
		
		int num=5;
		 
		long factorial =1;
		
		for(int i=num;i>=1;i--)
		{
			factorial = factorial * i;
		}
		System.out.println(factorial);
		
		

	}

}
