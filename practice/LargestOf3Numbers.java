package practice;

public class LargestOf3Numbers {

	public static void main(String[] args) {

		/*
		 * int a=10, b=109, c=30;
		 * 
		 * if(a>b && a>c) { System.out.println("the value a is largest number"); } else
		 * if(b>a && b>c) { System.out.println("the value b is largest number"); } else
		 * { System.out.println("c is the largest number"); }
		 */
		
		
		
		int a=10, b=200, c=30;
		if(a>b && b>c)
		{
			System.out.println("a is the largest number");
		}
		else if(b>a && b>c)
		{
			System.out.println("b is the largest number");
		}
		else {
			System.out.println("c is the largese number");
		}
		
		
		
	}

}
