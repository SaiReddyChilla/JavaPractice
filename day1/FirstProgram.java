package day1;

public class FirstProgram {

	public static void main(String[] args)
	{
		String s ="welcome";
		String s2= new String("Welcome");
		
		System.out.println(s.equalsIgnoreCase(s2));
		System.out.println(s.replace("welcome", "Hi"));
	}
}
