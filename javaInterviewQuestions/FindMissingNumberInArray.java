package javaInterviewQuestions;


// Arrays should  not have duplicate values
// Arrays No need to be sorted order
// Values should be in range


public class FindMissingNumberInArray {

	public static void main(String[] args) {

	int a[]= {1,2,3,5};
	
	
	//sum1=1+2+3+5=11;
	//sum2=1+2+3+4+5=15;
	//missingNum=sum2-sum1=15-11=4;
	
//	int sum1=0;
//		for(int i=0;i<a.length;i++)
//		{
//			sum1=sum1+a[i];
//		}
//		System.out.println("Sum of arrays: "+sum1);
//		
//		
//		int sum2=0;
//		for(int i=1;i<6;i++)
//		{
//			sum2=sum2+i;
//		}
//		System.out.println("Sum of range elements: "+sum2);
//		
//		System.out.println("Missing of element "+(sum2-sum1));
	
	
	
	int sum1=0;
	for(int i=0;i<a.length;i++)
	{
		sum1=sum1+a[i];
	}
	System.out.println("Sum of arrays "+sum1);
		
	int sum2=0;
	for(int i=1;i<6;i++)
	{
		sum2=sum2+i;
	}
	System.out.println("Sum2 is range of number "+sum2);
	System.out.println("Missing number are: " +(sum2-sum1));
	
	}

}
