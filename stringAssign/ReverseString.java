package stringAssign;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {

	// to reverse Number
/*		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number ");
		int number=sc.nextInt();
		int revNum=0;
		
		while(number!=0)
		{
			 int remainder=number %10;
			 revNum=revNum * 10 +remainder;
			 number=number/10;
		}
		System.out.println("Reverse Num is: "+revNum);
		*/
		
		
		//REFER 1st METHOD in INTERVIEW
		//METHOD 1;
		
		String name="java";
		String rev="";
		for(int i=name.length()-1;i>=0;i--)
		{
			rev=rev+name.charAt(i);
		}
		System.out.println("Reverse String :"+rev);
	
		
		
		//METHOD 2 - by converting string to char array
		
	/*	String wishes="HBD";
		String revs="";
		
		char b[]=wishes.toCharArray(); 		// this will convert string to character type array
		System.out.println(Arrays.toString(b)); 		//[H, B, D]
		
		for(int j=b.length-1;j>=0;j--)
		{
			revs=revs+b[j];
		}
		System.out.println(revs);
		*/
		
		
/*		String event="marriage";
		String rever="";
		
		char a[]=event.toCharArray(); 	// it will convert string to array
		System.out.println(Arrays.toString(a)); // here it give output in array: [m, a, r, r, i, a, g, e]
		
		for(int i=a.length-1;i>=0;i--)
		{
			rever= rever+a[i];
		}
		System.out.println(rever);		*/
		
		
		//METHOD 3: USING StrinBuffer
		
/*		StringBuffer s= new StringBuffer("welcome");
		
		System.out.println(s.reverse()); 		*/
		
		
		//METHOD 4: USING StringBuilder
		
		StringBuilder s= new StringBuilder("welcome");
		System.out.println(s.reverse());
		
		
		
		
		
		
		// reverse string using charArr
		
		String event="BDAY";
		String revs="";
		
		char a[]= event.toCharArray();
		System.out.println(Arrays.toString(a));
		
		for(int i=a.length-1;i>=0;i--)
		{
			revs= revs+a[i];
		}
		System.out.println(revs);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
