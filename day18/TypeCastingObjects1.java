package day18;

class Parent
{
	String name="Sai";
	void m1()
	{
		System.out.println("This is m1 from Parent.....");
	}
}

class Child extends Parent
{
	int id=101;
	
	void m2()
	{
		System.out.println("This is m2 from Child..... ");
	}
}


public class TypeCastingObjects1 {

	public static void main(String[] args) {

/*		Child ch= new Child();
		System.out.println(ch.name);			//Parent
		ch.m1(); 		//Parent
		System.out.println(ch.id); 		//Child
		ch.m2();		//Child
*/
		
/*		Parent p = new Child(); 		//upcasting
		System.out.println(p.name); 	//Parent
		p.m1();
		
		System.out.println(p.id); 		// we cannot access
		p.m2();
	*/
		
		//DownCasting
		Parent p = new Parent();
		Child c= (Child)p;
		
		System.out.println(c.name);
		System.out.println(c.id);
		c.m1();
		c.m2();
	}

}
