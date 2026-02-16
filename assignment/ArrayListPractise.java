package assignment;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListPractise {

	public static void main(String[] args) {
		
		//creating arrayList 
		
		ArrayList mylist = new ArrayList();
		
		mylist.add(100);
		mylist.add(20.5);
		mylist.add(true);
		mylist.add('B');
		mylist.add("Student");
		mylist.add(true);
		mylist.add(null);
		mylist.add(null);
		
		System.out.println(mylist);
		
		System.out.println(mylist.get(3));
		
		System.out.println(mylist.size());
		
		System.out.println(mylist.set(0, "Kumar"));
		System.out.println(mylist.remove(0));
		System.out.println(mylist);
		System.out.println(mylist.size());
		mylist.clear();
		System.out.println(mylist.isEmpty()+"cleared");
		System.out.println(mylist);

//	//Reading data in arrayList
//		for(int i=0;i<mylist.size();i++)
//		{
//			System.out.print(mylist.get(i)+" ");
//		}
//		System.out.println();
//		//using forEachLoop
//		for(Object x:mylist)
//		{
//			System.out.print(x);
//		}
//		
//		System.out.println();
//		Iterator it=mylist.iterator();
//		
////		while(it.hasNext())
////		{
////			System.out.print(it.next());
////		}
//		
//		// to remove all elements in array
//		
//		ArrayList mylist2= new ArrayList();
//		mylist2.add(20.5);
//		mylist2.add(null);
//		
//		mylist.removeAll(mylist2);
//		System.out.println(mylist+"After clearing all values");
//		
//		
		
	}

}
