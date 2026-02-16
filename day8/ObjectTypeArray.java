package day8;

import java.util.Arrays;

public class ObjectTypeArray {

	public static void main(String[] args) {

//		Object a[]= new Object[5];
//		a[0]=100;
//		a[1]="welcome";
//		a[2]='A';
//		a[3]=true;
//		a[4]=10.5;
//		
//		//  System.out.println(Arrays.toString(a));
//		
//		for(Object value:a)
//		{
//			System.out.println(value);
//		}
		
		
		Object a[] = new Object[5];
		a[0] = 100;
		a[1] = 12.5;
		a[2] = "Sai";
		a[3]='B';
		a[4]=true;
		
		System.out.println(Arrays.toString(a));
		
		for(Object x:a)
		{
			System.out.print(x+" ");
		}
		
//		for(int i=0;i<=4;i++)
//		{
//			System.out.println(a[i]);
//		}
	}

}
