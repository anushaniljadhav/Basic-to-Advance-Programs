package oct03;

public class Account {
	
	protected int accNo;
	protected String name;
	protected double balance;
	
	Account(int accNo , String name , double balance)
	{
		this.accNo = accNo;
		this.name = name;
		this.balance = balance;
	}
	
	void deposit(double amount)
	{
		if(amount > 0)
		{
			this.balance +=amount;
			System.out.println("Amount Deposit "+amount);
		}
	}
	

}
