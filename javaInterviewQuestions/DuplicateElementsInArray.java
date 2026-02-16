package javaInterviewQuestions;

import java.util.HashSet;

public class DuplicateElementsInArray {

	public static void main(String[] args) {

	//	String a[]= {"java","c","C+","Python","java"};
		
//Approach 1:
		
//		boolean status =false;
//		for(int i=0;i<a.length;i++)
//		{
//			for(int j=i+1;j<a.length;j++)
//			{
//				if(a[i]==a[j])
//				{
//					System.out.println("Found Duplicate Elements: "+a[i]);
//				status =true;
//				}
//			}
//		}
//		if(status==false)
//		{
//			System.out.println("Duplicate Element is not found ");
//		}
		
		
		
//Approach 2: 		
		String arr[]= {"java","c","C+","Python","Sai"};
		
		HashSet<String> lang = new HashSet();
		
		boolean status =false;
		
		for(String l:arr)
		{
			if(lang.add(l)== false)
			{
				System.out.println("Found Duplicate element");
				status =true;
			}
		}
		if(status==false)
		{
			System.out.println("Duplicate element is not found");
		}
		

		
	}
		
	}


