package assignment;

import java.util.Arrays;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class ArthimeticOperator 
{

	public static void main(String[] args) {

		
		//String --> int, double,boolean,char
		
				String num="123";
				String num1="146";
				int i1=Integer.parseInt(num);
				int i2=Integer.parseInt(num1);
				int sum=Integer.parseInt(num)+Integer.parseInt(num1);
				System.out.println(sum);
				
	//int,double ,boolean,char---> String
				
				int intValue=10;
				double doubleValue=25.50;
				boolean booleanValue=true;
				char charValue='B';
				
				String s1=String.valueOf(intValue);
				System.out.println(s1);
				String s2=String.valueOf(doubleValue);
				System.out.println(s2);
				String s3=String.valueOf(booleanValue);
				System.out.println(s3);
				String s4=String.valueOf(charValue);
				System.out.println(s4);
				
				
				
//		//
//		int a =20;
//		int b=30;
//		
//		//relational or comparsion operators
//		
//		System.out.println(a>b);	//false
//		System.out.println(a<b);	//true
//	System.out.println(a>=b);	//false
//	System.out.println(a<=b);	//true
//	System.out.println(a==b);	//false
//	System.out.println(a!=b);	//true
//	System.out.println(a);
	
	//
	
	// logical operators
	
//		
//		boolean b=true;
//		boolean c=false;
//		System.out.println(b&&c);
//		System.out.println(b||c);
//		System.out.println(!b);
//		System.out.println(!c);

		
		
		//INcremenet operators and decrement operators
//		int a =10;
//		int b=50;
//		
////		int res=a++;
////		System.out.println(res);
//		
//		int res =++a;
//		System.out.println(res);
//		
//		int sub=--b;
//		System.out.println(sub);
//		
//		int subs=b--;
//		System.out.println(subs);
		
		
		//assignment operators
		
//		int a =20;
//		a*=10;
//		System.out.println(a);
//		
//		int b=30;
//		b/=3;
//		System.out.println(b);
		
		
		//ternary operators
//		int a =209; 
//		int b=309;
//		
//		int largevalue=a>b?a:b;
//		System.out.println(largevalue);
//		int smallvalue =a<b?a:b;
//		System.out.println(smallvalue);
		
		
//		int age=10;
//		String vote=age>18?"Eligiable":"Not eligiable";
//		System.out.println(vote);
		
		
//		int day=90;
//		switch(day)
//		{
//		case 1:
//			System.out.println("Monday");
//			break;
//		case 2:
//			System.out.println("Tuesday");
//			break;
//		case 3:
//			System.out.println("Wednesday");
//			break;
//		case 4:
//			System.out.println("Thursday");
//			break;
//		case 5:
//			System.out.println("Friday");
//			break;
//		case 6:
//			System.out.println("Saturday");
//			break;
//		case 7:
//			System.out.println("Sunday");
//			default:
//				System.out.println("Invalid WeekDay");
//		
//		}
		
		
		
	//while loop
		///1,2,3
//		int num=1;
//		while(num<=10)
//		{
//			System.out.println(num);
//			num++;
//		}
		
	//print hello 10 times
		
//		int i=1;
//		while(i<=10)
//		{
//			System.out.println("Hello");
//			i++;
//		}
		
		//print even and odd numbers
//		int i=1;
//		while(i<=10)
//		{
//			if(i%2==0)
//			{
//				System.out.println(i);
//			}
//			i++;
//		}
		
		//method 2
		
//		int i=2;
//		while(i<=10)
//		{
//			System.out.println(i);
//		i+=2;
//		}
		
		
		//print odd number
		
//		int i=1;
//		while(i<=10)
//		{
//			if(i%2!=0)
//			{
//				System.out.println(i);
//			}
//			i++;
//		}
		
//		int i=1;
//		while(i<=10)
//		{
//			System.out.println(i);
//			i+=2;
//		}
//		
		
		//print number 10,9,8,,,,,2,1
		
//		int i=10;
//		while(i>=1)
//		{
//			System.out.println(i);
//			i--;
//		}
		
		
//		for(int i=1;i<=10;i++)
//		{
//			if(i==5)
//			{
//				break;
//			}
//			System.out.println(i);
//		}
		
		
//		for(int i=1;i<=10;i++)
//		{
//			if(i==5)
//			{
//				continue;
//			}
//			System.out.println(i);
//		}
		
		
//		for(int i=0;i<=10;i++)
//		{
//			if(i==5 || i==7 || i==9)
//			{
//				continue;
//			}
//			System.out.println(i);
//		}
		
		
//		int a[] = new int[5];
//		
//		a[0]=10;
//		a[1]=15;
//		a[2]=20;
//		a[3]=25;
//		a[4]=30;
		
//		int a[]= {10,20,30,40,50};
		
		
//		System.out.println(a.length);
//		System.out.println(a[0]);
//		System.out.println(a[4]);
		
		//read entire values from array
		
	//	System.out.println(Arrays.toString(a));
		
//		for(int i=0;i<5;i++)
//		{
//			System.out.println(a[i]);
//		}
		
		//for each loop
//		for(int x:a)
//		{
//			System.out.println("for each loop");
//			System.out.println(x);
//		}
		
//		int a[][] = new int [4][2];
//		
//		a[0][0]=10;
//		a[0][1]=15;
//		a[1][0]=20;
//		a[1][1]=25;
//		a[2][0]=30;
//		a[2][1]=35;
//		a[3][0]=40;
//		a[3][1]=45;
		
//		System.out.println(a.length);
//		System.out.println(a[0].length);
//		System.out.println(a[1][1]);
		
//		for(int i=0;i<a.length;i++)
//		{
//			for(int j=0;j<a[i].length;j++)
//			{
//				System.out.print(a[i][j]+" ");
//			}
//			System.out.println();
//		}
		
//		
//		for(int i = 0; i < a.length; i++) {
//		    for(int j = 0; j < a[i].length; j++) {
//		        System.out.print(a[i][j] + " ");
//		    }
//		    System.out.println();  // Move to next line after each row
//		}
		
	//	int a[][] = {{10,15},{20,25},{30,35},{40,45}};
		
//		for(int i=0;i<a.length;i++)
//		{
//			for(int j=0;j<a[i].length;j++)
//			{
//				System.out.println(a[i][j]+" ");
//			}
//
//		}
		
//		for(int arr[]:a)
//		{
//			for(int x:arr)
//			{
//				System.out.print(x+" ");
//			}
//			System.out.println();
//		}
		
		
//		String s ="Welcome to JAVA";
//		String s2="With automation Testing";
//		s2="welcome to JAVA";
		//System.out.println(s.contains("Wel"));
		
		//System.out.println(s.substring(2,4));
		
//		System.out.println(s.equals(s2));
//		System.out.println(s.equalsIgnoreCase(s2));
//		
//		System.out.println(s.replace("w","W"));
//		
//		System.out.println(s.toUpperCase());
//		System.out.println(s.toLowerCase());

		
//		s="abc,123@xyz";
		
		
//		String a[]=s.split(",");
//		System.out.println(a[0]);	//abc
//		System.out.println(a[1]);	//123@xyz
//		String a2[]=a[1].split("@");	
//		System.out.println(a2[0]);
//		System.out.println(a2[1]);
		
//		System.out.println(s.split(",")[0]);
//		System.out.println(s.split(",")[1].split("@")[0]);
//		System.out.println(s.split("")[1].split("@")[1]);
		
		
		//problem: john
		
//		String name ="JOHN";
//		
//		System.out.println(name.contains("john"));	//false
//		System.out.println(name.toLowerCase().contains("john"));//true
//		
//		System.out.println(name.replace("J", "j").replace("O", "o").replace("H", "h").replace("N","n").contains("john"));

		
//		String name="PawanKalayan";
//		String rev=" ";
//		for(int i=name.length()-1;i>=0;i--)
//		{
//			rev=rev+name.charAt(i);
//		}
//		System.out.println(rev);
		
//	int i=name.length()-1;
//	while(i>=0)
//	{
//		rev=rev+name.charAt(i);
//		i--;
//	}System.out.println(rev);
		
//		String place="VSP";
//		String r="";
//		char c[] = place.toCharArray();
//		for(int i=c.length-1;i>=0;i--)
//		{
//			r=r+c[i];
//		}
//		System.out.println(r);
		
		
		//using while loop
//		 String place="vsp";
//		 String r="";
//		 int i=place.length()-1;
//		 while(i>=0)
//		 {
//			    
//		 }
		
		
//		String s="welcome";
//		s.concat("to java");
//		System.out.println(s);
		
		
//		StringBuffer sb = new StringBuffer("Welcome");
//		sb.append("to python");
//		System.out.println(sb);
		
//		StringBuilder sbl= new StringBuilder("Hlo");
//		sbl.append("Pavan");
//		System.out.println(sbl);
		
//methods concept
		//		AthimeticOperator ao= new AthimeticOperator();
		//		 ao.m1();
		//		 ao.m2("Rishi");
		//			String location=ao.m3();
		//			System.out.println(location);
		//			String jobTitle = ao.m4("HYD");
		//			System.out.println(jobTitle);
		
//Call by value		
//		ArthimeticOperator ao = new ArthimeticOperator();
//		 int number = 100;
//		 System.out.println("Before method calling "+number);
//		 
//		 ao.m1(number);
//		 System.out.println("After calling method "+number);

//CallByRefernce
		//	ArthimeticOperator ao = new ArthimeticOperator();
		//	ao.number=100;
		//	System.out.println("Before calling method"+ao.number);
		//	ao.m2(ao);
		//	System.out.println("After calling method"+ao.number);
		
//Method overloading
		
//		ArthimeticOperator atho= new ArthimeticOperator();
//		
//		atho.main();
//		atho.main(100);
//		atho.main(20,30);
		
		//getter and setters
//		ArthimeticOperator atho= new ArthimeticOperator();
//		atho.setAccno(83294899);
//		atho.setName("kumar");
//		atho.setAmount(2400);
//		
//		atho.getacno();
//		atho.getName();
//		atho.getAmount();
		
//		ArthimeticOperator atho= new ArthimeticOperator();
//		System.out.println(a);
//		m1();
//		atho.m2();
//		System.out.println(atho.b);
		
		
		//single inheritance
//		B obj= new B();
//		obj.a=10;
//		System.out.println(obj.a);
//		obj.display();
//		obj.show();
//		obj.b=20;
//		System.out.println(obj.b);
		
		
//Multilevel Inheritances
		
//		C obj = new C();
//		obj.a=20;
//		obj.b=30;
//		obj.c=40;
//		System.out.println(obj.a);
//		System.out.println(obj.b);
//		System.out.println(obj.c);
//		obj.display();
//		obj.show();
//		obj.print();
		
		
//Hierachy Inheritance
		
//		Child1 ch1= new Child1();
//		ch1.display(30);
//		ch1.show(20);
//		
//		Child2 ch2= new Child2();
//		ch2.display(45);
//		ch2.print(90);
		
		
//		SBI obj1= new SBI();
//		double amount=obj1.roi();
//		System.out.println(amount);
//		
//		ICICI obj2 = new ICICI();
//		double interset=obj2.roi();
//		System.out.println(interset);
		
		
//OverRiding and overLoading
		
//		XYZ obj = new XYZ();
//		obj.m1(20);
//		obj.m2(25);
//		obj.m2(25,50);
	
		
		
//		Dog dg = new Dog();
//		dg.displayColor();
//		dg.eat();
//		
//		
//		Dog dg1= new Dog("Elephant");
		
		
		//Interface concept
		
//		ArthimeticOperator obj = new ArthimeticOperator();
//		obj.circle();
//		obj.square();
//		Shape.rectanle();
//		tripsim();
		
//		Shape sh=new ArthimeticOperator();
//		sh.circle();
//		sh.square();
//		Shape.rectangle();
//		
//		//classmethod
//		sh.tripsim();
		
//		ArthimeticOperator obj= new ArthimeticOperator();
//		obj.m1();
//		obj.m1();
//		System.out.println(obj.x);
//		System.out.println(obj.y);
		
	
		
		
		
		
	}
	
	
	
	
//	public void m1()
//	{
//		System.out.println("Hello world");
//	}
//	public void m2(String name)
//	{
//		System.out.println(name+" How r u");
//		
//	}
//	public String m3()
//	{
//		return("Where r u from");
//	}
//	public String m4(String jobTitle) {
//		return("How was your job in "+ jobTitle);
//	}
	

//callByValue	
			//	public void m1(int number)
			//	{
			//		System.out.println(number +10);
			//	}
	
//CallByRefernce
		//		int number;
		//		public void m2(ArthimeticOperator ath)
		//		{
		//			ath.number = ath.number +10;
		//			System.out.println("Value of the method"+ath.number);
		//		}
		
//method overloading
//	 public void main()
//	 {
//		 System.out.println("This is default main method");
//	 }
//	 public void main(int a)
//	 {
//		 System.out.println(a);
//	 }
//	 public void main(int a , int b)
//	 {
//		 System.out.println(a+b);
//	 }
	
	
//	private int acno;
//	private String name;
//	private double amount;
//	
//	public void setAccno(int acno)
//	{
//		System.out.println(acno);
//	}
//	public int getacno()
//	{
//		return(acno);
//	}
//	public void setName(String name)
//	{
//		System.out.println(name);
//	}
//	public String getName()
//	{
//		return(name);
//	}
//	public void setAmount(double amount)
//	{
//		System.out.println(amount);
//	}
//	public double getAmount()
//	{
//		return(amount);
//	}
	
	
//	static int a =10;
//	int b=20;
//	
//	static void m1()
//	{
//		System.out.println("This is m1 static method"+a);
//	}
//	
//	void m2()
//	{
//		System.out.println("This is m2 non-static method"+b);
//	}
//	
	

//	public void circle()
//	{
//		System.out.println("This is implemented circle method ");
//	}
//	
//	public void triangle()
//	{
//		System.out.println("This is triangle method in class");
//	}
//	
//	static void tripsim()
//	{
//		System.out.println("This is tripsam method in class");
//	}
	
//	public void m1()
//	{
//		System.out.println("This is implemented m1 method");
//	}
//	public void m2()
//	{
//		System.out.println("This is implemented m2 method");
//	}
	
	
	
	
}



//single and multilevel Inheritance

			//class A
			//{
			//	int a ;
			//	void display()
			//	{
			//		System.out.println("This is display method");
			//	}
			//}
			//
			//class B extends A
			//{
			//	int b;
			//	void show()
			//	{
			//		System.out.println("This is show method ");
			//	}
			//}
			//class C extends B
			//{
			//	int c;
			//	void print()
			//	{
			//		System.out.println("This is print Class c method");
			//	}
			//}


//Hierachy Inheritance
	
//	class Parent
//	{
//		public void display(int a)
//		{
//			System.out.println(a);
//		}
//	}
//	class Child1 extends Parent
//	{
//		void show(int b)
//		{
//		System.out.println(b);	
//		}
//	}
//	
//	class Child2 extends Parent
//	{
//		void print(int c)
//		{
//			System.out.println(c);
//		}
//	}
	
	
	//OverRiding 
//
//	class Bank
//	{
//		double roi()
//		{
//			return 10;
//		}
//	}
//	
//	class ICICI extends Bank
//	{
//		double roi()
//		{
//			return 10.5;
//		}
//	}
//	
//	class SBI extends Bank
//	{
//		double roi()
//		{
//			return 11.5;
//		}
//	}
	



//method overRiding vs overloading

//class ABC
//{
//	void m1(int a)
//	{
//		System.out.println();
//	}
//	void m2(int b)
//	{
//		System.out.println(b);
//	}
//}
//
//class XYZ extends ABC
//{
//	void m1(int a)				//overRide
//	{
//		System.out.println(a*a);
//	}
//	void m2(int b)			//overRide
//	{
//		System.out.println(b*b);
//	}
//	void m2(int a, int b)		//overLoading
//	{
//		System.out.println(a+b);
//	}
//}



//super keyword

//class Animal
//{
//	String color="white";
//	
//	void eat()
//	{
//		System.out.println("eating...");
//	}
//	
//	Animal()
//	{
//		System.out.println("This is Animal...");
//	}
//	Animal(String name)
//	{
//		System.out.println(name);
//		
//	}
//}
//
//
//class Dog extends Animal
//{
//	 String color="Black";
//	 
//	 void displayColor()
//	 {
//		 System.out.println(super.color);
//	 }
//	
//	 void eat()
//	 {
//		 System.out.println("Dog eating bread");
//		 super.eat();
//	 }
//	 
//	 Dog()
//	 {
//		 System.out.println("This is Dog");
//	 }
//	 
//	 Dog(String name)
//	 {
//		 System.out.println(name);
//	 }
//}


//interface Shape
//{
//	int length=10;
//	int width=20;	//by default final and static variable
//	
//	void circle();	//abstract method it take public access modifier without specifying
//	
//	default void square()
//	{
//		System.out.println("This is default method");
//	}
//	
//	static void rectangle()
//	{
//		System.out.println("This is static method");
//	}
//}

//interface I1
//{
//	int x=10;
//	void m1();
//}
//interface I2 
//{
//	int y=20;
//	void m2();
//}



