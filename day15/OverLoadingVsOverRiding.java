package day15;

class ABC
{
	void m1(int a)
	{
		System.out.println(a);
	}
	void m2(int b)
	{
		System.out.println(b);
	}
	
}

class XYZ extends ABC
{
	void m1(int a)
	{
		System.out.println(a*a);	// overRiding method
	}
	void m2(int b)
	{
		System.out.println(b*b); 	//OverRiding Method
	}
	void m2(int a , int b)
	{
		System.out.println(a+b); 	//OverLoad Method
	}
}

public class OverLoadingVsOverRiding {

	public static void main(String[] args) {
		XYZ obj= new XYZ();
		obj.m1(20);
		obj.m2(30);
		obj.m2(40,60);
	}

}
