package day10;

public class Empolyee1 {

	int empid;
	String ename;
	String job;
	int salary;
	
	
	public void display()
	{
		System.out.println(empid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(salary);
	}
	
	
	
	
	public static void main(String[] args)
	{
		Empolyee1 emp1 =new Empolyee1();
		
		emp1.empid=2315936;
		emp1.ename="sai";
		emp1.job="QA";
		emp1.salary=19000;
		
		emp1.display();
		System.out.println();
		
		//
		Empolyee1 emp2= new Empolyee1();
		emp2.empid=231948;
		emp2.ename="Ganesh";
		emp2.job="Dev";
		emp2.salary=23000;
		 emp2.display();
		
		
	}
	
}
