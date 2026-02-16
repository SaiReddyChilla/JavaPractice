package day7;

import java.util.Arrays;

public class ArraySortingUsingBuble {

	public static void main(String[] args) {

		int a[]= {4,2,1,5,3};
		System.out.println("Before sorting arrays " +(Arrays.toString(a)));
		int n=a.length;
		for(int i=0;i<a.length-1;i++)
		{
			for(int j=0;j<a.length-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("Array sorting is " +(Arrays.toString(a)));
	}

}
