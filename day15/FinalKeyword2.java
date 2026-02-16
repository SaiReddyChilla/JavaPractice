package day15;

class Test1
{
 final void m1()
	{
		System.out.println("This is m1 from test1");
	}
}
class Test2 extends Test1
{
	void m1() 		// Incorrect . we cannot override final method
	{
		System.out.println("This is m1 from Test2 ");
	}
}

public class FinalKeyword2 {

	public static void main(String[] args) {

		FinalKeyword2 fkw= new FinalKeyword2();
		
		
		Test2 t = new Test2();
		t.m1();
		//t.m1(20);
	}

}
