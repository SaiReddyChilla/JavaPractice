package assignment;

public class FindMissingNumberInArray {

	public static void main(String[] args) {

		int a[]= {1,4,5,3};
		int sum1=0;
		int sum2=0;
		
		for(int i=0;i<a.length;i++)
		{
			sum1=sum1+a[i];
		}
		System.out.println("sum1 of elements is: " +sum1);
		
		for(int i=1;i<=5;i++)
		{
			sum2=sum2+i;
		}
		System.out.println("Sum2 of range of element is: "+sum2);
		
		System.out.println("Missing number is :" +(sum2-sum1));
	}

}
