package day18;

//Cat  ct =  (Cat)  an;
// A 		b		C 		d

//Rule 1: Conversion is valid or not

//A b=(C) d;
//For type casting satisify 3 Rules;
//	Rule 1: Conversion is valid or not
//		Rule 2: Assignment is valid or not	
//		Rule 3:
//The UnderLying object type of 'd' must be either same or child of 'c'

class Animal{}

class Dog extends Animal{}
class Cat extends Animal{}



public class TypingCastingObjects2 {

	public static void main(String[] args) {
		
//		Animal an= new Dog();
//		Dog dg=(Dog)an;
//		System.out.println(dg);
 
	//Rule 1: Conversion is valid or not
	// The Type of 'd' and 'c' must have some relationShip(either parent to child  or child to parent)
		
		//Animal an = new Dog();
		//Cat ct =(Cat)an;		// valid as per rule 1
		
		//Dog dg = new Dog();
		//Cat ct= (Cat) dg;		//Invalid as per Rule1
		
		
		//Rule 2: Assignment is valid or not			
		// 'C' must be either same (Cat) or child of 'A'(Animal)
		
	//	Ex : 1)	 	char x ='A'; 		// Invalid Assignment 
		//				int y =x;
		
	//		Animal an = new Dog();
	// 	(Cat) an; is an  object is stored in Cat ct Variable;
	//		Cat ct = (Cat) an;  		// Valid as per Rule2	
		
	//	Animal an = new Dog();
	//	Cat ct =(Dog) an; 			// Invalid as per Rule2
		
		
		
// Rule 3:
// The UnderLying object type of 'd' must be either same or child of 'c'
		
		
		Animal an = new Dog();
		// here UnderLying object type of 'd' is (an) but casting object is ((Cat)) 
		// both are different ERROR=(java.lang.ClassCastException)
		
		Cat ct =(Cat) an; 		//	Invalid as per Rule3
		
		//Rule 1 , Rule 2, Rule 3
//		Animal an = new Dog();
//		Dog dg = (Dog) an;			// Rule 1-yes, 	Rule 2- yes, Rule 3- yes
		
	}

}
