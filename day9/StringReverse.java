package day9;

import java.util.Arrays;
import java.util.Scanner;

public class StringReverse {

	public static void main(String[] args) {
	
	

// To REVERSE NUMBER
		
	/*		Scanner sc=new Scanner(System.in); 		//123
			System.out.println("Enter a number ");
			int number=sc.nextInt();
			int revNum=0;
			
			while(number!=0)
			{
				 int remainder=number %10;
				 revNum=revNum * 10 +remainder;
				 number=number/10;
			}
			System.out.println("Reverse Num is: "+revNum);
			*/
			
			
//REFER 1st METHOD in INTERVIEW STRING Reverse
		
	//METHOD 1;
//			
//			String name="java";
//			String rev="";
//			for(int i=name.length()-1;i>=0;i--)
//			{
//				rev=rev+name.charAt(i);
//			}
//			System.out.println("Reverse String :"+rev);
		
			
//REVERSE STRING USING WHILE LOOP 
//		
//			String places="visakhapatanam";
//			String rv="";
//			int i=places.length()-1;
//			while(i>=0)
//			{
//				rv= rv+places.charAt(i);
//				i--;
//			}
//			System.out.println(rv);
			
			
		
			
	//ANOTHER EXAMPLE
		 
//			String animals="lions";
//			String rvs="";
//			int a=animals.length()-1;
//			while(a>0)
//			{
//				rvs=rvs+animals.charAt(a);
//				a--;
//			}
//			System.out.println(rvs);
//			
			//reverse string using for loop
//			String districts="tirupathi";
//			String revs="";
//			for(int i=districts.length()-1;i>=0;i--)
//			{
//				revs+=districts.charAt(i);
//		
//			}
//			System.out.println(revs);
			
//another ex using for loop
//			String country="India";
//			String revse="";
//			for(int i=country.length()-1;i>=0;i--)
//			{
//				revse+=country.charAt(i);
//				
//			}
//				System.out.println(revse);
				
				
			//METHOD 1 FOR ANOTHER EXAMPLE	
//			Scanner input=new Scanner(System.in);
//			System.out.println("enter a string:");
//			String place=input.next();
//			
//			String rve="";
//			for(int i=place.length()-1;i>=0;i--)
//			{
//				rve=rve+ place.charAt(i);
//			}
//			System.out.println(rve);
			
			
			//Method 1
//			String branch="akp";
//			String rsv="";
//			for(int i=branch.length()-1;i>=0;i--)
//			{
//				rsv=rsv+branch.charAt(i);
//			}
//			System.out.println(rsv);
		
			
			
			
//METHOD 2 - by converting string to char array
			
		/*	String wishes="HBD";
			String revs="";
			
			char b[]=wishes.toCharArray(); 		// this will convert string to character type array
			System.out.println(Arrays.toString(b)); 		//[H, B, D]
			
			for(int j=b.length-1;j>=0;j--)
			{
				revs=revs+b[j];
			}
			System.out.println(revs);
			*/
			
			
			 
			//Method 2 : by converting string to charArray , reverse string
//			
//			String loc="hyd";
//			String resv="";
//			char p[]= loc.toCharArray();
//			System.out.println(Arrays.toString(p));
//			
//			for(int i=p.length-1;i>=0;i--)
//			{
//				resv=resv+p[i];
//			}
//			
//			System.out.println(resv);
			
			
	/*		String event="marriage";
			String rever="";
			
			char a[]=event.toCharArray(); 	// it will convert string to array
			System.out.println(Arrays.toString(a)); // here it give output in array: [m, a, r, r, i, a, g, e]
			
			for(int i=a.length-1;i>=0;i--)
			{
				rever= rever+a[i];
			}
			System.out.println(rever);		*/
			
			
			
			//reverser string using toCharArray
//			
//			String states="AndhraPradesh";
//			String rsv="";
//			char ab[]= states.toCharArray(); 		//it converts string to char
//			System.out.println(Arrays.toString(ab));
//			
//			for(int i=ab.length-1;i>=0;i--)
//			{
//				rsv=rsv+ab[i];
//			}
//			System.out.println(rsv);
			
			
			//reverse string using toCharArr()
			
//			String birds="sparrow";
//			String revse="";
//			char cc[]=birds.toCharArray(); 	// it convert string to char Array
//			System.out.println(Arrays.toString(cc));
//			for(int i=cc.length-1;i>=0;i--)
//			{
//				revse=revse+cc[i];
//			}
//			System.out.println(revse);
//			int i=cc.length-1;
//			while(i>=0)
//			{
//				revse= revse+cc[i];
//				i--;
//			}
//			System.out.println(revse);
			
			
			//METHOD 3: USING StrinBuffer
			
	/*		StringBuffer s= new StringBuffer("welcome");
			
			System.out.println(s.reverse()); 		*/
			
			
			//Method 3 using StringBuffer
//			
//			StringBuffer pl= new StringBuffer("kakinada");
//			
//			System.out.println(pl.reverse());
//			
//			//Method 3 using string buffer
//			StringBuffer sb= new StringBuffer("Diamond");
//			System.out.println(sb.reverse());
//			
//			//METHOD 4: USING StringBuilder
//			
//		//	StringBuilder s= new StringBuilder("welcome");
//			//System.out.println(s.reverse());
//			
//		//Method 4: USING STRINGBUILDER
//			
//			StringBuilder kp=new StringBuilder("gnvam");
//			System.out.println(kp.reverse());
//		
//		//using StringBuilder
//			StringBuilder sbb= new StringBuilder("madam");
//					System.out.println(sbb.reverse());
					
					
				
		
		
//PRACTISE		
		//reverse number using for loop
//					int num=123;
//					int reve=0;
//					for(;num>0 ;num /= 10)
//					{
//						int digit=num% 10;
//						 reve=reve*10+digit;
//					}
//					System.out.println(reve);
		
//					// reverse number using while loop
//					int number=345;	// intialization
//					int r=0;
//					while(number!=0)		//condition
//					{
//						int reminder=number%10;
//						r=r*10+reminder;
//						number = number /10;	//iteration it stop when number become Zero
//					}
//					System.out.println(r);
//					
//	//REVERSE STRING USING FOR LOOP
//					String name="CMR";
//					String r1="";
//					for(int j=name.length()-1;j>=0;j--)
//					{
//						r1=r1+name.charAt(j);
//					}
//					System.out.println(r1);
//	
//	//REVERSE STRING USING WHILE LOOP
////					String name2="MNR";
////					String r2="";
////					int b=name2.length()-1;
////					while( b>=0)
////					{
////						r2=r2 +name2.charAt(i);
////						b--;
////					}
//					
//					//while loop
//					String place="VZM";
//					String r3="";
//					int c=place.length()-1;		//Intializing
//					while(c>=0)
//					{
//					r3=r3+place.charAt(c);
//					c--;
//					}
//					System.out.println(r3);
//					
//					//using for loop
//					String event="BDAY";
//					String r4="";
//					for(int d=event.length()-1;d>=0;d--)
//					{
//						r4=r4+event.charAt(d);
//						
//					}
//					System.out.println(r4);
//					
//					
//					//Reverse String using toCharArray
//					String location="TPT";
//					String r5="";
//					char ac[]=location.toCharArray();
//					System.out.println(Arrays.toString(ac));
//					
//					for(int cd=ac.length-1;cd>=0;cd--)
//					{
//						r5=r5+ac[cd];
//					}
//					System.out.println(r5);
//					
//	//Another Example using toCharArray
					
					
					
	//					String p1="PALASA";
	//					String r6="";
//					
		//				char ce[]=	p1.toCharArray();
		//				System.out.println(Arrays.toString(ce));
		//				for(int k=ce.length-1;k>=0;k--)
		//				{
		//					r6=r6+ce[k];
		//				}
		//				System.out.println(r6);
//				
//				//Using String builder
//				StringBuilder sb1= new StringBuilder("SAP");
//				System.out.println(sb1.reverse());
//				
//				//Using StringBuffer
//				StringBuffer sb2=new StringBuffer ("PYTHON");
//				System.out.println(sb2.reverse());
					
					
					
					
					
					
//Practise2
				//Reverse Number	
/*					int num=321;
					int rev= 0;
					System.out.println("Practice2");
					while(num>0)
					{
						int remin= num%10;
						rev = rev*10+remin;
						num= num/10;
					}
					
					System.out.println(rev);
					
	//Reverse String
					
					String vaccation ="Rakhi";
					String reverse ="";
					
					for(int s=vaccation.length()-1;s>0;s--)
					{
						reverse= reverse+vaccation.charAt(s);
					}
					
					System.out.println(reverse);
					
					
					
	//Reverse String using while loop		
					
					String trip="tirupati";
					String r3="";
					int t=trip.length()-1;
					while(t>=0)
					{
						r3=r3+trip.charAt(t);
						t--;
					}
					System.out.println(r3);
										
					
	//convert String to Char Array
					
					String sprint1 ="Billing";
					String r4="";
					
					char sp[]=sprint1.toCharArray();
					System.out.println(sp);
					for(int j=sp.length-1;j>=0;j--)
					{
						r4=r4+sp[j];
					}
					System.out.println(r4);
					
				
					
					String qual="B.Tech";
					String rev4="";
					char qu[]= qual.toCharArray();
					System.out.println(qu);
					
					for(int q=qu.length-1;q>=0;q--)
					{
						rev4=rev4+qu[q];
					}
					
					System.out.println(rev4);
					
					
					//reverser string using StringBuilder
					
					StringBuilder stbl= new StringBuilder("Chatrapathi");
					System.out.println(stbl.reverse());
					
					
					//reverse string using StringBuffer
					
					StringBuffer strbf = new StringBuffer("Lionking");
					System.out.println(strbf.reverse());
*/
					
//					
//					String name="Rhonda Byne";
//					String rev="";
//					
//					for(int i=name.length()-1;i>=0;i--)
//					{
//						rev= rev+name.charAt(i);
//					}
//					System.out.println(rev);
//					
					
					
					String place ="Visakahapatnam";
					
					String reverse=" ";
					int l =place.length()-1;
					while( l>=0)
					{
						reverse=reverse+place.charAt(l);
						l--;
					}
					System.out.println(reverse);
	}

}
