package day14;

class ABC
{
	void words(String name)
	{
		System.out.println(name);
	}
}
class XYZ
{
	void sentences(String palaces)
	{
		System.out.println(palaces);
	}
}



public class MultipleInheritance {

	public static void main(String[] args) {

		ABC obj= new ABC();
		obj.words("apple");
		
		XYZ obj2= new XYZ();
		obj.sentences("sjkdjlasl");
		
	}

}
