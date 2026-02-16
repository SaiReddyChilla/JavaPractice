	package day8;

import java.util.Arrays;

public class StringMethod {

	public static void main(String[] args) {


		
//		String s1="welcome";
//		String s= new String("Thank you");
//		System.out.println(s1);
//		System.out.println(s);
//		
		//length() - returns length of the string
		
		String s="welcome";
		
		//int l= s.length();
		//System.out.println(l);
		
		System.out.println(s.length());
		
	
		
		
		//concat() - join string
		String s1="welcome";
		String s2="to java" ;
		String s3="programming";
		
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2));
		
		System.out.println(s1+s2+s3);
		System.out.println(s1.concat(s2).concat(s3));
		
		System.out.println("welcome" + "to java");
		System.out.println("welcome".concat("to java"));
		
		
		
		System.out.println(s1+s2+s3);
	
		
		
	
		//trim() - remove spaces right side and left side;
		
//		s="   welcome   ";
//		System.out.println("Before triming "+ s.length());
//		s1=s.trim();
//		System.out.println("After triming "+s1.length());
		s="  Hello  ";
		System.out.println("Before triming "+s.length());
		s1=s.trim();
		System.out.println("After triming "+s1.length());
		
		
		
		
		
		// charAt() - returns a character, based on index
		// index starts from 0
		
		s="welcome";
		
		System.out.println(s.charAt(3));  	//c
		System.out.println(s.charAt(5));	//m
		System.out.println(s.charAt(0));
		System.out.println(s.charAt(1));
		System.out.println(s.charAt(0));
		
		
		
		
		
		//contains() - returns  true/false
		// check a string is a part of the main string
		
		System.out.println(s.contains("wel")); 	//true
		System.out.println(s.contains("Come")); 	//false
		System.out.println(s.contains("come"));	//true
		System.out.println(s.contains("me"));// true
		
		System.out.println(s.contains("welcome")); 	//true
		
		
		
		
		
		
		//substring() - extract substring from the main string
		
		s="welcome";
		
		System.out.println(s.substring(2,5)); 	// lco
		System.out.println(s.substring(1,3)); //el
		System.out.println(s.substring(0,5));
		System.out.println(s.substring(0));
		
		
		
		
		
		
		
//		 equals(),  equalsIgnoreCase() - compare 2 string
//		 return true/false
//		equals compare two string but it  allow consider caseSensity
//		equalsIgnoreCase compare two String but it doesn't allows caseSensity
		
		s1="welcome";
		s2="Welcome";
		
		System.out.println(s1.equals(s2));	 	//true
		System.out.println(s1.equals("Weclome")); 		//false
		
		System.out.println(s1.equalsIgnoreCase("welcome")); 	//true
		
		
		
		
		
		//replace() - replace single character/sequence of characters(string) in a string
		s= "welcome to selenium java python python ";
		
		
		System.out.println(s.replace('e', 'x')); 	//wxlcomx to sxlxnium java python python 
		System.out.println(s.replace("python", "c#"));  	//welcome to selenium java c# c# 
		System.out.println(s.replace("python","Automation"));


	
		
		
		//toUpperCase()    toLowerCase() - converting case
		
		s="welcome";
		
		System.out.println(s.toUpperCase());  // WELCOME convert to upper case
		System.out.println(s.toLowerCase());//convert to lower case
	
		
		
		
		
		
		
		//split() - split/divide the string in to muliple parts based on delimeter.
		
		//Ex1
		s="abc@xyz";
		
		String a[]= s.split("@");
		System.out.println(a[0]); 		//abc
		System.out.println(a[1]);  		//xyz
		
		//Example1:
		String b ="sai@mnc";
		
		String x[]= b.split("@");
		System.out.println("split example1"+" "+x[0]);
		System.out.println("split example1"+" "+x[1]);
		
		//Example1:
		String c="Hybrid@work";
		
		String ca[]=c.split("@");
		System.out.println("array value"+ca[0]);
		System.out.println(ca[1]);
		//System.out.println(ca[2]);
		
		//Ex2
		s1="abc@gmail.com";
		String y[]=s1.split("@");
		System.out.println(y[0]);
		System.out.println(y[1]);
		
		//Ex2:
		String a1="cmr@klm.com";
		String ab[]=a1.split("@");
		System.out.println();
		
		//Example 2:
		String b1= "cec@gmail.com";
		String b2[]=b1.split("@");
		System.out.println(b2[0]);
		System.out.println(b2[1]);
		
		
		
		//Ex3 	-  replace()
//		String amount="$15,20,55";  	//output : 152055
//		
//		System.out.println(amount.replace("$","").replace(",", "").replace(",", "")); 	//152055
		
		//Example 3:
		String amount="$15,20,55";
		System.out.println(amount.replace("$", "").replace(",", ""));
		
		String name="Sai";
		
		System.out.println(s.replace("S", "B"));
		
//		
//		
		//Ex4:
		//s="abc,123@xyz"; 		//ouput : abc  , 123,  xyz 
		
	/*	String a1[]=s.split(","); 		// abc	,	123@xyz
		System.out.println(a1[0]); 	//abc
		//System.out.println(a1[1]); 	//123@xyz
		
		String a2[]=a1[1].split("@");
		System.out.println(a2[0]); 	//xyz
		System.out.println(a2[1]); 	//123
		*/
		
		s="abc,123@xyz";
		String a11[]=s.split(",");		//abc 		123@xyz
		System.out.println(a11[0]);	//abc
	//	System.out.println(a11[1]);		//123@xyz
		
		String a2[]= a11[1].split("@");
		System.out.println(a2[0]);
		System.out.println(a2[1]);
		
		//Approach 2 for example4
		s="abc,123@xyz";
		System.out.println(s.split(",")[0]);
		System.out.println(s.split(",")[1].split("@")[0]);
		System.out.println(s.split(",")[1].split("@")[1]);
		
		// Approach 2 for example 4:
		
		
		  s = "abc,123@xyz";
		  
		  System.out.println(s.split(",")[0]);
		  System.out.println(s.split(",")[1].split("@")[0]);
		  System.out.println(s.split(",")[1].split("@")[1]);
		 
		
//		s="abc,123@xyz";
//		
//		String firstString= s.split(",")[0];
//		String secondString = s.split(",")[1].split("@")[0];
//		String ThirdString =s.split(",")[1].split("@")[1];
//		
//		System.out.println(firstString);
//		System.out.println(secondString);
//		System.out.println(ThirdString);
//	
//		
		
		//Ex5: approach1
		
//		s="abc 123 xyz";
//		
//		System.out.println(s.split(" ")[0]); 	//abc
//		System.out.println(s.split(" ")[1].split(" ")[0]);
//		System.out.println(s.split(" ")[2].split(" ")[0]);

//		s="abc 123 xyz";
//		System.out.println(s.split(" ")[0]);
//		System.out.println(s.split(" ")[1].split(" ")[0]);
//		System.out.println(s.split(" ")[2].split(" ")[0]);
		
		//Ex:5 Approach2
		
//		s="abc 123 xyz";
//		String arr[]=s.split(" ");
//		System.out.println(Arrays.toString(arr));

//		s="abc 123 xyz";
//		String abb[] =s.split(" ");
//		System.out.println(Arrays.toString(abb));
//		
		// *  %  ^  &  (  ) - 	you cannot use as delimeters
	
		
		//Problem:  john kenedy
//		
//		String name="John Kenedy";
//		
//		//System.out.println(name.contains("john")); //false
//		
//		//System.out.println(name.toLowerCase().contains("john"));    //true
//		
//		System.out.println(name.replace('J', 'j').contains("john"));
//		
//		System.out.println(name);
//		

//		String name ="John Kenedy";
//		System.out.println(name.contains("john"));		//false
//		System.out.println(name.replace("John", "john").contains("john"));   //true
//		System.out.println(name.toLowerCase().contains("john"));	//true

		  Object arr[]= {10,20.5,'C',"Harish",true};
		  
		//  System.out.println(Arrays.toString(arr));
		  
//		  for(Object obj:arr)
//		  {
//			  System.out.print(obj+" ");
//		  }
		  for(int i=0;i<arr.length;i++)
		  {
			  System.out.print(arr[i]+" ");
		  }
		  
		  
		 
		  
		  
		  
		  
	}

}
