package stringAssign;

public class RemoveJunk {

	public static void main(String[] args)
	{
		String s="@#%( Selenium&& testing!~23195";
		String s1="$*()*wel%COMe^-3-84~!";

		s=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);
		
		s1=s1.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s1);
	}
}
