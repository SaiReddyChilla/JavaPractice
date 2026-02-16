package day11MethodConstructors;

public class StudentMain {

	public static void main(String[] args) {

//		Student std=new Student();
	// 1) assign data using object refernce
/*	std.sid=13;
		std.sname="dimple";
		std.grade='B';
		// printing the stuData() method
		std.stuData();
*/	
		//2) assign data with para
/*		std.setStuData(999,"ronoload",'E');
		std.stuData();
*/		
//		Student std=new Student(999,"ronoload",'E');
//		std.stuData();
		
	
		
		
	//	Student std = new Student();

		
//		std.sid=101;
//		std.sname="java";
//		std.grade='B';
//		std.stuData();
		
//		std.setStuData(102, "Ravi", 'C');
//		std.stuData();
	
		
		Student stu= new Student();
		
		stu.sid=102;
		stu.sname="Ganesh";
		stu.sgrade='B';
		
		stu.studata();
		
		stu.displayData(101,"Ramesh",'A');
		stu.studata();
		
		Student stud = new Student(105,"Suresh",'B');
		stud.studata();
		
		
		
		
		
		
		
		
		
		
	}

}
