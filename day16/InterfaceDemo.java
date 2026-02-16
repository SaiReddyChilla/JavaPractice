package day16;

interface Shape
{
	int length = 10;		//By default it takes final and static
	int width=20;	//final and static
	
	void circle(); // without body is called abstract method
	
/*	void square() 	// without mention any type of access modifier keyword it generate compiler error
	{
		
	}
	*/
	default void square()
	{
		System.out.println("this is default method...");
	}
	
	static void rectangle()
	{
		System.out.println("this is rectangle - static method...");
	}
	
	
}



public class InterfaceDemo implements Shape
{

//  In this abstract method we should specify the type of acces specifier in above INTERFACE , it take public access specifier default without mention the type

	/*	void circle() 		
	{
		System.out.println(" this is circle - abstract method... ");
	}
*/
	public void circle()
	{
		System.out.println(" this is circle - abstract method.. ");
	}
	
	void triangle()
	{
		System.out.println(" this is triangle - it is created in class");
	}
	
	
	public static void main (String args[])
	{
		
		//Scenario 1
/*	InterfaceDemo idobj= new InterfaceDemo();
		idobj.circle();	// abstract
		idobj.square(); 	// default
		
		Shape.rectangle(); //  static 
		
		System.out.println(Shape.length + Shape.width); 	//when we have static Variable or Methods in class or interface we can directly call by ClassName or InterfaceName
	//	System.out.println(idobj.length + idobj.width);  // this is not prefreable, when we access  static variable or method
		
		idobj.triangle();
		
*/

		// Scenario 2
		
		Shape sh= new InterfaceDemo();
		sh.circle();
		sh.square();
		//sh.rectangle(); 	// cannot access
		Shape.rectangle();
	//	sh.triangle(); 	// cannot access
		
	}
}
