package practice;

class Parent
{
	double roi()
	{
		return 0;
	}
}
class Child1 extends Parent
{
	double roi()
{
	return 10.5;	
	}
}
class Child2 extends Child1
{
	double roi()
	{
		return 12.5;
	}
}

public class OverRidingDemo {

	public static void main(String[] args) {

		Child2 ch2= new Child2();
		System.out.println(ch2.roi());
		
	}

}
