package day20;

import java.util.Map;
import java.util.Map.Entry;
import java.util.HashMap;
import java.util.Iterator;

public class HashMapDemo {

	public static void main(String[] args) {
		
		//declaraiton
		//HashMap hm=new HashMap();
		//Map hm=new HashMap();
			
/*		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		
		
		//Adding pairs
		hm.put(101,"John");
		hm.put(102,"Scott");
		hm.put(103,"Mary");
		hm.put(104,"Scott");
		hm.put(102,"David");
		
		System.out.println(hm);  //{101=John, 102=David, 103=Mary, 104=Scott}
		
		System.out.println("Size of hashmap:"+ hm.size());  //4
		
		
		//remove pair
		hm.remove(103); // 103 is key of the pair
		System.out.println("After removing pair:"+ hm);  //{101=John, 102=David, 104=Scott}
		
		//access value of the key
		System.out.println(hm.get(102));  // 102 is key  //David
		
		//get all the keys from hashmap
		System.out.println(hm.keySet());  //[101, 102, 104]
		System.out.println(hm.values()); //[John, David, Scott]
		System.out.println(hm.entrySet());  //[101=John, 102=David, 104=Scott]
		
		//Reading data from hashmap
		
		//Using for..each
		
		/*for(int k:hm.keySet())
		{
			System.out.println(k+"     "+hm.get(k));
		}
		*
		*/
		
		//Using Iterator
		
/*		Iterator<Entry<Integer, String>> it=hm.entrySet().iterator();
		
		while(it.hasNext())
		{
			Entry<Integer,String> entry=it.next();
			System.out.println(entry.getKey()+"     "+entry.getValue());
		}
		
		hm.clear();
		System.out.println(hm.isEmpty()); //true
*/		
	//	HashMap hm = new HashMap();
		
		HashMap<Integer,String> hm = new HashMap<Integer, String>();
		
		hm.put(101,"JOHN");
		hm.put(102, "Pawan");
		hm.put(103, "RAM");
		hm.put(104, "Ganesh");
		hm.put(105, "Suresh");
		
		//print the HashMap
		
		System.out.println("Printing the HashMap: "+ hm);
//		
//		//Find size of HashMap
//		System.out.println("Size of the HashMap "+ hm.size());
//		
//		//remove pair
//		
//		hm.remove(103);  // it remove entire key and value
//		System.out.println("After removing "+ hm);
//		
//		// access specify
//		System.out.println(hm.get(102 ));
//		
//		//get all the keys from HashMap
//		
//		System.out.println(hm.keySet());
//		System.out.println(hm.values());
//		System.out.println(hm.entrySet());
		
		//Reading data from HashMap
		
		//Using for EachLoop
		
//		for(int k:hm.keySet())
//		{
//			System.out.println(k+ " "+hm.get(k));
//		}

		//Using Iterator 
		
		Iterator<Entry<Integer, String>> it =hm.entrySet().iterator();
		while(it.hasNext())
		{
			Entry<Integer,String> entry = it.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
		
		System.out.println(hm.containsKey(102));
		
		System.out.println(hm.containsKey(101));
		
		System.out.println(hm.containsValue("Suresh"));
		
		System.out.println(hm.containsValue("vamsi"));
		
	}

}
