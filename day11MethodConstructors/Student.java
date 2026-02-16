package day11MethodConstructors;

public class Student {

//	int sid;
//	String sname;
//	char grade;
//	
//	void stuData()		//Method without parameters
//	{
//		System.out.println(sid+" "+sname+" "+grade+" ");
//		
//	}
//	
//	void setStuData(int id, String name, char g)		//ParaMeters Method
//	{
//		 sid=id;
//		sname=name;
//		 grade=g;
//	}
	
//	Student(int id, String name , char g)		//parameter constructors
//	{
//	sid= id;
//	sname=name;
//	grade=g;
//	}
	
	
	
	int sid;
	String sname;
	char sgrade;
	
	//without parameters
	public void studata()
	{
		System.out.println(sid+" "+sname+" "+sgrade);
	}
	
	//withParameters
	public void displayData(int id, String name, char grade)
	{
		sid= id;
		sname= name;
		sgrade=grade;
	}
	Student()
	{
		
	}
	
	Student(int id, String name, char grade)
	{
		sid = id;
		sname=name;
		sgrade=grade; 
	}
	
	
	
	
	
	
	
	
}
