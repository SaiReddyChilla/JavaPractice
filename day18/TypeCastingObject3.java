package day18;

// A b=(C) d;
//For type casting satisify 3 Rules;
// 	Rule 1: Conversion is valid or not
//		Rule 2: Assignment is valid or not	
//		Rule 3:
//The UnderLying object type of 'd' must be either same or child of 'c'
		

public class TypeCastingObject3 {

	public static void main(String[] args) {

		//Ex1:
//		Object o = new String("welcome");
//		StringBuffer sb =(StringBuffer) o; 	//Rule 1- yes, Rule 2- yes, Rule 3- Failed
		
		//Ex2:
//		String s = new String("welcome");
//		StrinBuffer sb= (StringBuffer) s; 	//Rule 1 - Failed
		
		//Ex3:
//		Object o = new String("welcome");
//		StringBuffer s=(StringBuffer) o; // Rule 1-yes, Rule2- yes, Rule 3- failed
		
		//Ex4:
//		Object o = new String("welcome");
//		StringBuffer sb = (String) o; // Rule -yes , Rule 2- failed(because invalid assignment... String cannot assign into StringBuffer)
		
		//Ex 5:
//		String s = new String("welcome");
//		StringBuffer sb =(String) s; //Rule 1 - passed , Rule 2 - failed (invalid assignment because String variable cannot be assigned to StringBuffer)
		
		//Ex 6:
//		Object o = new String("welcome");
//		StringBuffer sb =(StringBuffer) o; 	//Rule 1- yes, Rule 2- yes, Rule 3- Failed

		//Ex7:
		Object o = new String("welcome");
		String s = (String) o;
		System.out.println(s);
		
	}

}
