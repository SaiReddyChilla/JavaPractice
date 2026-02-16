package day7;

import java.util.Scanner;

public class SearchingElementInArray1 {

	public static void main(String[] args) {

	/* 	int a[]= {10,20,30,40,50};
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number:");
		int search_num=sc.nextInt();
		boolean status = false;
		for(int i=0;i<=4;i++)
		{
			if(search_num==a[i])
			{
				System.out.println("Element found ");
				 status= true;
				break;
			}
			
		}
		if(status==false)
		{
			System.out.println("Element not found");
		}
		
//NOTE: if the element is found in starting Index, then it don't compare reset of index values.
 * 
 * Why we are writing Another if condition outside for-loop is because for loop compare all values preseneted in array,
 * if array value is not in that loop, then it check if condition[if(status==false)]		
		
		
	*/
		
//		int y[] = {9, 19,29,39};
//		Scanner sc= new Scanner(System.in);
//		int search_num= sc.nextInt();
//		boolean status =false;
//		
//		for(int i=0;i<=y.length-1;i++)
//		{
//			if(search_num==y[i])
//			{
//				System.out.println("Elements Found");
//				status=true;
//				break;
//			}
//		
//		}
//		if(status==false)
//		{
//			System.out.println("Elements Not Found");
//		}
//		
		
		
		
		
		
		
		
		
		int x[]= {10,12,14,26,18,20};
		 int searchNo=30;
		 boolean status=false;
		 
		 for(int i=0;i<=x.length-1;i++)
		 {
			 if(searchNo==x[i])
			 {
				 System.out.println("Element  Found");
				 status =true;
				 break;
			 }
			 
		 }
		if(status==false)
		{
			System.out.println("Element not found");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
