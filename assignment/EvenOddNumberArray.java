package assignment;

public class EvenOddNumberArray {

	public static void main(String[] args) {

		int arr[]= {1,2,3,4,5,6};
		
		
		for(int x:arr)
		{
			if(x %2==0)
			{
				System.out.println("Even number is :" + x);
			}
		}
		for(int x:arr)
		{
			if(x%2 !=0)
			{
				System.out.println("Odd number is :"+x);
			}
		}
		System.out.println();
	}

}
