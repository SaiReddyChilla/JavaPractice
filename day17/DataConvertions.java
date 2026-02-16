package day17;

public class DataConvertions {

	public static void main(String[] args) {

		//Scenario 1: String --> int, double, boolean 
		
		//String  --> int
		//String s= "welcome"; 	// cannot convert to number because character we cannot convert
		
		String s1="10";
		String s2="20";
		
		int i1=Integer.parseInt(s1);
		int i2=Integer.parseInt(s2);
		System.out.println(i1);
		System.out.println(i2);
//		int sum = Integer.parseInt(s1) + Integer.parseInt(s2);
//		System.out.println(sum);
	
		
		// String --> double
		
	/*	String s1="10.5";
		String s2="5.15";
		
		double sum=Double.parseDouble(s1) + Double.parseDouble(s2);
		System.out.println(sum);
	*/	
		
		//String --> boolean value
		
/*		String s ="true";
		boolean b=Boolean.parseBoolean(s);
		System.out.println(b);
*/		
	//String --> char
		
	// 	String s="A"; 	// String to char not possible
		
		
		//Scenario 2: int , double, bool, char -----> String
	/*	
		int x=100;
		String s=String.valueOf(x);
		System.out.println(s);
		
		
		double d=25.5;
		String s1=String.valueOf(d);
		System.out.println(s1);
		
		boolean b= true;
		String s2=String.valueOf(b);
		System.out.println(s2);
		boolean bb= false;
		String b=String.value(bb);
		
		char ch='B';
		String s3= String.valueOf(ch);
		System.out.println(s3);
*/
		
		//Scenario 3:
		
		//int --->double
		
/*		int x=10;
		double d=x;
		System.out.println(d);	//10.0
*/	
		//double --> int
/*		double d=10.5;
		int x=(int)d;
		System.out.println(x); 		//10
*/	
		
		
	}

}
