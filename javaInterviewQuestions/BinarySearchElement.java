package javaInterviewQuestions;

import java.util.Arrays;

//Element should be in sorted order
//if not in sorted order sorted it 

//case1: if key==mid no need to change anything
//case2: if key>mid =>L=mid+1;
//case3: if key<mid=>H=mid-1;

//Condition: lower value always greater than equal to higher value


public class BinarySearchElement {

	public static void main(String[] args) {
	
//Approach 1: logic		
//		int a[]= {10,20,30,40};
//		int key=20;
//		boolean flag=false;
//		
//		int l=0;
//		int h=a.length-1;
//		
//		while(l<=h)
//		{
//			int m=(l+h)/2;
//			
//			if(a[m]==key)
//			{
//				System.out.println("Element found at: "+a[m]);
//				flag=true;
//				break;
//				
//			}
//			if(a[m]<key)
//			{
//				l=m+1;
//			}
//			if(a[m]>key)
//			{
//				h=m-1;
//			}
//		}
//		
//		
//		if(flag==false)
//		{
//			System.out.println("Elements are not found");
//		}
	
		
		
//Approach2: using in built method => Arrays.binarySearch(();	
		
//Arrays should be in sorted 
//The output given in index number(in this 30 value, it provide that index no 2)
//suppose if the element not found in this array , it gives negative value		
		int a[]= {10,20,30,40};
		int key=30;
		System.out.println(Arrays.binarySearch(a, 30));
	
	
	
	
	}

}
