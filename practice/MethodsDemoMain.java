package practice;

public class MethodsDemoMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodsDemo md= new MethodsDemo();
		md.gr();
		
		//No return and with para
		md.m2("John");
		//with return and no para
	//	System.out.println(md.m3());
		String  s= md.m3();
		System.out.println(s);
		//4 with  para and with return
		System.out.println(md.m4("visakahapatanam"));
	}

}
