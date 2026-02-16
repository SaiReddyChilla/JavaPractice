package assignment;

public class SumOfElementArray {

	public static void main(String[] args) {

		int arr[]= {1,2,3,4,5,6};
		int sum=0;
		
		for(int x:arr)
		{
			sum=sum+x;
		}
		System.out.println("The sum of array element is: " +sum);
	}

}
