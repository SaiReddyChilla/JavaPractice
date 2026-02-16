package day12;

public class CallByReference {

	public static void main(String[] args) {

		Test test= new Test();
		test.number=100;
		System.out.println("Before method value is: " +test.number);
		
		test.m2(test);
		System.out.println("After method value is : "+test.number);
		
		//Method3 :m3
		test.number2=200;
		System.out.println("Before method  value:"+test.number2);
		
		test.m3(test);
		System.out.println("After method  value "+test.number2);
		
		// method 4;
		 
		test.number3= 250;
		System.out.println("Method befor value "+ test.number3);
		
		test.m4(test);
		System.out.println("Method after value "+ test.number3);
		
		
	}

}
