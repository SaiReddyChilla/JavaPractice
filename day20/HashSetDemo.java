package day20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
//		//Declaration
//		
//		HashSet myset=new HashSet();
//		//Set myset=new HashSet();
//		//HashSet <String>myset=new HashSet<String>();
//		
//		//adding elements in to hashset
//		myset.add(100);
//		myset.add(10.5);
//		myset.add("welcome");
//		myset.add(true);
//		myset.add('A');
//		myset.add(100);
//		myset.add(null);
//		myset.add(null);
//		
//		//Printing hashset
//		System.out.println(myset); //[null, A, 100, 10.5, welcome, true]
//		
//		//Size of hashset
//		
//		System.out.println("Size of hashset:"+ myset.size());  //6
//		
//		
//		
//		//Removing element
//		myset.remove(10.5);   // 10.5 is value (not an index)
//		System.out.println("After removing:"+myset); //[null, A, 100, welcome, true]
//		
//		//Inserting element  - Not posssible
//		//Access specific element - Not possible
//		
//		//Convert HashSet-->ArrayList
//		ArrayList al=new ArrayList(myset);
//		System.out.println(al); //[null, A, 100, welcome, true]
//		System.out.println(al.get(2));
//		
//		
//		//Read all the elements using for..each
//		/*for(Object x:myset)
//		{
//			System.out.println(x);
//		}
//		*/
//		
//		// Using iterator
//		
//		Iterator <Object> it=myset.iterator();
//		
//		while(it.hasNext())
//		{
//			System.out.println(it.next());			
//		}
//		
//		//clearing all the elements in hashset
//		
//		myset.clear();
//		
//		System.out.println(myset.isEmpty()); //true
		
		
		//Declare 
		 HashSet myset = new HashSet();
		//Set myset = new HashSet();
//		HashSet<Object> objset= new HashSet<Object>();
//		HashSet<String> objset1 = new HashSet<String>();
		
		myset.add(100);
		myset.add(45.5);
		myset.add("Copilot");
		myset.add('B');
		myset.add(false);
		myset.add(100);
		myset.add(null);
		myset.add(null);

		//printing HashSet value
		System.out.println("Printing HashSet data: "+myset);
		
		//finding size of HashSet
		System.out.println("Size of Hashset data: "+ myset.size());
		
		//Removing element 
		myset.remove(100);
		System.out.println("After removing HashSet:"+myset);
		
		//Insertion is not possible 
		//Access specific is not possible
		
		//Reading all element using for each loop
		
		for(Object x:myset)
		{
			System.out.println(x);
		}
		
		//Reading all elements using Iteration 
		
		Iterator<Object> iobj= myset.iterator();
		
		while(iobj.hasNext())
		{
			System.out.println(iobj.next());
		}
		
		//Clearing all elements in HashSet
		myset.clear();
		System.out.println("Is HashSet empty "+myset.isEmpty());
	}

}
