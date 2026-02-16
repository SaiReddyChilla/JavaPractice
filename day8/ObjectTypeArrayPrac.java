package day8;

import java.util.Arrays;

public class ObjectTypeArrayPrac {

	public static void main(String[] args) {

		
		Object a[]= new Object[5];
		
		a[0] =100;
		a[1] =25.5;
		a[2] = "HelloWorld";
		a[3] ='B';
		a[4] = true;
		
		//System.out.println(Arrays.toString(a));
				
		for(Object value:a)
		{
			System.out.print(value+" ");
		}
		
		
	}

}
