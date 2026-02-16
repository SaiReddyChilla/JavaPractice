package practice;

import java.util.Arrays;

/*//length()
concat()
trim()
charAt()
contains()
replace()
equals()
equalsIgnoreCase()
substring()
toLowerCase()
toUpperCase()
split()*/

public class StringMethods {

	public static void main(String[] args) {
		
		String v=" vsp  ";
		String s=" skm ";
		String w="welcome";
		String s2="abc";
		
		//length()	to find length of the string
	/*		System.out.println(v.length());
		
		//concat()
		
		System.out.println(v.concat(s));
		
		System.out.println(v+s);
		
		System.out.println(v.concat(" skm "));
		
		System.out.println("vsp".concat("skm"));
		
		
		// trim()  it erase the space from right side and left side
		
		s=" welcome ";
		v=s.trim();
		System.out.println( v.length());
		
		//charAt() -- returns a character based on index value
		// index value starts from 0
		 v="vsp";
		
		System.out.println(v.charAt(0));	
		System.out.println(v.charAt(1));
		System.out.println(v.charAt(2));
		//System.out.println(v.charAt(3)); it gives error because here index value range is 2
		
		
		//contains()
		// it will check the string value is availble or not,  based on characters
		// it gives boolean expressions
		
		s="welcome";
		System.out.println(s.contains("come"));	//true
		System.out.println(s.contains("el"));
		
		//replace()
		// it replace the character or sequence of charcter(string)
		
		s="welcome to java, python";
		System.out.println(s.replace("python", "c#"));
		
		
		//equals  and equalsIgnoreCase compare two strings, both are equal or Not?
		// it returns boolean value --- true or false
		//	//equals compare two string but it  consider caseSensity
		//equalsIgonreCase  compare two string but it don't consider CASESENSISTY
		
		s="welcome";
		s2="Welcome";
		System.out.println(s.equals(s2));							//	FALSE								//equals compare two string but it wont consider caseSensity
		System.out.println(s.equalsIgnoreCase(s2));	//	TRUE				/					/equalsIgonreCase  compare two string but it don't consider CASESENSISTY
		System.out.println("welcome".equals("Welcome")); //FALSE
		System.out.println("welcome".equalsIgnoreCase("Welcome"));		//TRUE
		System.out.println("welcome".equals(s2)); 			//false
		System.out.println(s.equalsIgnoreCase("Welcome"));
		
		
		//substring() --extract substring from the main string
		
		s="welcome,world";
		//starting index:012345
		//ending index:12345
		System.out.println(s.substring(2,5));	//lco
		System.out.println(s.substring(8));	//world
		
		
		//toLowerCase -- it will return all the charcaters in string with LOWERCASE
		
		s="WELCOME";
		s2="HEllO";
		System.out.println(s.toLowerCase()); 		//welcome
		System.out.println(s2.toLowerCase()); 	//helllo
		
		
		//toUpperCase-- it will return all the characters in string with UPPERCASE
		
		s="welcome";
		s2="welCOME";
		System.out.println(s.toUpperCase());		//WELCOME
		System.out.println(s.toUpperCase());		//WELCOME
		
		
		
		//split() -- split is used to divide the string in two parts using delimeters
		
		//Ex1
		/*	s="abc@xyz";
			
			String a[]= s.split("@");
			System.out.println(a[0]); 		//abc
			System.out.println(a[1]);  		//xyz
			*/
			
		
		/*
		 * s="abc@xyz";
		 * 
		 * String a[]=s.split("c"); 
		 * System.out.println(a[0]); 
		 * System.out.println(a[1]);
		 */
		
		//Ex2
		/*s2="abc@gmail.com";
		
		String b1[]=s2.split("@");
		System.out.println(b1[0]);
		System.out.println(b1[1]);
		*/
		
		//ex3: replace()
	/*	
		String  amount="$15,20,55";
		System.out.println(amount.replace("$", "").replace(",", ""));
		*/
		
		//EX 4: 		Approach 1:
		//s="abc,123@xyz"; 		//ouput : abc  , 123,  xyz 
		
		/*	String a1[]=s.split(","); 		// abc	,	123@xyz
		System.out.println(a1[0]); 	//abc
		//System.out.println(a1[1]); 	//123@xyz
		
		String a2[]=a1[1].split("@");
		System.out.println(a2[0]); 	//xyz
		System.out.println(a2[1]); 	//123
		*/
		
		//Ex 5:
	/*	  s="abc,123@xyz";  		//ouput : abc , 123, xyz 
		  String c1[]=s.split(",");  		//abc,123@xyz 
		  System.out.println(c1[0]); 		//abc 
		  System.out.println(c1[1]);		//123@xyz
		  
		  String c2[]=c1[1].split("@"); 
		  System.out.println(c2[0]);
		  System.out.println(c2[1]);
		 
		//EX 6:
		s="sravan@gmaill.com"; 		//output:: 	sravan, gmail, com
		String d1[]=s.split("@");		//sravan, @gmail.com
		System.out.println(d1[0]);	//sravan
		System.out.println(d1[1]);		//@gmail.com
		
		String d2[]=d1[1].split("\\."); 		//
		System.out.println(d2[0]);
		System.out.println(d2[1]);
		*/
		
		//EXAMPLE 4: APPROACH 2
		
	/*	s="sravan@gmail.com";
		System.out.println(s.split("@")[0]);
		System.out.println(s.split("@")[1].split("\\.")[0]);
		System.out.println(s.split("@")[1].split("\\.")[1]);
		
		s="deepika@gmail.com";
		String firstString=s.split("@")[0];
		String secondString=s.split(firstString)[1].split("\\.")[0];
		String thirdString=s.split(firstString)[1].split("\\.")[1];
		
		System.out.println(firstString);
		System.out.println(secondString);
		System.out.println(thirdString);
		*/
		
		//EXAMPLE 7;  	APPROACH 1
		/*	s="abc 123 xyz";
			
			System.out.println(s.split(" ")[0]);
			System.out.println(s.split(" ")[1].split(" ")[0]);
			System.out.println(s.split(" ")[2].split(" ")[1]);
			*/
			
			/*
			 * System.out.println(s.split(" ")[0]); //abc
			 * System.out.println(s.split(" ")[1].split(" ")[0]);
			 * System.out.println(s.split(" ")[2].split(" ")[0]);
			 */
			
			//EXAMPLE 7;  	APPROACH 2
		// *  %  ^  &  (  ) - 	you cannot use as delimeters	
		
				s="abc 123 xyz";
				
				String arr[]=s.split(" ");
				System.out.println(Arrays.toString(arr));
				
			
				
				//Problem:  john kenedy 		// output will be:: John kenedy
				String name="john kenedy";
				System.out.println(name.replace("j", "J"));
				System.out.println(name.toUpperCase());
				System.out.println(name);
				
				
	}

}
