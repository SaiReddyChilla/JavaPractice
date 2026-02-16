package assignment;
import java.util.Arrays;
import java.util.Collections;

public class ArraySortUsingBuiltIn {

	public static void main(String[] args) {
		
		
		//Approach1:
		/*int a[]= {30,50,20,10,60};
	
		System.out.println("Before Arrays sorting" + Arrays.toString(a));
		Arrays.parallelSort(a);
		System.out.println("After sorting array "); */
		
		//Approach 2:
	/*	int a[]= {30,50,20,10,60};
		
		System.out.println("Before array sort "+ Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("After array sort "+Arrays.toString(a));
		*/
		
		//Approach 3
		// Reverse ording
	Integer a[]= {30,50,20,10,60};
		
		System.out.println("Before array sort "+ Arrays.toString(a));
		Arrays.sort(a,Collections.reverseOrder());
		System.out.println("After array sort "+Arrays.toString(a));
		
	}

}
