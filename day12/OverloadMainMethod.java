package day12;

public class OverloadMainMethod {

	public static void main(int a) 	//1
	{
		System.out.println(a);
	}
	
	public static void main(int a, int b) 		//2
	{
		System.out.println("sum"+a+b);
	
	}
	
	public static void main(String[] args)
	{
		OverloadMainMethod ov= new OverloadMainMethod();
		ov.main(20);
		ov.main(13,12);
	}
}
