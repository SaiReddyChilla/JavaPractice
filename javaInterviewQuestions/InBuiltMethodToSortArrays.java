package javaInterviewQuestions;

import java.util.Arrays;
import java.util.Collections;

public class InBuiltMethodToSortArrays {

	public static void main(String[] args) {

//Approach 1:
//		
//		int a[]= {10,50,30,5,20};
//		
//		System.out.println("Before sorting array"+Arrays.toString(a));
//		
//		Arrays.parallelSort(a);
//		System.out.println("After sorting array"+Arrays.toString(a));
	
		
//Approach 2:	
		
		
//		int a[]= {10,50,30,5,20};
//		
//		System.out.println("Before sorting arrays: "+Arrays.toString(a));
//	
//		Arrays.sort(a);
//		
//		System.out.println("After sorting arrays: "+Arrays.toString(a));
		
		
		
//To sort reverse order
		
		Integer a[]= {10,50,30,5,20};
		
		System.out.println("Before sorting arrays: "+Arrays.toString(a));
		
		Arrays.sort(a,Collections.reverseOrder());
		System.out.println("Afer sorting arrays: "+Arrays.toString(a));
		
	}

}
