package day5;

public class JumpingStatement {

	public static void main(String[] args) {

		//Break
		/*
		 * for(int i=1;i<=10;i++)
		 *  {
		 *   if(i==5) {
		 *    break;
		 *     }
		 *      System.out.println(i);
		 * }
		 * 
		 */
//		for(int i=0;i<=10;i++)
//		{
//			if(i==5)
//			{
//				break;
//
//			}
//			System.out.println(i);
//		}
		
		
//		for(int i=20;i<=30;i++)
//		{
//			if(i==25) {
//				continue;
//			}
//			System.out.println(i);
//		}
		
		
		//continue
		
		/*
		 * for(int i=1;i<=10;i++) {
		 *  if(i==5) 
		 *  {
		 *   continue;
		 *    }
		 *     System.out.println(i);
		 *      }
		 */
		
		// if I want to print without 3, 5 ,7
		
//		for(int i=1;i<=10;i++)
//		{
//			if(i==3 || i==5  ||i==7)
//			{
//				continue;
//			}
//			System.out.println(i);   //
//		
//		}
		
		
//		for(int i=1;i<=10;i++)
//		{
//			if(i==5)
//			{
//				break;
//			}
//			System.out.println(i);
//		}
//		
//		//continue
//		for(int i=20;i<=30;i++)
//		{
//			if(i==25)
//			{
//				continue;
//			}
//			System.out.println(i);
//		}
		
		
		
		//print 1,2,3,,,,,,8,9,10 but stop when i =5;
		
//		for(int i=1;i<=10;i++)
//		{
//			if(i==5)
//			{
//				break;
//			}
//			System.out.println(i);
//		}
		
		//print 1,2,3,,,,,,,9,10 but miss the i =5
		
//		for (int i=1;i<=10;i++)
//		{
//			if(i==5)
//			{
//				continue;
//			}
//			System.out.println(i);
//		}
		
		
		//if i don't want numbers 5,  7,  8;
		
		for(int i=1;i<=10;i++)
		{
			if(i==5 | i==7  | i==8)
			{
				continue;  
			}
			System.out.println(i);
		}
		
		
		
		
		
		
	}

}
