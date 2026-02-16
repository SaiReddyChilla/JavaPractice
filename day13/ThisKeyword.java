package day13;

public class ThisKeyword {

	int x, y; 	// class variables / instance variable
	
//	public void m1(int a, int b) // a, b are the local variables
//	{
//		x=a;
//		y=b;
//		
//	}
	
	ThisKeyword(int a , int b)
	{
		this.x=a;
		this.y=b;
		
	}
	
	public void sum() {
		System.out.println(x+" "+y);
}
//	ThisKeyword()
//	{
//		System.out.println(x+" "+y);
//	}
//	
	public static void main(String[] args) {
		
//		ThisKeyword th= new ThisKeyword();
//		th.m1(10,20);
//		th.sum();
		
		ThisKeyword th= new ThisKeyword(10,20);
		
		th.sum();
	}

}
