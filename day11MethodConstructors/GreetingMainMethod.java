package day11MethodConstructors;

public class GreetingMainMethod {

	public static void main(String[] args) {

		Greeting gr = new Greeting();
		
		gr.m1();
		
//		String s = gr.m2();
//		System.out.println(s);
		
		System.out.println(gr.m2());
		
		gr.m3("Ram");
		
		String s2= gr.m4("Vizag");
		System.out.println(s2);
						
	}

}
