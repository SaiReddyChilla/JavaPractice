package day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration
		ArrayList mylist=new ArrayList();
		//List mylist=new ArrayList();
		//ArrayList <String>mylist=new ArrayList<String>();
		
		//Adding data into arraylist
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		System.out.println(mylist.get(1));
		
					//Declaring 
					
					ArrayList list= new ArrayList();
					
					//adding value into arraylist
					list.add(200);
					list.add(5.5);
					list.add("Hello");
					list.add('B');
					list.add(true);
					list.add(null);
					list.add(null);
					list.add(200);
					list.add("Hello");
					
					//to print this arryList
					System.out.println("Printing data from arrayList "+list); 	//[200, 5.5, Hello, B, true, null, null, 200, Hello]
					
					//size of arrayList
					System.out.println("Size of the arrayList "+list.size());
					
					//Remove element from arraylist
					list.remove(5); // here 5 is index of element
					System.out.println("After removing "+list);  // [200, 5.5, Hello, B, true, null, 200, Hello]
					
					//Insert element in the arrayList
					
					list.add(5,"java");
					System.out.println("After insertion:"+list);
					
					//Modify element in the arraylist(Modify/ replace/change)
					list.set(6, "python");
					System.out.println("After replacing: "+list);
					
					//to access specify element 
					System.out.println(list.get(5));
					
					//Reading data from arraylist
					
					//using for loop
					
					for(int i=0;i<list.size();i++)
					{
						System.out.println(list.get(i));
					}
					
					//using for each loop
					
					for(Object x:list)
					{
						System.out.println(x);
					}
					
					//using Iterator loop
				Iterator<Object> io=list.iterator();
				
				while(io.hasNext())
				{
					System.out.println(io.next());
				}
				
				//Checkingt arrayList is empty or not
				System.out.println("Is arrayList Empty or not "+list.isEmpty()); 	//gives boolean expression
				
				//removes all element from arrylist
				
				ArrayList list2 = new ArrayList();
				list2.add(200);
				list2.add("java");
				list2.add(null);
				
				list.removeAll(list2);
				System.out.println(list);
				
				//To clear entire arrayList
				list.clear();
				System.out.println("Is arrayList Empty: " +list.isEmpty()); 	//true
					
		
		//Size of arraylist
		System.out.println("Size of an arraylist:"+mylist.size()); //8
		
		//Printing arraylist
		System.out.println("Printing data from arraylist:"+mylist); //[100, 10.5, welcome, A, true, 100, null, null]
		
		//Remove element from arraylist
		mylist.remove(5);  // here 5 is index of element
		System.out.println("After removing:"+mylist); //[100, 10.5, welcome, A, true, null, null]
		
		//Insert element in the arraylist
		mylist.add(2,"java");
		System.out.println("After insertion:"+ mylist); //[100, 10.5, java, welcome, A, true, null, null]
	
		//Modify element in the arraylist (modify/replace/change)
		mylist.set(2,"python");
		System.out.println("After replacing:"+ mylist); //[100, 10.5, python, welcome, A, true, null, null]
		
		//Access specific element from arraylist
		System.out.println(mylist.get(3));  // here 3 is index   //welcome
		
		//Reading all the elements from arraylist
		
		//using normal for loop
		/*for(int i=0;i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
			
		}
		*/
		
		//using for..each loop
		
		/*for(Object x:mylist)
		{
			System.out.println(x);
		}
		*/
		
		//using iterator
		/*Iterator <Object> it=mylist.iterator();
				
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		*/
		//Cheking arraylist is empty or not
		System.out.println("Is arraylist empty?"+ mylist.isEmpty());
		
		//remove all the elements from array list
		ArrayList mylist2=new ArrayList();
		mylist2.add(100);
		mylist2.add("welcome");
				
		mylist.removeAll(mylist2);
		System.out.println("After removing multiple elements:"+mylist);  //[10.5, python, A, true, null, null]
		
		//remove all the elemnts/clear
		mylist.clear();
		System.out.println("Is arraylist empty?"+ mylist.isEmpty());  //true
		
	
	}

}
