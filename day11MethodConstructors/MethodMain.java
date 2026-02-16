package day11MethodConstructors;

public class MethodMain {

	public static void main(String[] args)
	{
/*		MethodsDemo md= new MethodsDemo();
		
		// 1) no para no return
		md.gr();		
		
		// 2.1) with return No para
		System.out.println(md.grs()); 
		
		//2.2)By creating variables we are printing o/p	WITH RETURN NO PARA'S
		String str= md.grs();
		System.out.println(str);
		
		// 3) WITH PARA 	 NO RETURN
			md.m3("John");
			
		// 4) WITH PARA WITH RETURN
				//CREATING VARIABLE TO RETURN VALUE
			String ln=md.m4("UK");
			System.out.println(ln);
			// 4.1) WITHOUT VARIABLE
			System.out.println(md.m4("UK"));
*/
		
		MethodsDemo md = new MethodsDemo();
		md.m1();
		md.m2("Sai");
		String greet= md.m3();
		System.out.println(greet);
		String location= md.m4("vizag");
		System.out.println(location);
		
	}
}
