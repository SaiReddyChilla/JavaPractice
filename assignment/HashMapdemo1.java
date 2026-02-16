package assignment;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class HashMapdemo1 {

	public static void main(String[] args) {

		
		HashMap hm = new HashMap();
		
		hm.put(101, "John");
		hm.put(102, "Scott");
		//hm.put(102, "David");
		hm.put(103, "Mary");
		hm.put(104, "Scott");
		
		System.out.println(hm);	//{101=John, 102=Scott, 103=Mary, 104=Scott}
		
		System.out.println(hm.size());
		
		hm.remove(102);
		
		System.out.println("After removing pairs"+hm);
		
		System.out.println(hm.get(103));
		
	//to get values from map
		
		System.out.println(hm.keySet());  	// [101, 103, 104]

		System.out.println(hm.values());  //[John, Mary, Scott]

		System.out.println(hm.entrySet());  //[101=John, 103=Mary, 104=Scott]
	
		
		//using enhanced for loop
		
		for(Object mapValues:hm.keySet())
		{
			System.out.print(mapValues+" "+hm.get(mapValues));
		}
		
		Iterator<Entry>it= hm.entrySet().iterator();
		
		while(it.hasNext())
		{
			Entry entry = it.next();
			System.out.print(entry+);
		}
	}

}
