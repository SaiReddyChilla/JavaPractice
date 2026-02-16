package javaInterviewQuestions;

public class LinearSearchElement {

	public static void main(String[] args) {

		
		int a[]= {10,20,50,30,40};
		
		int search_ele=20;
		boolean flag=true;
		for(int i=0;i<a.length;i++)
		{
			if(search_ele==a[i])
			{
				System.out.println("Element found at index: "+i);
				flag=true;
				break;
			}
		}
		if(flag==false)
		{
			System.out.println("Element not found");
		}
		
		
	}

}
