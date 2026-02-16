package day12;

public class Box {

	double width, height, depth;
	
	Box()		// 1 default constructor
	{
	/*	width=0;
		height=0; 
		depth=0;
		*/
		width=height=depth=10;
	}
	
	Box(double w, double h, double d)	 	//2) para constuctor
	{
	
	width=w;
	height=h;
	depth=d;
	
	}
	Box(double length) 	//3) para constructor
	{
		width=height=depth=length;
	}
	double volume()			// 2nd constructor method
	{
		return(width*height*depth);
	}
	
	
	
}
