package practice;

public class MethodsMain {

	public static void main(String[] args) {


		MethodsDemo2 md= new MethodsDemo2();
		
		// without return without para
		md.m1();
		
		// with return without para
		String sr=md.m2();
		System.out.println(sr);
				//		without varaible creation
				System.out.println(md.m2());
		
		// without return with para
		md.m3("lalitya");
		
		// with return with para
		String str2=md.m4("This is first bday");
		System.out.println(str2);
	}

}
