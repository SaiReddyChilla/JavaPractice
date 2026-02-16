package day14;

class A
{
	int a;
	void display()
	{
		System.out.println(a);
	}
}
class B extends  A
{
	int b;
	void show()
	{
		System.out.println(b);
	}
}
class C extends B
{
	int c;
	void print()
	{
		System.out.println(c);
	}
}




public class InheritanceSIngleMultilevel {

	public static void main (String [] args)
	{
	/*	B objb= new B();
		objb.a=10;
		objb.b=20;
		objb.display();
		objb.show();
		*/
		
		 C objc= new C();
		 objc.a=10;
		 objc.b=20;
		 objc.c=30;
		 objc.show();
		 objc.display();
		 objc.print(); 
	}
	
	
	
}
