package day13;

public class StaticDemo {

	static int a =10;
	int b=20;
	
	static void m1()
	{
		System.out.println("this is m1 method");
	}
	
	void m2()
	{
		System.out.println("this is m2 method ");
	}
	
	void m3()
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
	}
	
//	public static void main(String[] args) {
//	
//		System.out.println(a);
//		m1(); 
		
		//Cannot make a static reference to the non-static field b and method m2();
		
//		System.out.println(b);
//		m2();
	
//		StaticDemo sd= new StaticDemo();
//		System.out.println(sd.b);
//		sd.m2();
		
//		sd.m3();
		
//	} 

}
