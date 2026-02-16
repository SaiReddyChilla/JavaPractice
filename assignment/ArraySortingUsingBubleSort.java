package assignment;

import java.util.Arrays;

public class ArraySortingUsingBubleSort {

	public static void main(String[] args) {

		
		
		
		int a[]= {4,2,1,5,3};
		System.out.println("Array Before sorting "+ Arrays.toString(a));
		
		int n=a.length;
		
		for(int i=0; i<a.length-1;i++) 	//Number of passes
		{
			for(int j=0; j<a.length-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("Array after sorting is :" + (Arrays.toString(a)));
	}

}
