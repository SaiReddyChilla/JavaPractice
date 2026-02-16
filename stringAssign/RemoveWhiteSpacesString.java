package stringAssign;

public class RemoveWhiteSpacesString {

	public static void main(String[] args) {

		String course=" Java   programming   selenium  automation";
		System.out.println("Before removing whiteSpaces"+course);
		
		course.replaceAll("//s","");
		System.out.println("After removing whiteSpaces "+course);
	}

}
