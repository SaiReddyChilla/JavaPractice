package day12;

//public class Test {

//	int number;
//	int number2;
//int number3;
	
//	void m1(int number)
//	{
//		number =number +10;
//		System.out.println("value of the method: "+number);
//}	
//	
//	void m2(int number2)
//	{
//		number2=number2*2 ;
//		System.out.println(number2);
//	}
 
	
//	void m2(Test t)
//	{
//	t.number= t.number + 1;
//	System.out.println("Value of the method : "+ t.number);
//	}
//
//	void m3(Test t)
//	{
//		t.number2= number2+10;
//		System.out.println("Value of the method: "+t.number2);
//	}
//	
//	void m4(Test t)
//	{
//		t.number3= number3+20;
//		System.out.println("value of the method "+t.number3);
//	}
//	
//	
//	}
//
//}

public class Test
{
	int number;
	int number2;
	int number3;
	
	public static void m1(Test t)
	{
		t.number = t.number +5;
		System.out.println("Value of m1 method "+t.number);
	}
	
	public static void m2(Test t1)
	{
		t1.number2= t1.number2+9;
		System.out.println("The value of method "+t1.number2);
	}
	
	public static void main(String[] args)
	{
		Test test = new Test();
		test.number=10;
		System.out.println("Before calling the method "+test.number);
		test.m1(test);
		System.out.println("After calling the m1 method "+test.number);
		
		test.number2=20;
		System.out.println("Before calling the m2() method "+test.number2);
		test.m2(test);
		System.out.println("After calling the m2 method "+test.number2);
		
	}
}
