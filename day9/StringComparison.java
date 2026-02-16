package day9;

public class StringComparison {

	public static void main(String[] args) {
		
		// case 1
		
/*		String s1="welcome";
		String s2="welcome";
		
		System.out.println(s1==s2); 	//true
		System.out.println(s1.equals(s2)); 	//true
*/
		
		//case 2:
//		String s1=new String("welcome");
//		String s2=new String("welcome");
//		System.out.println(s1==s2); 	//false 	//  == used for comparing objects(objects means s1,s2)
//		System.out.println(s1.equals(s2)); //true 	// true   // equals() used for comparing values
//

		// 
		
/*		String s1="abc";
		String  s2=new String("abc");
		
		System.out.println(s1==s2); 		//false
		System.out.println(s1.equals(s2)); 		//true
*/
		//case4:
		
	/*	String s1="abc";
		String s2=new String("abc");
		String s3=s2;
		
		System.out.println(s1==s2); 		//false
		System.out.println(s1.equals(s2));  	//true

		System.out.println(s2==s3); //here object are same
		System.out.println(s2.equals(s3)); 		// true here values of objects are same
*/		
		
		
		//case 1:
		
//		String s1="Sai";
//		String s2="Sai";
//		System.out.println(s1==s2);	//true
//		System.out.println(s1.equals(s2));	//true
		
		
		//case2:
//		String s1=new String("Vsp");
//		String s2= new String("Vsp");
//		System.out.println(s1==s2);		//false
//		System.out.println(s1.equals(s2));	//true
		
		//Case3:
//		String s1="NAD";
//		String s2=new String("NAD");
//		
//		System.out.println(s1==s2);				//false
//		System.out.println(s1.equals(s2));		//true
		
		
		//case4:
		
		String s1="AKP";
		String s2=new String("AKP");
		String s3=s2;
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		
		System.out.println(s2==s3);
		System.out.println(s2.equals(s3));
		
		
		
		
		
	}

}
