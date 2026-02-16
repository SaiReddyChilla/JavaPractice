package practice;

public class AdditionsMain {

	static int a;
	static int b;
	public static void main(String args[])
	{
		AdditionDemo ad=	new AdditionDemo();
		ad.m1();
	int sum=	ad.m2();
	System.out.println(sum);
	ad.m3(20, 40);
	int sum4=ad.m4(12, 8);
	System.out.println(sum4);
	}
}
