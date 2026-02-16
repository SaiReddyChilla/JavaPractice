package day13;

public class Account {

	private int accno;
	private String name;
	private double amount;
	
	public void setAccMethod(int accno)
	{
		System.out.println(accno+"this is setAccMethod");
	}
	public int getAccMethod()
	{
		return accno;
	}
	
	public void setNameMethod(String name)
	{
		System.out.println("Name is "+name);
	}
	public String getNameMethod()
	{
		return name;
	}
	public void setAmountMethod(int amount)
	{
		System.out.println("amount is " +amount);
	}
	public int getAmountMethod(int amount)
	{
		return amount;
	}
	
	
}
