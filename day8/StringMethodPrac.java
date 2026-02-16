package day8;

import java.util.Arrays;

public class StringMethodPrac {

	public static void main(String[] args) {

		String s="welcome";
		//Ex4:
//				s="abc,123@xyz"; 		//ouput : abc  , 123,  xyz 
//				
//				String a1[]=s.split(","); 		// abc	,	123@xyz
//				System.out.println(a1[0]); 	//abc
//				System.out.println(a1[1]); 	//123@xyz
//				
//				String a2[]=a1[1].split("@");
//				System.out.println(a2[0]); 	//123
//				System.out.println(a2[1]); 	//xyz

////				//Approach 2 for example4
////				s="abc,123@xyz";
////				System.out.println(s.split(",")[0]);
////				System.out.println(s.split(",")[1].split("@")[0]);
////				System.out.println(s.split(",")[1].split("@")[1]);
//				

//				
////				s="abc,123@xyz";
////				
////				String firstString= s.split(",")[0];
////				String secondString = s.split(",")[1].split("@")[0];
////				String ThirdString =s.split(",")[1].split("@")[1];
////				
////				System.out.println(firstString);
////				System.out.println(secondString);
////				System.out.println(ThirdString);
//		//	
////				
//				
//				//Ex5: approach1
//				
////				s="abc 123 xyz";
////				
////				System.out.println(s.split(" ")[0]); 	//abc
////				System.out.println(s.split(" ")[1].split(" ")[0]);
////				System.out.println(s.split(" ")[2].split(" ")[0]);
//
////				s="abc 123 xyz";
////				System.out.println(s.split(" ")[0]);
////				System.out.println(s.split(" ")[1].split(" ")[0]);
////				System.out.println(s.split(" ")[2].split(" ")[0]);
//				
//				//Ex:5 Approach2
//				
////				s="abc 123 xyz";
////				String arr[]=s.split(" ");
////				System.out.println(Arrays.toString(arr));
//
////				s="abc 123 xyz";
////				String abb[] =s.split(" ");
////				System.out.println(Arrays.toString(abb));
//				
//				// *  %  ^  &  (  ) - 	you cannot use as delimeters
//			
//				
//				//Problem:  john kenedy
////				
////				String name="John Kenedy";
////				
////				//System.out.println(name.contains("john")); //false
////				
////				//System.out.println(name.toLowerCase().contains("john"));    //true
////				
////				System.out.println(name.replace('J', 'j').contains("john"));
////				
////				System.out.println(name);
////				
//
////				String name ="John Kenedy";
////				System.out.println(name.contains("john"));		//false
////				System.out.println(name.replace("John", "john").contains("john"));   //true
////				System.out.println(name.toLowerCase().contains("john"));	//true
		
		
	
//		s="abc,123@xyz";
		
//		String s1[]=s.split(",");	// abc  123@xyz
//		System.out.println(s1[0]);	//abc
//		System.out.println(s1[1]);	//123@xyz
//		
//		String s2[] =s1[1].split("@");	//123 xyz
//		System.out.println(s2[0]);		//123
//		System.out.println(s2[1]);		//xyz
		
		//approach 2:
		
//		System.out.println(s.split(",")[0]);
//		System.out.println(s.split(",")[1].split("@")[0]);
//		System.out.println(s.split(",")[1].split("@")[1]);
		
		
//		String firstSplit =s.split(",")[0];
//		String secondSplit = s.split(",")[1].split("@")[0];
//		String thirdSplit=s.split(",")[1].split("@")[1];
//		
//		System.out.println(firstSplit);
//		System.out.println(secondSplit);
//		System.out.println(thirdSplit);
		
		
		
		s="abc,123@xyz";
		
//		String a[] = s.split(",");
//		System.out.println(a[0]);
//		System.out.println(a[1]);
//		
//		String a1[]=a[1].split("@");
//		System.out.println(a1[0]);
//		System.out.println(a1[1]);
		
		System.out.println(s.split(",")[0]);
		System.out.println(s.split(",")[1]);
		System.out.println(s.split(",")[1].split("@")[0]);
		System.out.println(s.split(",")[1].split("@")[1]);
		
	
		
		
	}

}
