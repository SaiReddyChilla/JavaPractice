package day11MethodConstructors;

public class Greeting {
	
	
	//No parameters AND No return type
	
	public void m1()
	{
		System.out.println("Hello...Sir");
	}
	
	//No parameters with return type
	
	public String m2()
	{
		return("How R U ");
	}

	//Parameters without return type
	
	public void m3(String name)
	{
		System.out.println("Hello "+name);
	}
	
	//parameters with return type
	
	public String m4(String location)
	{
		return("When do you come "+location);
	}
	
}
