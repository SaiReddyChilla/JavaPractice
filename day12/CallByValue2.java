package day12;

public class CallByValue2 {
	
	public static void main(String[] args) {

		Test2 test = new Test2();
		
		int number =100;
		
		System.out.println("Before call method"+number);
		
		test.m1(number);
		
		System.out.println("After call method "+number);
		
		
	
		
		
		
	}
	
	

}
