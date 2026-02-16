package stringAssign;

public class CountCharacterOccurance {

	public static void main(String[] args) {

		String s="Java  programming  Java   oops";
		
		int totalcount=s.length(); // ex: total leng 5
		int totalCount_afterRemove=s.replace("a","").length();
		int count=totalcount - totalCount_afterRemove;
		System.out.println("CountCharacterOccurance "+count);
		
		
	}

}
