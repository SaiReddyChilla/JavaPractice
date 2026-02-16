package day7;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {

/*		Scanner sc= new Scanner(System.in);
		System.out.println("Enter  number ");
		int number =sc.nextInt();
		int count=0;
		
		if(number ==0)
		{
			count=0;
		}
		else
		{
			while(number!=0)	//4567
			{
				number = number/10;
				count++;
			}
			System.out.println("No of digits count is "+ count);
		}
*/

		int number=12356;
		int count=0;
		while(number!=0)
		{
			number = number /10;
			count++;
		}
		System.out.println(count);
		
	}

}
