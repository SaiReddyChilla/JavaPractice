package assignment;

public class FindLargestSmallestUsingArray {

	public static void main(String[] args) {

		//maximum nuber or largest number
	/*	int a[]= {10,20,10,50,30};
		int max=a[0];   //10
		
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>max) 	// max>a[i] Here max= 10 ; a[i] 10>10
			{
				max=a[i];
			}
		}
		System.out.println("Maximum number is "+ max);
	*/
		
		//Smallest Number;
		
		int a[]= {10,20,0,50,30};
		
		int min=a[0];
		
		for(int i=1;i<a.length;i++)
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println("Minimum number is " + min);
		
		//palindrome number
		int number=146;
		int org_num=number;
		int rev=0;
		while(number!=0)
		{
			rev=rev*10+number%10;
			number=number/10;
			
		}
		System.out.println(rev); //641
		if(org_num==rev)		//164==641   ,,, 16461==16461
		{
		System.out.println("Number is  palindrome"+org_num);
		}
		else 
		{
			System.out.println("Number is not palindorme"+org_num);
		}
	
		//Palindrome string 
		
		String name="MADAM";
		String org_name=name;
		String revstr="";
	for(int i=name.length()-1;i>=0;i--)
	{
		revstr=revstr+name.charAt(i);
			
		}
	if(org_name==revstr)
	{
		System.out.println("String is palindrome  "+org_name);
	}
	else
	{
		System.out.println("String is not palindrome  "+org_name);
	}
	
	}

}
