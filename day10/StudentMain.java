package day10;

public class StudentMain {

	public static void main(String[] args)
	{
		//creating object with reference variable(std)
		
						Student std= new Student();
						
						std.rollno=125;
						std.name="subbu";
						std.grade='A';
						
						std.studentData();
	
		
	// creating object without refernce variable WE CANNOT GET O/P
		
		//new Student();
		
	//	new Student().rollno=113;
	// new Student().name="Sai";
	// new Student().grade='B';
	
		
		
		
		// PREDEFINE CLASS
		
				String s= new String("welcome");
				System.out.println(s);

	}
}
