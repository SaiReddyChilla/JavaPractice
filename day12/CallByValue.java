package day12;

public class CallByValue {

	public static void main(String args[])
	{
		Test test= new Test();
		int number=100;
		System.out.println("Before calling method: "+number);
		test.m1(number);
		System.out.println("After calling method: " +number);
		
		int number2=20;
		System.out.println("Before calling methods "+number2);
		test.m2(number);
		System.out.println("After calling methods "+number2);
		
	} 
}
