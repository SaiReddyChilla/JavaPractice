package javaInterviewQuestions;

import java.util.Random;
import java.util.UUID;

public class GenerateRandomNumbersAndString {

	public static void main(String[] args) {

//Approach1 - Random
		
	//	Random rand = new Random();
		
//		int rand_int = rand.nextInt(10);
//		
//		System.out.println(rand_int);
		
//		double rand_double = rand.nextDouble();
//		System.out.println(rand_double);
		

//Approach2 - Math  ==> by using Math class we can print only decimal numbers
		
//		System.out.println(Math.random());
		
		
		
	
		        String randomString = UUID.randomUUID().toString();
		        System.out.println("Random UUID String: " + randomString);
			
	}

}
