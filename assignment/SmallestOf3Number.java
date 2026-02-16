package assignment;

public class SmallestOf3Number {

	public static void main(String[] args) {

		int a=400, b=400, c=60;
		if(a<b && b<c)
		{
			System.out.println("a is the smallest number");
		}
		else if(b<a && b<c)
		{
			System.out.println("b is the smallest number");
		}
		else
		{
			System.out.println("c is the smallest number");
		}
	}

}
