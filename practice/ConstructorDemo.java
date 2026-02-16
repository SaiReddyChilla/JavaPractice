package practice;

public class ConstructorDemo {

	int x, y;
	
	ConstructorDemo()
	{
		 x=10;
		 y=20;
	}
	ConstructorDemo(int a, int b)
	{
		x=a;
		y=b;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
	public static void main(String args[])
	{
		ConstructorDemo cd= new ConstructorDemo();
		cd.sum();
		
		//calling parameterized constructor
		ConstructorDemo cnd =new ConstructorDemo(20,80);
		cd.sum();
	}
}
