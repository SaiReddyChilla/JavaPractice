package day12;

public class CallByRefernce2 {

	public static void main(String[] args) {

		Test2 test = new Test2();
		
		test.number =100;
		System.out.println("Before method "+test.number);
		
		test.m2(test);
		
		System.out.println("After method "+test.number);
		
	}

}
