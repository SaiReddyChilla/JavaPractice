package day6;

import java.util.Arrays;

/*
	1)  Declare an arrary
	2)  add value into array
	3)  Find size of an array
	4) read single value from an array
	5) read multiple values from an array
*/

public class SingleDimensionalArray {

	public static void main(String[] args) {
// 1) Declaring array
		
		// Approach 1	:	declaration + adding values
					
		
					/*	int a[]= new int[5];
						
						a[0]=10;
						a[1]=20;
						a[2]=30;
						a[3]=40;
						a[4]=50; */
		
		
		
		// Approach 2:  declaration + adding values into array
		
							
					//	int a[]= {10,20,30,40,50};
		
		
		
		
		// 3)  Find size of an array
	
		
					//	System.out.println(a.length);	// returns length(size) of an array 5
		
		
		//4) read single value from an array
		
		
					//System.out.println(a[2]);	//30
					//System.out.println(a[0]);	//10
				

		
		
		//	5) read entire values from an array
				
		
					//	System.out.println(Arrays.toString(a));		.//[10,20,30,40,50]
		// Arrays.toString(a)
		
		
		
		// For each loop or enhanced for loop
		/*  	-	 Cannot modify or remove elements during iteration.
				- 	Doesn't work well when needing an index position.
*/
		
							/*		for(int x:a)
									{
										System.out.println(x);
									}
	*/
		
		
		
		
/*		int a[]= new int[5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		
		int b[] ={10,20,30,40};
		
		// To find size of an array
		System.out.println(a.length);
		System.out.println(b.length);
		
		// to find special value in array
		System.out.println(a[2]+ " "+a[3]);
		
		//To print all the array values
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		
		for(int x:a)
		{
			System.out.println(x);
		}
		for(int y:b)
		{
			System.out.println(y);
		}
		
*/

	//	single dimension array
		
		int a[] = new int[5];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		//to find length
		System.out.println(a.length);
		//to read specify value
		System.out.println(a[2]);
		//to read entire data
		System.out.println(Arrays.toString(a));
		
		//enchance loop or for each loop
//		for(int x:a)
//		{
//			System.out.println(x);
//		}
//		//to find size of array
//		System.out.println(a.length);
//		
//		//to read specfic data
//		System.out.println(a[3]);
//		
//		//to read entire data
//		System.out.println(Arrays.toString(a));
		
	
		
		
	}

}
