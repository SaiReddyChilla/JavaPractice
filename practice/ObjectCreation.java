package practice;

public class ObjectCreation {

	int sid;
	String sname;
	char grade;
	
	public void stud()
	{
		System.out.println(sid+" "+sname+" "+grade);
	}
	
	//assigning values using parameters
//	public void setStud(int id, String name, char g)
//	{
//		sid=id;
//		sname=name;
//		 grade= g;
//	}
	
	//using constructor we can assign values
	ObjectCreation(int id, String name, char g)
	{
		sid =id;
		sname=name;
		grade=g;
	}
	
	
	
	
}
