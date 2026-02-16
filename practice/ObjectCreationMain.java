package practice;

public class ObjectCreationMain {

	public static void main(String[] args) {

	//	ObjectCreation obc= new ObjectCreation();
	//Using new object reference
		
//		obc.sid=101;
//		obc.sname="sai";
//		obc.grade='A';
		
	//	obc.stud();
		
	
		//Obje creation using parameters
		
//	obc.setStud(201, "Ramesh", 'e');
//	obc.stud();
		
		//using constructor we can call the values in class 
		
		ObjectCreation obc= new ObjectCreation(301,"Mahesh",'b');
		obc.stud();

	}

}
