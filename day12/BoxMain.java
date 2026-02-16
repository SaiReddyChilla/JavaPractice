package day12;

public class BoxMain {

	public static void main(String[] args)
	{
		Box b = new Box();
		System.out.println("Default constructor ="+b.volume());
		
		Box c= new Box(12.3, 13.4,15.7);
		
		System.out.println("second para constructor "+c.volume());
		
		Box d= new Box(13.9);
		System.out.println("Third para constructor = "+ d.volume());
		
			
	}
	
//	double height,width, depth;
//	
//	
//	BoxMain()
//	{
//		height=0;
//		width=0;
//		depth=0;
//	}
//	BoxMain(double h, double w, double dp)
//	{
//		height=h;
//		width=w;
//		depth=dp;
//	}
//	BoxMain(double length)
//	{
//	length=	height=width=depth;
//	}
//	
//	double volume()
//	{
//		return(height*width*depth);
//	}
//	
//	public static void main(String[] args)
//	{
//		BoxMain bm= new BoxMain();
//		System.out.println(bm.volume());
//	
//		
//		BoxMain bm1= new BoxMain(12.5,13.5,14.5);
//		System.out.println(bm1.volume());
//	
//		
//		BoxMain bm2= new BoxMain(12.5);
//		System.out.println(bm2.volume());
//	
//		
//		
//	}
}
