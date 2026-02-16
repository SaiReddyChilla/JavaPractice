 package day6;

import java.util.Arrays;

/*
1)  Declare an arrary
2)  add value into array
3)  Find size of an array
4) read single value from an array
5) read multiple values from an array
  
*/

public class TwoDimensionalArray {

	public static void main(String[] args) {

		//1)  Declare an arrary
		
		// Approach 1
/*		int a[] []= new int [3][2];
		
		//adding values
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		
		System.out.println(a[0][1]);	*/
		
		//Approach2: decalration+ adding values
		
	//	int a[][] = { {100,200}, {300,400},{500,600} };
		
		//3)  Find size of an array
		
		//System.out.println(a.length);	 			// returns number of row 3
		//System.out.println(a[0].length); 		// returns number of columns in specific row
		
		//4) read single value from an array
		//System.out.println(a[0][0]);  		//100
		
	//	5) read multiple values from an array
		
/*		for(int i=0; i<=a.length - 1; i++)
		{
			for(int j=0; j<=a[i].length - 1; j++)
			{
				System.out.print(a[i][j]+ " ");
			}
			System.out.println();
		}
		
		for(int i=0;i<=a.length-1;i++)
		{
		for(int j=0;j<=a.length-1;j++)
		{
		System.out.println(a[i][j]+" ");
		
		
		}
		}
	
	*/	
		
//		 user stories 
//		storie point 
//		field
//		
//		
		
/*		for(int arr[]: a)
		{
			for(int x:arr)
			{
				System.out.print(x +" ");
			}
			System.out.println();
		}
		
		
*/		
		//declare array value
		
 /*	int x[][] = new int[3][2];
		//adding values
		x[0][0] = 10;
		x[0][1]=20;
		
		x[1][0]=30;
		x[1][1]=40;
		
		x[2][0]=50;
		x[2][1]=60;
	*/	
		//System.out.println(Arrays.toString(x));
		// find size of an array
	//	    System.out.println(x.length); // return no of rows
	// 	System.out.println(x[0].length); // return no of row in specific column
	
/*		for (int i=0; i<=x.length-1; i++)
		{
			for(int j=0; j<=x[i].length-1;j++)
			{
				System.out.println(x[i][j]+ " ");
			}
			System.out.println();
		}
	*/
	//	int a[][]= { {10,20}, {30,40}, {50,60} };
		
	/*	for(int i=0; i<=a.length - 1;i++)
		{
			for(int j=0; j<=a[i].length - 1; j++)
			{
				System.out.print(a[i][j]+ " ");
				
			}
			System.out.println();
		}
//*/		
//		for(int arr[]:a)
//		{
//			for(int x:arr)
//			{
//				System.out.print(x +" ");
//			}
//			System.out.println();
//		}
//		
//		for(int i=0;i<=a.length-1;i++)
//		{
//			for(int j=0;j<=a[i].length-1;j++)
//			{
//				System.out.print(a[i][j] + " ");
//			}
//			System.out.println();
//		}
		
		
		
		int a[][]= new int [5][2];
		
		a[0][0]=5;
		a[0][1]=10;
		a[1][0]=15;
		a[1][1]=20;
		a[2][0]=25;
		a[2][1]=30;
		a[3][0]=35;
		a[3][1]=40;
		a[4][0]=45;
		a[4][1]=50;
		
		System.out.println(a.length);
		
		System.out.println(a[0].length);
		
		
//		for(int i=a.length-1;i>=0;i--)
//		{
//			for(int j=a[i].length-1;j>=0;j--)
//			{
//				System.out.print(a[i][j]+" ");
//			}
//			System.out.println();
//		}
//		
		
		
		
	}

}
