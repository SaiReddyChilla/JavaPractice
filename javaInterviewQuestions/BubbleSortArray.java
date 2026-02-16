package javaInterviewQuestions;

import java.util.Arrays;

//array should not be in range of value

public class BubbleSortArray {

	public static void main(String[] args) {

		
		int a[]= {67,23,1,5,3};
		
		System.out.println("Array before sorting: "+Arrays.toString(a));
		
	//	int len=a.length;
		
		for(int i=0;i<a.length-1;i++)	//Number of passes
		{
			for(int j=0;j<a.length-1;j++)	//Iteration in each passes
			{
				if(a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		
		System.out.println("After sorting array: " +Arrays.toString(a));
		
		
	}

}
