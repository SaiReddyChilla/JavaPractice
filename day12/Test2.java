package day12;


//passing copy of variable

public class Test2 {

	
int number;
	

//Call by value

	public void m1(int number)
	{
		number = number +10;
		System.out.println("Value of the number "+number);
		
		
	}
	
	//call By Refernce
	
	public void m2(Test2 t)
	
	{
		
		t.number =t.number + 10;
		System.out.println("The Value of m2 method"+ t.number);
		
	}
	

}
