package day15;

class Bank
{
	double roi()
	{
		return 10;
	}
}
class ICIC extends Bank
{
	double roi()
	{
		return 10.5;
	}
}
class SBI extends Bank
{
	double roi()
	{
		return 11.5;
	}
}

public class OverRidingDemo {

	public static void main(String[] args) {
		
		ICIC ic= new ICIC();
		System.out.println(ic.roi());
		//System.out.println(ic.roi());
		//System.out.println(ic.roi());
		
		SBI sbi= new SBI();
		System.out.println(sbi.roi());
		
	}

}
