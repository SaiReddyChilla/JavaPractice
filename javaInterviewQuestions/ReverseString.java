 package javaInterviewQuestions;

public class ReverseString {

	public static void main(String[] arg)
	{
		
		
//1. using String concatenation operator
		
//		String str = "sai";
//		String rev = "";
//		
//		int len= str.length();
//		
//		for(int i=len-1;i>=0;i--)
//		{
//			rev= rev+str.charAt(i);
//		}
//		System.out.println(rev);
		
		

//2. using character Array
//		String str = "sai";
//		char a[] = str.toCharArray();
//		int len = str.length();
//		String rev= "";
//		
//		for(int i=len-1;i>=0;i--)
//		{
//			rev= rev+a[i];
//		}
//		System.out.println("Reverse string is: "+rev);
		
	
		
//3.using StringBuffer class
		
		String str ="Sai";
		StringBuffer sb = new StringBuffer(str);
		System.out.println(sb.reverse());
		
		
	}
}
