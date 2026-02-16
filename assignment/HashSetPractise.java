package assignment;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetPractise {

	public static void main(String[] args) {

		HashSet set = new HashSet();
		set.add(100);
		set.add(20.5);
		set.add("TestCases");
		set.add(null);
		set.add('B');
		set.add(true);
		set.add(100);
		set.add(null);
		
		System.out.println(set);
		System.out.println(set.size());
		System.out.println(set.remove(true));
		
		System.out.println(set);
		
		//converting into arrayList 
		ArrayList mylist = new ArrayList(set);
		System.out.println(mylist);
		System.out.println(mylist.get(3));
		
		for(Object setdemo:set)
		{
			System.out.print(setdemo+" ");
		}
		System.out.println();
		
		Iterator it = set.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
	}

}
